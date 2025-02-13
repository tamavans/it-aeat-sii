package es.gossan.it.aeat.sii;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.cxf.configuration.jsse.TLSClientParameters;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.transport.http.HTTPConduit;

import es.gossan.it.aeat.sii.suministrofactEmitidas.SiiSOAP;
import es.gossan.it.aeat.sii.suministrofactEmitidas.SiiService;

public final class AEATServiceBuilder {

    public enum EndPoint {
        PRODUCT, TEST;
    }

    private EndPoint selectedEndPoint;

    private String passwd;
    private String certificatePath;

    public AEATServiceBuilder(EndPoint endPoint) {
        this.selectedEndPoint = endPoint;
    }

    public AEATServiceBuilder password(String passwd) {
        this.passwd = passwd;
        return this;
    }

    public AEATServiceBuilder certificatePath(String certificatePath) {
        this.certificatePath = certificatePath;
        return this;
    }

    public AEATService build() {
        debugMode();

        return new AEATServiceImpl(setUpEndPoint());
    }

    private void debugMode() {
        if (selectedEndPoint.equals(EndPoint.TEST)) {
            System.setProperty("com.sun.xml.ws.transport.http.client.HttpTransportPipe.dump", "true");
            System.setProperty("com.sun.xml.internal.ws.transport.http.client.HttpTransportPipe.dump", "true");
            System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dump", "true");
            System.setProperty("com.sun.xml.internal.ws.transport.http.HttpAdapter.dump", "true");
            System.setProperty("com.sun.xml.ws.transport.http.HttpAdapter.dumpTreshold", String.valueOf(Integer.MAX_VALUE));
        }
    }

    private SiiSOAP setUpEndPoint() {
        SiiSOAP service = null;

        if (EndPoint.PRODUCT.equals(selectedEndPoint)) {
            service = new SiiService().getSuministroFactEmitidas();
        } else {
            service = new SiiService().getSuministroFactEmitidasPruebas();
        }

        try {
            configureSSL(service, "PKCS12", certificatePath, passwd);
        } catch (Exception e) {
            throw new NotServiceAvailable();
        }

        return service;
    }

    /**
     * Configura el contexto SSL para la comunicación segura.
     *
     * @param soapClientProxy
     *            Objeto proxy del cliente SOAP.
     * @param keyStoreType
     *            Tipo de almacén de claves.
     * @param keyStorePath
     *            Ruta al archivo del almacén de claves.
     * @param keyStorePassword
     *            Contraseña del almacén de claves.
     */
    private static void configureSSL(Object soapClientProxy, String keyStoreType, String keyStorePath, String keyStorePassword)
            throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, UnrecoverableKeyException, KeyManagementException {

        // Cargar el keystore del cliente
        KeyStore keyStore = KeyStore.getInstance(keyStoreType);
        keyStore.load(new FileInputStream(keyStorePath), keyStorePassword.toCharArray());

        // Crear KeyManager para el keystore
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, keyStorePassword.toCharArray());

        // Crear SSLContext
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(keyManagerFactory.getKeyManagers(), builtTrustManager(false), null);

        // Configurar CXF para usar SSL
        Client client = ClientProxy.getClient(soapClientProxy);
        HTTPConduit conduit = (HTTPConduit) client.getConduit();

        TLSClientParameters tlsParams = new TLSClientParameters();
        tlsParams.setSSLSocketFactory(sslContext.getSocketFactory());
        tlsParams.setDisableCNCheck(false); // Deshabilita la validación del CN (Common Name)

        conduit.setTlsClientParameters(tlsParams);
    }

    /**
     * Crea un conjunto de TrustManagers para validar certificados.
     *
     * @param trustEveryone
     *            Indica si se deben confiar en todos los certificados.
     * @return Un array de TrustManager configurado.
     */
    private static TrustManager[] builtTrustManager(boolean trustEveryone) {
        if (trustEveryone) {
            // Crear TrustManager que confía en todos los certificados del servidor.
            return new TrustManager[] { new X509TrustManager() {
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                    // Sin validación del cliente
                }

                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    // Sin validación del servidor
                }

                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            } };
        } else {
            // El contexto SSL utilizará los TrustManager predeterminados configurados en el sistema.
            return null;
        }
    }
}
