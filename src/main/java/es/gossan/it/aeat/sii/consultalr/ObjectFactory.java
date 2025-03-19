
package es.gossan.it.aeat.sii.consultalr;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gossan.it.aeat.sii.consultalr package. 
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

    private static final QName _ConsultaLRFacturasRecibidas_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFacturasRecibidas");
    private static final QName _ConsultaLRFacturasEmitidas_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFacturasEmitidas");
    private static final QName _ConsultaLRFactInformadasCliente_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFactInformadasCliente");
    private static final QName _ConsultaLRFactInformadasAgrupadasCliente_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFactInformadasAgrupadasCliente");
    private static final QName _ConsultaLRFactInformadasProveedor_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFactInformadasProveedor");
    private static final QName _ConsultaLRFactInformadasAgrupadasProveedor_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRFactInformadasAgrupadasProveedor");
    private static final QName _ConsultaLRBienesInversion_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRBienesInversion");
    private static final QName _ConsultaLRDetOperIntracomunitarias_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRDetOperIntracomunitarias");
    private static final QName _ConsultaLRCobrosMetalico_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRCobrosMetalico");
    private static final QName _ConsultaLRAgenciasViajes_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRAgenciasViajes");
    private static final QName _ConsultaCobros_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaCobros");
    private static final QName _ConsultaInmueblesAdicionales_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaInmueblesAdicionales");
    private static final QName _ConsultaPagos_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaPagos");
    private static final QName _ConsultaLROperacionesSeguros_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLROperacionesSeguros");
    private static final QName _ConsultaLRConsultaVentaBienesConsigna_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLRConsultaVentaBienesConsigna");
    private static final QName _ConsultaLLAA_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", "ConsultaLLAA");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gossan.it.aeat.sii.consultalr
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link LRFiltroVentaBienesConsignaType }
     * 
     * @return
     *     the new instance of {@link LRFiltroVentaBienesConsignaType }
     */
    public LRFiltroVentaBienesConsignaType createLRFiltroVentaBienesConsignaType() {
        return new LRFiltroVentaBienesConsignaType();
    }

    /**
     * Create an instance of {@link LRFiltroAgenciasViajesType }
     * 
     * @return
     *     the new instance of {@link LRFiltroAgenciasViajesType }
     */
    public LRFiltroAgenciasViajesType createLRFiltroAgenciasViajesType() {
        return new LRFiltroAgenciasViajesType();
    }

    /**
     * Create an instance of {@link LRFiltroCobrosMetalicoType }
     * 
     * @return
     *     the new instance of {@link LRFiltroCobrosMetalicoType }
     */
    public LRFiltroCobrosMetalicoType createLRFiltroCobrosMetalicoType() {
        return new LRFiltroCobrosMetalicoType();
    }

    /**
     * Create an instance of {@link LRFiltroOperacionesSegurosType }
     * 
     * @return
     *     the new instance of {@link LRFiltroOperacionesSegurosType }
     */
    public LRFiltroOperacionesSegurosType createLRFiltroOperacionesSegurosType() {
        return new LRFiltroOperacionesSegurosType();
    }

    /**
     * Create an instance of {@link LRConsultaRecibidasType }
     * 
     * @return
     *     the new instance of {@link LRConsultaRecibidasType }
     */
    public LRConsultaRecibidasType createLRConsultaRecibidasType() {
        return new LRConsultaRecibidasType();
    }

    /**
     * Create an instance of {@link LRConsultaEmitidasType }
     * 
     * @return
     *     the new instance of {@link LRConsultaEmitidasType }
     */
    public LRConsultaEmitidasType createLRConsultaEmitidasType() {
        return new LRConsultaEmitidasType();
    }

    /**
     * Create an instance of {@link ConsultaLRFactInformadasClienteType }
     * 
     * @return
     *     the new instance of {@link ConsultaLRFactInformadasClienteType }
     */
    public ConsultaLRFactInformadasClienteType createConsultaLRFactInformadasClienteType() {
        return new ConsultaLRFactInformadasClienteType();
    }

    /**
     * Create an instance of {@link ConsultaLRFactInformadasAgrupadasClienteType }
     * 
     * @return
     *     the new instance of {@link ConsultaLRFactInformadasAgrupadasClienteType }
     */
    public ConsultaLRFactInformadasAgrupadasClienteType createConsultaLRFactInformadasAgrupadasClienteType() {
        return new ConsultaLRFactInformadasAgrupadasClienteType();
    }

    /**
     * Create an instance of {@link ConsultaLRFactInformadasProveedorType }
     * 
     * @return
     *     the new instance of {@link ConsultaLRFactInformadasProveedorType }
     */
    public ConsultaLRFactInformadasProveedorType createConsultaLRFactInformadasProveedorType() {
        return new ConsultaLRFactInformadasProveedorType();
    }

    /**
     * Create an instance of {@link ConsultaLRFactInformadasAgrupadasProveedorType }
     * 
     * @return
     *     the new instance of {@link ConsultaLRFactInformadasAgrupadasProveedorType }
     */
    public ConsultaLRFactInformadasAgrupadasProveedorType createConsultaLRFactInformadasAgrupadasProveedorType() {
        return new ConsultaLRFactInformadasAgrupadasProveedorType();
    }

    /**
     * Create an instance of {@link LRConsultaBienesInversionType }
     * 
     * @return
     *     the new instance of {@link LRConsultaBienesInversionType }
     */
    public LRConsultaBienesInversionType createLRConsultaBienesInversionType() {
        return new LRConsultaBienesInversionType();
    }

    /**
     * Create an instance of {@link LRConsultaDetOperIntracomunitariasType }
     * 
     * @return
     *     the new instance of {@link LRConsultaDetOperIntracomunitariasType }
     */
    public LRConsultaDetOperIntracomunitariasType createLRConsultaDetOperIntracomunitariasType() {
        return new LRConsultaDetOperIntracomunitariasType();
    }

    /**
     * Create an instance of {@link LRConsultaCobrosMetalicoType }
     * 
     * @return
     *     the new instance of {@link LRConsultaCobrosMetalicoType }
     */
    public LRConsultaCobrosMetalicoType createLRConsultaCobrosMetalicoType() {
        return new LRConsultaCobrosMetalicoType();
    }

    /**
     * Create an instance of {@link LRConsultaAgenciasViajesType }
     * 
     * @return
     *     the new instance of {@link LRConsultaAgenciasViajesType }
     */
    public LRConsultaAgenciasViajesType createLRConsultaAgenciasViajesType() {
        return new LRConsultaAgenciasViajesType();
    }

    /**
     * Create an instance of {@link ConsultaCobrosType }
     * 
     * @return
     *     the new instance of {@link ConsultaCobrosType }
     */
    public ConsultaCobrosType createConsultaCobrosType() {
        return new ConsultaCobrosType();
    }

    /**
     * Create an instance of {@link ConsultaInmueblesAdicionalesType }
     * 
     * @return
     *     the new instance of {@link ConsultaInmueblesAdicionalesType }
     */
    public ConsultaInmueblesAdicionalesType createConsultaInmueblesAdicionalesType() {
        return new ConsultaInmueblesAdicionalesType();
    }

    /**
     * Create an instance of {@link ConsultaPagosType }
     * 
     * @return
     *     the new instance of {@link ConsultaPagosType }
     */
    public ConsultaPagosType createConsultaPagosType() {
        return new ConsultaPagosType();
    }

    /**
     * Create an instance of {@link LRConsultaLROperacionesSegurosType }
     * 
     * @return
     *     the new instance of {@link LRConsultaLROperacionesSegurosType }
     */
    public LRConsultaLROperacionesSegurosType createLRConsultaLROperacionesSegurosType() {
        return new LRConsultaLROperacionesSegurosType();
    }

    /**
     * Create an instance of {@link LRConsultaVentaBienesConsignaType }
     * 
     * @return
     *     the new instance of {@link LRConsultaVentaBienesConsignaType }
     */
    public LRConsultaVentaBienesConsignaType createLRConsultaVentaBienesConsignaType() {
        return new LRConsultaVentaBienesConsignaType();
    }

    /**
     * Create an instance of {@link ConsultaLLAAType }
     * 
     * @return
     *     the new instance of {@link ConsultaLLAAType }
     */
    public ConsultaLLAAType createConsultaLLAAType() {
        return new ConsultaLLAAType();
    }

    /**
     * Create an instance of {@link LRFiltroEmitidasType }
     * 
     * @return
     *     the new instance of {@link LRFiltroEmitidasType }
     */
    public LRFiltroEmitidasType createLRFiltroEmitidasType() {
        return new LRFiltroEmitidasType();
    }

    /**
     * Create an instance of {@link LRFiltroFactInformadasClienteType }
     * 
     * @return
     *     the new instance of {@link LRFiltroFactInformadasClienteType }
     */
    public LRFiltroFactInformadasClienteType createLRFiltroFactInformadasClienteType() {
        return new LRFiltroFactInformadasClienteType();
    }

    /**
     * Create an instance of {@link LRFiltroFactInformadasAgrupadasClienteType }
     * 
     * @return
     *     the new instance of {@link LRFiltroFactInformadasAgrupadasClienteType }
     */
    public LRFiltroFactInformadasAgrupadasClienteType createLRFiltroFactInformadasAgrupadasClienteType() {
        return new LRFiltroFactInformadasAgrupadasClienteType();
    }

    /**
     * Create an instance of {@link LRFiltroFactInformadasProveedorType }
     * 
     * @return
     *     the new instance of {@link LRFiltroFactInformadasProveedorType }
     */
    public LRFiltroFactInformadasProveedorType createLRFiltroFactInformadasProveedorType() {
        return new LRFiltroFactInformadasProveedorType();
    }

    /**
     * Create an instance of {@link LRFiltroFactInformadasAgrupadasProveedorType }
     * 
     * @return
     *     the new instance of {@link LRFiltroFactInformadasAgrupadasProveedorType }
     */
    public LRFiltroFactInformadasAgrupadasProveedorType createLRFiltroFactInformadasAgrupadasProveedorType() {
        return new LRFiltroFactInformadasAgrupadasProveedorType();
    }

    /**
     * Create an instance of {@link LRFiltroRecibidasType }
     * 
     * @return
     *     the new instance of {@link LRFiltroRecibidasType }
     */
    public LRFiltroRecibidasType createLRFiltroRecibidasType() {
        return new LRFiltroRecibidasType();
    }

    /**
     * Create an instance of {@link LRFiltroBienInversionType }
     * 
     * @return
     *     the new instance of {@link LRFiltroBienInversionType }
     */
    public LRFiltroBienInversionType createLRFiltroBienInversionType() {
        return new LRFiltroBienInversionType();
    }

    /**
     * Create an instance of {@link LRFiltroDetOperIntracomunitariasType }
     * 
     * @return
     *     the new instance of {@link LRFiltroDetOperIntracomunitariasType }
     */
    public LRFiltroDetOperIntracomunitariasType createLRFiltroDetOperIntracomunitariasType() {
        return new LRFiltroDetOperIntracomunitariasType();
    }

    /**
     * Create an instance of {@link LRFiltroCobrosType }
     * 
     * @return
     *     the new instance of {@link LRFiltroCobrosType }
     */
    public LRFiltroCobrosType createLRFiltroCobrosType() {
        return new LRFiltroCobrosType();
    }

    /**
     * Create an instance of {@link LRFiltroInmueblesAdicionalesType }
     * 
     * @return
     *     the new instance of {@link LRFiltroInmueblesAdicionalesType }
     */
    public LRFiltroInmueblesAdicionalesType createLRFiltroInmueblesAdicionalesType() {
        return new LRFiltroInmueblesAdicionalesType();
    }

    /**
     * Create an instance of {@link LRFiltroPagosType }
     * 
     * @return
     *     the new instance of {@link LRFiltroPagosType }
     */
    public LRFiltroPagosType createLRFiltroPagosType() {
        return new LRFiltroPagosType();
    }

    /**
     * Create an instance of {@link LRFiltroConsultaLLAAType }
     * 
     * @return
     *     the new instance of {@link LRFiltroConsultaLLAAType }
     */
    public LRFiltroConsultaLLAAType createLRFiltroConsultaLLAAType() {
        return new LRFiltroConsultaLLAAType();
    }

    /**
     * Create an instance of {@link LRFiltroVentaBienesConsignaType.ClavePaginacion }
     * 
     * @return
     *     the new instance of {@link LRFiltroVentaBienesConsignaType.ClavePaginacion }
     */
    public LRFiltroVentaBienesConsignaType.ClavePaginacion createLRFiltroVentaBienesConsignaTypeClavePaginacion() {
        return new LRFiltroVentaBienesConsignaType.ClavePaginacion();
    }

    /**
     * Create an instance of {@link LRFiltroAgenciasViajesType.ClavePaginacion }
     * 
     * @return
     *     the new instance of {@link LRFiltroAgenciasViajesType.ClavePaginacion }
     */
    public LRFiltroAgenciasViajesType.ClavePaginacion createLRFiltroAgenciasViajesTypeClavePaginacion() {
        return new LRFiltroAgenciasViajesType.ClavePaginacion();
    }

    /**
     * Create an instance of {@link LRFiltroCobrosMetalicoType.ClavePaginacion }
     * 
     * @return
     *     the new instance of {@link LRFiltroCobrosMetalicoType.ClavePaginacion }
     */
    public LRFiltroCobrosMetalicoType.ClavePaginacion createLRFiltroCobrosMetalicoTypeClavePaginacion() {
        return new LRFiltroCobrosMetalicoType.ClavePaginacion();
    }

    /**
     * Create an instance of {@link LRFiltroOperacionesSegurosType.ClavePaginacion }
     * 
     * @return
     *     the new instance of {@link LRFiltroOperacionesSegurosType.ClavePaginacion }
     */
    public LRFiltroOperacionesSegurosType.ClavePaginacion createLRFiltroOperacionesSegurosTypeClavePaginacion() {
        return new LRFiltroOperacionesSegurosType.ClavePaginacion();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaRecibidasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaRecibidasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFacturasRecibidas")
    public JAXBElement<LRConsultaRecibidasType> createConsultaLRFacturasRecibidas(LRConsultaRecibidasType value) {
        return new JAXBElement<>(_ConsultaLRFacturasRecibidas_QNAME, LRConsultaRecibidasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaEmitidasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaEmitidasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFacturasEmitidas")
    public JAXBElement<LRConsultaEmitidasType> createConsultaLRFacturasEmitidas(LRConsultaEmitidasType value) {
        return new JAXBElement<>(_ConsultaLRFacturasEmitidas_QNAME, LRConsultaEmitidasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasClienteType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasClienteType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFactInformadasCliente")
    public JAXBElement<ConsultaLRFactInformadasClienteType> createConsultaLRFactInformadasCliente(ConsultaLRFactInformadasClienteType value) {
        return new JAXBElement<>(_ConsultaLRFactInformadasCliente_QNAME, ConsultaLRFactInformadasClienteType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasAgrupadasClienteType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasAgrupadasClienteType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFactInformadasAgrupadasCliente")
    public JAXBElement<ConsultaLRFactInformadasAgrupadasClienteType> createConsultaLRFactInformadasAgrupadasCliente(ConsultaLRFactInformadasAgrupadasClienteType value) {
        return new JAXBElement<>(_ConsultaLRFactInformadasAgrupadasCliente_QNAME, ConsultaLRFactInformadasAgrupadasClienteType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasProveedorType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasProveedorType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFactInformadasProveedor")
    public JAXBElement<ConsultaLRFactInformadasProveedorType> createConsultaLRFactInformadasProveedor(ConsultaLRFactInformadasProveedorType value) {
        return new JAXBElement<>(_ConsultaLRFactInformadasProveedor_QNAME, ConsultaLRFactInformadasProveedorType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasAgrupadasProveedorType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaLRFactInformadasAgrupadasProveedorType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRFactInformadasAgrupadasProveedor")
    public JAXBElement<ConsultaLRFactInformadasAgrupadasProveedorType> createConsultaLRFactInformadasAgrupadasProveedor(ConsultaLRFactInformadasAgrupadasProveedorType value) {
        return new JAXBElement<>(_ConsultaLRFactInformadasAgrupadasProveedor_QNAME, ConsultaLRFactInformadasAgrupadasProveedorType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaBienesInversionType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaBienesInversionType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRBienesInversion")
    public JAXBElement<LRConsultaBienesInversionType> createConsultaLRBienesInversion(LRConsultaBienesInversionType value) {
        return new JAXBElement<>(_ConsultaLRBienesInversion_QNAME, LRConsultaBienesInversionType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaDetOperIntracomunitariasType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaDetOperIntracomunitariasType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRDetOperIntracomunitarias")
    public JAXBElement<LRConsultaDetOperIntracomunitariasType> createConsultaLRDetOperIntracomunitarias(LRConsultaDetOperIntracomunitariasType value) {
        return new JAXBElement<>(_ConsultaLRDetOperIntracomunitarias_QNAME, LRConsultaDetOperIntracomunitariasType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaCobrosMetalicoType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaCobrosMetalicoType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRCobrosMetalico")
    public JAXBElement<LRConsultaCobrosMetalicoType> createConsultaLRCobrosMetalico(LRConsultaCobrosMetalicoType value) {
        return new JAXBElement<>(_ConsultaLRCobrosMetalico_QNAME, LRConsultaCobrosMetalicoType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaAgenciasViajesType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaAgenciasViajesType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRAgenciasViajes")
    public JAXBElement<LRConsultaAgenciasViajesType> createConsultaLRAgenciasViajes(LRConsultaAgenciasViajesType value) {
        return new JAXBElement<>(_ConsultaLRAgenciasViajes_QNAME, LRConsultaAgenciasViajesType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaCobrosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaCobrosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaCobros")
    public JAXBElement<ConsultaCobrosType> createConsultaCobros(ConsultaCobrosType value) {
        return new JAXBElement<>(_ConsultaCobros_QNAME, ConsultaCobrosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaInmueblesAdicionalesType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaInmueblesAdicionalesType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaInmueblesAdicionales")
    public JAXBElement<ConsultaInmueblesAdicionalesType> createConsultaInmueblesAdicionales(ConsultaInmueblesAdicionalesType value) {
        return new JAXBElement<>(_ConsultaInmueblesAdicionales_QNAME, ConsultaInmueblesAdicionalesType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaPagosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaPagosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaPagos")
    public JAXBElement<ConsultaPagosType> createConsultaPagos(ConsultaPagosType value) {
        return new JAXBElement<>(_ConsultaPagos_QNAME, ConsultaPagosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaLROperacionesSegurosType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaLROperacionesSegurosType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLROperacionesSeguros")
    public JAXBElement<LRConsultaLROperacionesSegurosType> createConsultaLROperacionesSeguros(LRConsultaLROperacionesSegurosType value) {
        return new JAXBElement<>(_ConsultaLROperacionesSeguros_QNAME, LRConsultaLROperacionesSegurosType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LRConsultaVentaBienesConsignaType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link LRConsultaVentaBienesConsignaType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLRConsultaVentaBienesConsigna")
    public JAXBElement<LRConsultaVentaBienesConsignaType> createConsultaLRConsultaVentaBienesConsigna(LRConsultaVentaBienesConsignaType value) {
        return new JAXBElement<>(_ConsultaLRConsultaVentaBienesConsigna_QNAME, LRConsultaVentaBienesConsignaType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaLLAAType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaLLAAType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", name = "ConsultaLLAA")
    public JAXBElement<ConsultaLLAAType> createConsultaLLAA(ConsultaLLAAType value) {
        return new JAXBElement<>(_ConsultaLLAA_QNAME, ConsultaLLAAType.class, null, value);
    }

}
