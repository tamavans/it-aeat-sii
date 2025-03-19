
package es.gossan.it.aeat.sii.respuestaconsultalr;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gossan.it.aeat.sii.respuestaconsultalr package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _RespuestaConsultaLRFacturasRecibidas_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFacturasRecibidas");
    private static final QName _RespuestaConsultaLRFactInformadasCliente_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFactInformadasCliente");
    private static final QName _RespuestaConsultaLRFactInformadasAgrupadasCliente_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFactInformadasAgrupadasCliente");
    private static final QName _RespuestaConsultaLRFactInformadasProveedor_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFactInformadasProveedor");
    private static final QName _RespuestaConsultaLRFactInformadasAgrupadasProveedor_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFactInformadasAgrupadasProveedor");
    private static final QName _RespuestaConsultaLRFacturasEmitidas_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRFacturasEmitidas");
    private static final QName _RespuestaConsultaLRBienesInversion_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRBienesInversion");
    private static final QName _RespuestaConsultaLRDetOperIntracomunitarias_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRDetOperIntracomunitarias");
    private static final QName _RespuestaConsultaLRCobrosMetalico_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRCobrosMetalico");
    private static final QName _RespuestaConsultaLRAgenciasViajes_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRAgenciasViajes");
    private static final QName _RespuestaConsultaLROperacionesSeguros_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLROperacionesSeguros");
    private static final QName _RespuestaConsultaCobros_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaCobros");
    private static final QName _RespuestaConsultaInmueblesAdicionales_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaInmueblesAdicionales");
    private static final QName _RespuestaConsultaPagos_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaPagos");
    private static final QName _RespuestaConsultaLLAA_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLLAA");
    private static final QName _RespuestaConsultaLRVentaBienesConsigna_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", "RespuestaConsultaLRVentaBienesConsigna");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gossan.it.aeat.sii.respuestaconsultalr
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FacturaRespuestaType }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaType }
     */
    public FacturaRespuestaType createFacturaRespuestaType() {
        return new FacturaRespuestaType();
    }

    /**
     * Create an instance of {@link FacturaRespuestaInformadaProveedorType }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaInformadaProveedorType }
     */
    public FacturaRespuestaInformadaProveedorType createFacturaRespuestaInformadaProveedorType() {
        return new FacturaRespuestaInformadaProveedorType();
    }

    /**
     * Create an instance of {@link FacturaRespuestaExpedidaType }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaExpedidaType }
     */
    public FacturaRespuestaExpedidaType createFacturaRespuestaExpedidaType() {
        return new FacturaRespuestaExpedidaType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasType }
     */
    public RespuestaConsultaLRFacturasType createRespuestaConsultaLRFacturasType() {
        return new RespuestaConsultaLRFacturasType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRLLAAType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRLLAAType }
     */
    public RespuestaConsultaLRLLAAType createRespuestaConsultaLRLLAAType() {
        return new RespuestaConsultaLRLLAAType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasProveedorType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasProveedorType }
     */
    public RegistroRespuestaConsultaFactInformadasProveedorType createRegistroRespuestaConsultaFactInformadasProveedorType() {
        return new RegistroRespuestaConsultaFactInformadasProveedorType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasClienteType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasClienteType }
     */
    public RegistroRespuestaConsultaFactInformadasClienteType createRegistroRespuestaConsultaFactInformadasClienteType() {
        return new RegistroRespuestaConsultaFactInformadasClienteType();
    }

    /**
     * Create an instance of {@link TitularPeriodoType }
     * 
     * @return
     *     the new instance of {@link TitularPeriodoType }
     */
    public TitularPeriodoType createTitularPeriodoType() {
        return new TitularPeriodoType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasRecibidasType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasRecibidasType }
     */
    public RespuestaConsultaLRFacturasRecibidasType createRespuestaConsultaLRFacturasRecibidasType() {
        return new RespuestaConsultaLRFacturasRecibidasType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFactInformadasClienteType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFactInformadasClienteType }
     */
    public RespuestaConsultaLRFactInformadasClienteType createRespuestaConsultaLRFactInformadasClienteType() {
        return new RespuestaConsultaLRFactInformadasClienteType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFactInformadasAgrupadasClienteType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFactInformadasAgrupadasClienteType }
     */
    public RespuestaConsultaLRFactInformadasAgrupadasClienteType createRespuestaConsultaLRFactInformadasAgrupadasClienteType() {
        return new RespuestaConsultaLRFactInformadasAgrupadasClienteType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFactInformadasProveedorType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFactInformadasProveedorType }
     */
    public RespuestaConsultaLRFactInformadasProveedorType createRespuestaConsultaLRFactInformadasProveedorType() {
        return new RespuestaConsultaLRFactInformadasProveedorType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFactInformadasAgrupadasProveedorType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFactInformadasAgrupadasProveedorType }
     */
    public RespuestaConsultaLRFactInformadasAgrupadasProveedorType createRespuestaConsultaLRFactInformadasAgrupadasProveedorType() {
        return new RespuestaConsultaLRFactInformadasAgrupadasProveedorType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasEmitidasType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasEmitidasType }
     */
    public RespuestaConsultaLRFacturasEmitidasType createRespuestaConsultaLRFacturasEmitidasType() {
        return new RespuestaConsultaLRFacturasEmitidasType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRBienesInversionType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRBienesInversionType }
     */
    public RespuestaConsultaLRBienesInversionType createRespuestaConsultaLRBienesInversionType() {
        return new RespuestaConsultaLRBienesInversionType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRDetOperIntracomunitariasType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRDetOperIntracomunitariasType }
     */
    public RespuestaConsultaLRDetOperIntracomunitariasType createRespuestaConsultaLRDetOperIntracomunitariasType() {
        return new RespuestaConsultaLRDetOperIntracomunitariasType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRCobrosMetalicoType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRCobrosMetalicoType }
     */
    public RespuestaConsultaLRCobrosMetalicoType createRespuestaConsultaLRCobrosMetalicoType() {
        return new RespuestaConsultaLRCobrosMetalicoType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRAgenciasViajesType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRAgenciasViajesType }
     */
    public RespuestaConsultaLRAgenciasViajesType createRespuestaConsultaLRAgenciasViajesType() {
        return new RespuestaConsultaLRAgenciasViajesType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLROperacionesSegurosType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLROperacionesSegurosType }
     */
    public RespuestaConsultaLROperacionesSegurosType createRespuestaConsultaLROperacionesSegurosType() {
        return new RespuestaConsultaLROperacionesSegurosType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaCobrosType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaCobrosType }
     */
    public RespuestaConsultaCobrosType createRespuestaConsultaCobrosType() {
        return new RespuestaConsultaCobrosType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaInmueblesAdicionalesType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaInmueblesAdicionalesType }
     */
    public RespuestaConsultaInmueblesAdicionalesType createRespuestaConsultaInmueblesAdicionalesType() {
        return new RespuestaConsultaInmueblesAdicionalesType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaPagosType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaPagosType }
     */
    public RespuestaConsultaPagosType createRespuestaConsultaPagosType() {
        return new RespuestaConsultaPagosType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLLAAType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLLAAType }
     */
    public RespuestaConsultaLLAAType createRespuestaConsultaLLAAType() {
        return new RespuestaConsultaLLAAType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRVentaBienesConsignaType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRVentaBienesConsignaType }
     */
    public RespuestaConsultaLRVentaBienesConsignaType createRespuestaConsultaLRVentaBienesConsignaType() {
        return new RespuestaConsultaLRVentaBienesConsignaType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasClienteType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasClienteType }
     */
    public RespuestaConsultaLRFacturasClienteType createRespuestaConsultaLRFacturasClienteType() {
        return new RespuestaConsultaLRFacturasClienteType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasAgrupadasClienteType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasAgrupadasClienteType }
     */
    public RespuestaConsultaLRFacturasAgrupadasClienteType createRespuestaConsultaLRFacturasAgrupadasClienteType() {
        return new RespuestaConsultaLRFacturasAgrupadasClienteType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasProveedorType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasProveedorType }
     */
    public RespuestaConsultaLRFacturasProveedorType createRespuestaConsultaLRFacturasProveedorType() {
        return new RespuestaConsultaLRFacturasProveedorType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasAgrupadasProveedorType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasAgrupadasProveedorType }
     */
    public RespuestaConsultaLRFacturasAgrupadasProveedorType createRespuestaConsultaLRFacturasAgrupadasProveedorType() {
        return new RespuestaConsultaLRFacturasAgrupadasProveedorType();
    }

    /**
     * Create an instance of {@link EstadoFacturaType }
     * 
     * @return
     *     the new instance of {@link EstadoFacturaType }
     */
    public EstadoFacturaType createEstadoFacturaType() {
        return new EstadoFacturaType();
    }

    /**
     * Create an instance of {@link EstadoFacturaImputacionType }
     * 
     * @return
     *     the new instance of {@link EstadoFacturaImputacionType }
     */
    public EstadoFacturaImputacionType createEstadoFacturaImputacionType() {
        return new EstadoFacturaImputacionType();
    }

    /**
     * Create an instance of {@link DatosDescuadreContraparteType }
     * 
     * @return
     *     the new instance of {@link DatosDescuadreContraparteType }
     */
    public DatosDescuadreContraparteType createDatosDescuadreContraparteType() {
        return new DatosDescuadreContraparteType();
    }

    /**
     * Create an instance of {@link EstadoFactura2Type }
     * 
     * @return
     *     the new instance of {@link EstadoFactura2Type }
     */
    public EstadoFactura2Type createEstadoFactura2Type() {
        return new EstadoFactura2Type();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaEmitidasType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaEmitidasType }
     */
    public RegistroRespuestaConsultaEmitidasType createRegistroRespuestaConsultaEmitidasType() {
        return new RegistroRespuestaConsultaEmitidasType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaRecibidasType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaRecibidasType }
     */
    public RegistroRespuestaConsultaRecibidasType createRegistroRespuestaConsultaRecibidasType() {
        return new RegistroRespuestaConsultaRecibidasType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasAgrupadasClienteType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasAgrupadasClienteType }
     */
    public RegistroRespuestaConsultaFactInformadasAgrupadasClienteType createRegistroRespuestaConsultaFactInformadasAgrupadasClienteType() {
        return new RegistroRespuestaConsultaFactInformadasAgrupadasClienteType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaVentaBienesConsignaType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaVentaBienesConsignaType }
     */
    public RegistroRespuestaConsultaVentaBienesConsignaType createRegistroRespuestaConsultaVentaBienesConsignaType() {
        return new RegistroRespuestaConsultaVentaBienesConsignaType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaLLAAType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaLLAAType }
     */
    public RegistroRespuestaConsultaLLAAType createRegistroRespuestaConsultaLLAAType() {
        return new RegistroRespuestaConsultaLLAAType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType }
     */
    public RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType createRegistroRespuestaConsultaFactInformadasAgrupadasProveedorType() {
        return new RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaBienesType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaBienesType }
     */
    public RegistroRespuestaConsultaBienesType createRegistroRespuestaConsultaBienesType() {
        return new RegistroRespuestaConsultaBienesType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaDetOperIntracomunitariasType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaDetOperIntracomunitariasType }
     */
    public RegistroRespuestaConsultaDetOperIntracomunitariasType createRegistroRespuestaConsultaDetOperIntracomunitariasType() {
        return new RegistroRespuestaConsultaDetOperIntracomunitariasType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaCobrosMetalicoType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaCobrosMetalicoType }
     */
    public RegistroRespuestaConsultaCobrosMetalicoType createRegistroRespuestaConsultaCobrosMetalicoType() {
        return new RegistroRespuestaConsultaCobrosMetalicoType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaAgenciasViajesType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaAgenciasViajesType }
     */
    public RegistroRespuestaConsultaAgenciasViajesType createRegistroRespuestaConsultaAgenciasViajesType() {
        return new RegistroRespuestaConsultaAgenciasViajesType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaOperacionesSegurosType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaOperacionesSegurosType }
     */
    public RegistroRespuestaConsultaOperacionesSegurosType createRegistroRespuestaConsultaOperacionesSegurosType() {
        return new RegistroRespuestaConsultaOperacionesSegurosType();
    }

    /**
     * Create an instance of {@link RespuestaIvaDevengadoType }
     * 
     * @return
     *     the new instance of {@link RespuestaIvaDevengadoType }
     */
    public RespuestaIvaDevengadoType createRespuestaIvaDevengadoType() {
        return new RespuestaIvaDevengadoType();
    }

    /**
     * Create an instance of {@link RespuestaIvaDeducibleType }
     * 
     * @return
     *     the new instance of {@link RespuestaIvaDeducibleType }
     */
    public RespuestaIvaDeducibleType createRespuestaIvaDeducibleType() {
        return new RespuestaIvaDeducibleType();
    }

    /**
     * Create an instance of {@link RespuestaInfoAdicionalType }
     * 
     * @return
     *     the new instance of {@link RespuestaInfoAdicionalType }
     */
    public RespuestaInfoAdicionalType createRespuestaInfoAdicionalType() {
        return new RespuestaInfoAdicionalType();
    }

    /**
     * Create an instance of {@link RespuestaOperacionesEjercicioType }
     * 
     * @return
     *     the new instance of {@link RespuestaOperacionesEjercicioType }
     */
    public RespuestaOperacionesEjercicioType createRespuestaOperacionesEjercicioType() {
        return new RespuestaOperacionesEjercicioType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaCobrosType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaCobrosType }
     */
    public RegistroRespuestaConsultaCobrosType createRegistroRespuestaConsultaCobrosType() {
        return new RegistroRespuestaConsultaCobrosType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaInmueblesAdicionalesType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaInmueblesAdicionalesType }
     */
    public RegistroRespuestaConsultaInmueblesAdicionalesType createRegistroRespuestaConsultaInmueblesAdicionalesType() {
        return new RegistroRespuestaConsultaInmueblesAdicionalesType();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaPagosType }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaPagosType }
     */
    public RegistroRespuestaConsultaPagosType createRegistroRespuestaConsultaPagosType() {
        return new RegistroRespuestaConsultaPagosType();
    }

    /**
     * Create an instance of {@link RespuestaDetOperIntracomunitariaType }
     * 
     * @return
     *     the new instance of {@link RespuestaDetOperIntracomunitariaType }
     */
    public RespuestaDetOperIntracomunitariaType createRespuestaDetOperIntracomunitariaType() {
        return new RespuestaDetOperIntracomunitariaType();
    }

    /**
     * Create an instance of {@link RespuestaCobrosMetalicoType }
     * 
     * @return
     *     the new instance of {@link RespuestaCobrosMetalicoType }
     */
    public RespuestaCobrosMetalicoType createRespuestaCobrosMetalicoType() {
        return new RespuestaCobrosMetalicoType();
    }

    /**
     * Create an instance of {@link RespuestaOperacionesSegurosType }
     * 
     * @return
     *     the new instance of {@link RespuestaOperacionesSegurosType }
     */
    public RespuestaOperacionesSegurosType createRespuestaOperacionesSegurosType() {
        return new RespuestaOperacionesSegurosType();
    }

    /**
     * Create an instance of {@link RespuestaVentaBienesConsignaType }
     * 
     * @return
     *     the new instance of {@link RespuestaVentaBienesConsignaType }
     */
    public RespuestaVentaBienesConsignaType createRespuestaVentaBienesConsignaType() {
        return new RespuestaVentaBienesConsignaType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRVentaBVType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRVentaBVType }
     */
    public RespuestaConsultaLRVentaBVType createRespuestaConsultaLRVentaBVType() {
        return new RespuestaConsultaLRVentaBVType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaFacturaCobrosType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaFacturaCobrosType }
     */
    public RespuestaConsultaFacturaCobrosType createRespuestaConsultaFacturaCobrosType() {
        return new RespuestaConsultaFacturaCobrosType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaInmueblesType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaInmueblesType }
     */
    public RespuestaConsultaInmueblesType createRespuestaConsultaInmueblesType() {
        return new RespuestaConsultaInmueblesType();
    }

    /**
     * Create an instance of {@link RespuestaConsultaFacturaPagosType }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaFacturaPagosType }
     */
    public RespuestaConsultaFacturaPagosType createRespuestaConsultaFacturaPagosType() {
        return new RespuestaConsultaFacturaPagosType();
    }

    /**
     * Create an instance of {@link FacturaRespuestaRecibidaType }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaRecibidaType }
     */
    public FacturaRespuestaRecibidaType createFacturaRespuestaRecibidaType() {
        return new FacturaRespuestaRecibidaType();
    }

    /**
     * Create an instance of {@link FacturaRespuestaInformadaClienteType }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaInformadaClienteType }
     */
    public FacturaRespuestaInformadaClienteType createFacturaRespuestaInformadaClienteType() {
        return new FacturaRespuestaInformadaClienteType();
    }

    /**
     * Create an instance of {@link FacturaRespuestaType.FacturasAgrupadas }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaType.FacturasAgrupadas }
     */
    public FacturaRespuestaType.FacturasAgrupadas createFacturaRespuestaTypeFacturasAgrupadas() {
        return new FacturaRespuestaType.FacturasAgrupadas();
    }

    /**
     * Create an instance of {@link FacturaRespuestaType.FacturasRectificadas }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaType.FacturasRectificadas }
     */
    public FacturaRespuestaType.FacturasRectificadas createFacturaRespuestaTypeFacturasRectificadas() {
        return new FacturaRespuestaType.FacturasRectificadas();
    }

    /**
     * Create an instance of {@link FacturaRespuestaInformadaProveedorType.DatosInmueble }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaInformadaProveedorType.DatosInmueble }
     */
    public FacturaRespuestaInformadaProveedorType.DatosInmueble createFacturaRespuestaInformadaProveedorTypeDatosInmueble() {
        return new FacturaRespuestaInformadaProveedorType.DatosInmueble();
    }

    /**
     * Create an instance of {@link FacturaRespuestaInformadaProveedorType.TipoDesglose }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaInformadaProveedorType.TipoDesglose }
     */
    public FacturaRespuestaInformadaProveedorType.TipoDesglose createFacturaRespuestaInformadaProveedorTypeTipoDesglose() {
        return new FacturaRespuestaInformadaProveedorType.TipoDesglose();
    }

    /**
     * Create an instance of {@link FacturaRespuestaExpedidaType.DatosInmueble }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaExpedidaType.DatosInmueble }
     */
    public FacturaRespuestaExpedidaType.DatosInmueble createFacturaRespuestaExpedidaTypeDatosInmueble() {
        return new FacturaRespuestaExpedidaType.DatosInmueble();
    }

    /**
     * Create an instance of {@link FacturaRespuestaExpedidaType.TipoDesglose }
     * 
     * @return
     *     the new instance of {@link FacturaRespuestaExpedidaType.TipoDesglose }
     */
    public FacturaRespuestaExpedidaType.TipoDesglose createFacturaRespuestaExpedidaTypeTipoDesglose() {
        return new FacturaRespuestaExpedidaType.TipoDesglose();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRFacturasType.PeriodoLiquidacion }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRFacturasType.PeriodoLiquidacion }
     */
    public RespuestaConsultaLRFacturasType.PeriodoLiquidacion createRespuestaConsultaLRFacturasTypePeriodoLiquidacion() {
        return new RespuestaConsultaLRFacturasType.PeriodoLiquidacion();
    }

    /**
     * Create an instance of {@link RespuestaConsultaLRLLAAType.PeriodoLiquidacion }
     * 
     * @return
     *     the new instance of {@link RespuestaConsultaLRLLAAType.PeriodoLiquidacion }
     */
    public RespuestaConsultaLRLLAAType.PeriodoLiquidacion createRespuestaConsultaLRLLAATypePeriodoLiquidacion() {
        return new RespuestaConsultaLRLLAAType.PeriodoLiquidacion();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasProveedorType.PeriodoLiquidacion }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasProveedorType.PeriodoLiquidacion }
     */
    public RegistroRespuestaConsultaFactInformadasProveedorType.PeriodoLiquidacion createRegistroRespuestaConsultaFactInformadasProveedorTypePeriodoLiquidacion() {
        return new RegistroRespuestaConsultaFactInformadasProveedorType.PeriodoLiquidacion();
    }

    /**
     * Create an instance of {@link RegistroRespuestaConsultaFactInformadasClienteType.PeriodoLiquidacion }
     * 
     * @return
     *     the new instance of {@link RegistroRespuestaConsultaFactInformadasClienteType.PeriodoLiquidacion }
     */
    public RegistroRespuestaConsultaFactInformadasClienteType.PeriodoLiquidacion createRegistroRespuestaConsultaFactInformadasClienteTypePeriodoLiquidacion() {
        return new RegistroRespuestaConsultaFactInformadasClienteType.PeriodoLiquidacion();
    }

    /**
     * Create an instance of {@link TitularPeriodoType.PeriodoLiquidacion }
     * 
     * @return
     *     the new instance of {@link TitularPeriodoType.PeriodoLiquidacion }
     */
    public TitularPeriodoType.PeriodoLiquidacion createTitularPeriodoTypePeriodoLiquidacion() {
        return new TitularPeriodoType.PeriodoLiquidacion();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFacturasRecibidasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFacturasRecibidasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFacturasRecibidas")
    public JAXBElement<RespuestaConsultaLRFacturasRecibidasType> createRespuestaConsultaLRFacturasRecibidas(RespuestaConsultaLRFacturasRecibidasType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFacturasRecibidas_QNAME, RespuestaConsultaLRFacturasRecibidasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasClienteType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasClienteType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFactInformadasCliente")
    public JAXBElement<RespuestaConsultaLRFactInformadasClienteType> createRespuestaConsultaLRFactInformadasCliente(RespuestaConsultaLRFactInformadasClienteType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFactInformadasCliente_QNAME, RespuestaConsultaLRFactInformadasClienteType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasAgrupadasClienteType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasAgrupadasClienteType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFactInformadasAgrupadasCliente")
    public JAXBElement<RespuestaConsultaLRFactInformadasAgrupadasClienteType> createRespuestaConsultaLRFactInformadasAgrupadasCliente(RespuestaConsultaLRFactInformadasAgrupadasClienteType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFactInformadasAgrupadasCliente_QNAME, RespuestaConsultaLRFactInformadasAgrupadasClienteType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasProveedorType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasProveedorType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFactInformadasProveedor")
    public JAXBElement<RespuestaConsultaLRFactInformadasProveedorType> createRespuestaConsultaLRFactInformadasProveedor(RespuestaConsultaLRFactInformadasProveedorType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFactInformadasProveedor_QNAME, RespuestaConsultaLRFactInformadasProveedorType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasAgrupadasProveedorType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFactInformadasAgrupadasProveedorType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFactInformadasAgrupadasProveedor")
    public JAXBElement<RespuestaConsultaLRFactInformadasAgrupadasProveedorType> createRespuestaConsultaLRFactInformadasAgrupadasProveedor(RespuestaConsultaLRFactInformadasAgrupadasProveedorType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFactInformadasAgrupadasProveedor_QNAME, RespuestaConsultaLRFactInformadasAgrupadasProveedorType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFacturasEmitidasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRFacturasEmitidasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRFacturasEmitidas")
    public JAXBElement<RespuestaConsultaLRFacturasEmitidasType> createRespuestaConsultaLRFacturasEmitidas(RespuestaConsultaLRFacturasEmitidasType value) {
        return new JAXBElement<>(_RespuestaConsultaLRFacturasEmitidas_QNAME, RespuestaConsultaLRFacturasEmitidasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRBienesInversionType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRBienesInversionType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRBienesInversion")
    public JAXBElement<RespuestaConsultaLRBienesInversionType> createRespuestaConsultaLRBienesInversion(RespuestaConsultaLRBienesInversionType value) {
        return new JAXBElement<>(_RespuestaConsultaLRBienesInversion_QNAME, RespuestaConsultaLRBienesInversionType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRDetOperIntracomunitariasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRDetOperIntracomunitariasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRDetOperIntracomunitarias")
    public JAXBElement<RespuestaConsultaLRDetOperIntracomunitariasType> createRespuestaConsultaLRDetOperIntracomunitarias(RespuestaConsultaLRDetOperIntracomunitariasType value) {
        return new JAXBElement<>(_RespuestaConsultaLRDetOperIntracomunitarias_QNAME, RespuestaConsultaLRDetOperIntracomunitariasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRCobrosMetalicoType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRCobrosMetalicoType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRCobrosMetalico")
    public JAXBElement<RespuestaConsultaLRCobrosMetalicoType> createRespuestaConsultaLRCobrosMetalico(RespuestaConsultaLRCobrosMetalicoType value) {
        return new JAXBElement<>(_RespuestaConsultaLRCobrosMetalico_QNAME, RespuestaConsultaLRCobrosMetalicoType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRAgenciasViajesType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRAgenciasViajesType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRAgenciasViajes")
    public JAXBElement<RespuestaConsultaLRAgenciasViajesType> createRespuestaConsultaLRAgenciasViajes(RespuestaConsultaLRAgenciasViajesType value) {
        return new JAXBElement<>(_RespuestaConsultaLRAgenciasViajes_QNAME, RespuestaConsultaLRAgenciasViajesType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLROperacionesSegurosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLROperacionesSegurosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLROperacionesSeguros")
    public JAXBElement<RespuestaConsultaLROperacionesSegurosType> createRespuestaConsultaLROperacionesSeguros(RespuestaConsultaLROperacionesSegurosType value) {
        return new JAXBElement<>(_RespuestaConsultaLROperacionesSeguros_QNAME, RespuestaConsultaLROperacionesSegurosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaCobrosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaCobrosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaCobros")
    public JAXBElement<RespuestaConsultaCobrosType> createRespuestaConsultaCobros(RespuestaConsultaCobrosType value) {
        return new JAXBElement<>(_RespuestaConsultaCobros_QNAME, RespuestaConsultaCobrosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaInmueblesAdicionalesType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaInmueblesAdicionalesType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaInmueblesAdicionales")
    public JAXBElement<RespuestaConsultaInmueblesAdicionalesType> createRespuestaConsultaInmueblesAdicionales(RespuestaConsultaInmueblesAdicionalesType value) {
        return new JAXBElement<>(_RespuestaConsultaInmueblesAdicionales_QNAME, RespuestaConsultaInmueblesAdicionalesType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaPagosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaPagosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaPagos")
    public JAXBElement<RespuestaConsultaPagosType> createRespuestaConsultaPagos(RespuestaConsultaPagosType value) {
        return new JAXBElement<>(_RespuestaConsultaPagos_QNAME, RespuestaConsultaPagosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLLAAType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLLAAType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLLAA")
    public JAXBElement<RespuestaConsultaLLAAType> createRespuestaConsultaLLAA(RespuestaConsultaLLAAType value) {
        return new JAXBElement<>(_RespuestaConsultaLLAA_QNAME, RespuestaConsultaLLAAType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRVentaBienesConsignaType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RespuestaConsultaLRVentaBienesConsignaType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", name = "RespuestaConsultaLRVentaBienesConsigna")
    public JAXBElement<RespuestaConsultaLRVentaBienesConsignaType> createRespuestaConsultaLRVentaBienesConsigna(RespuestaConsultaLRVentaBienesConsignaType value) {
        return new JAXBElement<>(_RespuestaConsultaLRVentaBienesConsigna_QNAME, RespuestaConsultaLRVentaBienesConsignaType.class, null, value);
    }

}
