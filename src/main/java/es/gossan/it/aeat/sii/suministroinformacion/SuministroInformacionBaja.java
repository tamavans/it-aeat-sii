
package es.gossan.it.aeat.sii.suministroinformacion;

import es.gossan.it.aeat.sii.suministrolr.BajaLRAgenciasViajes;
import es.gossan.it.aeat.sii.suministrolr.BajaLRBienesInversion;
import es.gossan.it.aeat.sii.suministrolr.BajaLRCobrosMetalico;
import es.gossan.it.aeat.sii.suministrolr.BajaLRDetOperacionIntracomunitaria;
import es.gossan.it.aeat.sii.suministrolr.BajaLRFacturasEmitidas;
import es.gossan.it.aeat.sii.suministrolr.BajaLRFacturasRecibidas;
import es.gossan.it.aeat.sii.suministrolr.BajaLROperacionesSeguros;
import es.gossan.it.aeat.sii.suministrolr.BajaLRVentaBienesConsigna;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 *  Sii - Suministro Inmediato de Información, compuesto por datos 
 * 			                              de contexto y una secuencia de 1 o más registros. 
 * 
 * <p>Clase Java para SuministroInformacionBaja complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="SuministroInformacionBaja"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Cabecera" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}CabeceraSiiBaja"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SuministroInformacionBaja", propOrder = {
    "cabecera"
})
@XmlSeeAlso({
    BajaLRVentaBienesConsigna.class,
    BajaLRDetOperacionIntracomunitaria.class,
    BajaLROperacionesSeguros.class,
    BajaLRCobrosMetalico.class,
    BajaLRAgenciasViajes.class,
    BajaLRBienesInversion.class,
    BajaLRFacturasRecibidas.class,
    BajaLRFacturasEmitidas.class
})
public class SuministroInformacionBaja {

    @XmlElement(name = "Cabecera", required = true)
    protected CabeceraSiiBaja cabecera;

    /**
     * Obtiene el valor de la propiedad cabecera.
     * 
     * @return
     *     possible object is
     *     {@link CabeceraSiiBaja }
     *     
     */
    public CabeceraSiiBaja getCabecera() {
        return cabecera;
    }

    /**
     * Define el valor de la propiedad cabecera.
     * 
     * @param value
     *     allowed object is
     *     {@link CabeceraSiiBaja }
     *     
     */
    public void setCabecera(CabeceraSiiBaja value) {
        this.cabecera = value;
    }

}
