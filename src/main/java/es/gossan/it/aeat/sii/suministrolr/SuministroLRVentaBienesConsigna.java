
package es.gossan.it.aeat.sii.suministrolr;

import java.util.ArrayList;
import java.util.List;
import es.gossan.it.aeat.sii.suministroinformacion.SuministroInformacion;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}SuministroInformacion"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="RegistroLRDetOperacionIntracomunitariaVentasEnConsigna" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroLR.xsd}LRVentaBienesConsignaType" maxOccurs="10000"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "registroLRDetOperacionIntracomunitariaVentasEnConsigna"
})
@XmlRootElement(name = "SuministroLRVentaBienesConsigna")
public class SuministroLRVentaBienesConsigna
    extends SuministroInformacion
{

    @XmlElement(name = "RegistroLRDetOperacionIntracomunitariaVentasEnConsigna", required = true)
    protected List<LRVentaBienesConsignaType> registroLRDetOperacionIntracomunitariaVentasEnConsigna;

    /**
     * Gets the value of the registroLRDetOperacionIntracomunitariaVentasEnConsigna property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the registroLRDetOperacionIntracomunitariaVentasEnConsigna property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRegistroLRDetOperacionIntracomunitariaVentasEnConsigna().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LRVentaBienesConsignaType }
     * 
     * 
     */
    public List<LRVentaBienesConsignaType> getRegistroLRDetOperacionIntracomunitariaVentasEnConsigna() {
        if (registroLRDetOperacionIntracomunitariaVentasEnConsigna == null) {
            registroLRDetOperacionIntracomunitariaVentasEnConsigna = new ArrayList<LRVentaBienesConsignaType>();
        }
        return this.registroLRDetOperacionIntracomunitariaVentasEnConsigna;
    }

}
