package es.gossan.it.aeat.sii;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.SecureRandom;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

import es.gossan.it.aeat.sii.v1_1.SiiSOAP;
import es.gossan.it.aeat.sii.v1_1.SiiService;
import jakarta.xml.ws.BindingProvider;

public final class AEATServiceBuilder {

    public enum Version {
        V1_1;
    }

    public enum EndPoint {
        PRODUCT, TEST;
    }

    private EndPoint selectedEndPoint;
    private Version selectedVersion;

    private String passwd;
    private String certificatePath;

    public AEATServiceBuilder(Version version, EndPoint endPoint) {
        this.selectedVersion = version;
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
        AEATService service = null;
        debugMode();

        if (Version.V1_1.equals(selectedVersion)) {
            service = new AEATServiceImpl_11(setUpEndPointV11());
        }
        return service;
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

    private SiiSOAP setUpEndPointV11() {
        SiiSOAP service = null;

        if (EndPoint.PRODUCT.equals(selectedEndPoint)) {
            service = new SiiService().getSuministroFactEmitidas();
        } else {
            service = new SiiService().getSuministroFactEmitidasPruebas();
        }

        BindingProvider bindingProvider = (BindingProvider) service;
        try {
            bindingProvider.getRequestContext().put("com.sun.xml.internal.ws.transport.https.client.SSLSocketFactory",
                    getFactory(new File(certificatePath), passwd));
        } catch (Exception e) {
            throw new NotServiceAvailable();
        }

        return service;
    }

    private final static SSLSocketFactory getFactory(File pKeyFile, String pKeyPassword) throws Exception {

        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()); // KeyManagerFactory.getInstance("SunX509");
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType()); // KeyStore.getInstance("PKCS12");

        InputStream keyInput = new FileInputStream(pKeyFile);
        keyStore.load(keyInput, pKeyPassword.toCharArray());
        keyInput.close();

        keyManagerFactory.init(keyStore, pKeyPassword.toCharArray());

        SSLContext context = SSLContext.getInstance("TLS");
        context.init(keyManagerFactory.getKeyManagers(), null, new SecureRandom());

        return context.getSocketFactory();
    }

}
