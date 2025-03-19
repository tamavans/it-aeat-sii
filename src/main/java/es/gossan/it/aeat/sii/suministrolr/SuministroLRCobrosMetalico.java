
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
 * <p>Clase Java para anonymous complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}SuministroInformacion">
 *       <sequence>
 *         <element name="RegistroLRCobrosMetalico" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroLR.xsd}LRCobrosMetalicoType" maxOccurs="10000"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "registroLRCobrosMetalico"
})
@XmlRootElement(name = "SuministroLRCobrosMetalico")
public class SuministroLRCobrosMetalico
    extends SuministroInformacion
{

    @XmlElement(name = "RegistroLRCobrosMetalico", required = true)
    protected List<LRCobrosMetalicoType> registroLRCobrosMetalico;

    /**
     * Gets the value of the registroLRCobrosMetalico property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroLRCobrosMetalico property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroLRCobrosMetalico().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LRCobrosMetalicoType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroLRCobrosMetalico property.
     */
    public List<LRCobrosMetalicoType> getRegistroLRCobrosMetalico() {
        if (registroLRCobrosMetalico == null) {
            registroLRCobrosMetalico = new ArrayList<>();
        }
        return this.registroLRCobrosMetalico;
    }

}
