
package es.gossan.it.aeat.sii.suministrolr;

import java.util.ArrayList;
import java.util.List;
import es.gossan.it.aeat.sii.suministroinformacion.SuministroInformacionInmuebles;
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
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}SuministroInformacionInmuebles">
 *       <sequence>
 *         <element name="RegistroLRInmueblesAdicionales" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroLR.xsd}LRInmueblesType" maxOccurs="10000"/>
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
    "registroLRInmueblesAdicionales"
})
@XmlRootElement(name = "SuministroLRInmueblesAdicionales")
public class SuministroLRInmueblesAdicionales
    extends SuministroInformacionInmuebles
{

    @XmlElement(name = "RegistroLRInmueblesAdicionales", required = true)
    protected List<LRInmueblesType> registroLRInmueblesAdicionales;

    /**
     * Gets the value of the registroLRInmueblesAdicionales property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroLRInmueblesAdicionales property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroLRInmueblesAdicionales().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LRInmueblesType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroLRInmueblesAdicionales property.
     */
    public List<LRInmueblesType> getRegistroLRInmueblesAdicionales() {
        if (registroLRInmueblesAdicionales == null) {
            registroLRInmueblesAdicionales = new ArrayList<>();
        }
        return this.registroLRInmueblesAdicionales;
    }

}
