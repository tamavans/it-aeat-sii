
package es.gossan.it.aeat.sii.suministroinformacion;

import es.gossan.it.aeat.sii.suministrolr.SuministroLRAgenciasViajes;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRBienesInversion;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRCobrosMetalico;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRDetOperacionIntracomunitaria;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasEmitidas;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasRecibidas;
import es.gossan.it.aeat.sii.suministrolr.SuministroLROperacionesSeguros;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRVentaBienesConsigna;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 *  Sii - Suministro Inmediato de Información, compuesto por datos 
 * 			                              de contexto y una secuencia de 1 o más registros. 
 * 
 * <p>Clase Java para SuministroInformacion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="SuministroInformacion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Cabecera" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}CabeceraSii"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SuministroInformacion", propOrder = {
    "cabecera"
})
@XmlSeeAlso({
    SuministroLRVentaBienesConsigna.class,
    SuministroLRDetOperacionIntracomunitaria.class,
    SuministroLROperacionesSeguros.class,
    SuministroLRCobrosMetalico.class,
    SuministroLRAgenciasViajes.class,
    SuministroLRBienesInversion.class,
    SuministroLRFacturasRecibidas.class,
    SuministroLRFacturasEmitidas.class
})
public class SuministroInformacion {

    @XmlElement(name = "Cabecera", required = true)
    protected CabeceraSii cabecera;

    /**
     * Obtiene el valor de la propiedad cabecera.
     * 
     * @return
     *     possible object is
     *     {@link CabeceraSii }
     *     
     */
    public CabeceraSii getCabecera() {
        return cabecera;
    }

    /**
     * Define el valor de la propiedad cabecera.
     * 
     * @param value
     *     allowed object is
     *     {@link CabeceraSii }
     *     
     */
    public void setCabecera(CabeceraSii value) {
        this.cabecera = value;
    }

}
