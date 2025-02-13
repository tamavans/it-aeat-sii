
package es.gossan.it.aeat.sii.suministroinformacion;

import es.gossan.it.aeat.sii.consultalr.ConsultaCobrosType;
import es.gossan.it.aeat.sii.consultalr.ConsultaInmueblesAdicionalesType;
import es.gossan.it.aeat.sii.consultalr.ConsultaLLAAType;
import es.gossan.it.aeat.sii.consultalr.ConsultaPagosType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaAgenciasViajesType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaBienesInversionType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaCobrosMetalicoType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaDetOperIntracomunitariasType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaEmitidasType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaLROperacionesSegurosType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaRecibidasType;
import es.gossan.it.aeat.sii.consultalr.LRConsultaVentaBienesConsignaType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaFacturaCobrosType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaFacturaPagosType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaInmueblesType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaLRFacturasType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaLRLLAAType;
import es.gossan.it.aeat.sii.respuestaconsultalr.RespuestaConsultaLRVentaBVType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 *  Sii - Suministro Inmediato de Información, compuesto por datos 
 * 			                              de contexto y una secuencia de 1 o más registros. 
 * 
 * <p>Clase Java para ConsultaInformacion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ConsultaInformacion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Cabecera" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}CabeceraConsultaSii"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaInformacion", propOrder = {
    "cabecera"
})
@XmlSeeAlso({
    LRConsultaRecibidasType.class,
    LRConsultaEmitidasType.class,
    LRConsultaBienesInversionType.class,
    LRConsultaDetOperIntracomunitariasType.class,
    LRConsultaCobrosMetalicoType.class,
    LRConsultaAgenciasViajesType.class,
    ConsultaCobrosType.class,
    ConsultaInmueblesAdicionalesType.class,
    ConsultaPagosType.class,
    LRConsultaLROperacionesSegurosType.class,
    LRConsultaVentaBienesConsignaType.class,
    ConsultaLLAAType.class,
    RespuestaConsultaLRLLAAType.class,
    RespuestaConsultaLRFacturasType.class,
    RespuestaConsultaLRVentaBVType.class,
    RespuestaConsultaFacturaCobrosType.class,
    RespuestaConsultaInmueblesType.class,
    RespuestaConsultaFacturaPagosType.class
})
public class ConsultaInformacion {

    @XmlElement(name = "Cabecera", required = true)
    protected CabeceraConsultaSii cabecera;

    /**
     * Obtiene el valor de la propiedad cabecera.
     * 
     * @return
     *     possible object is
     *     {@link CabeceraConsultaSii }
     *     
     */
    public CabeceraConsultaSii getCabecera() {
        return cabecera;
    }

    /**
     * Define el valor de la propiedad cabecera.
     * 
     * @param value
     *     allowed object is
     *     {@link CabeceraConsultaSii }
     *     
     */
    public void setCabecera(CabeceraConsultaSii value) {
        this.cabecera = value;
    }

}
