
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DetalleExentaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="DetalleExentaType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CausaExencion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}CausaExencionType" minOccurs="0"/>
 *         <element name="BaseImponible" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}ImporteSgn12.2Type"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DetalleExentaType", propOrder = {
    "causaExencion",
    "baseImponible"
})
public class DetalleExentaType {

    @XmlElement(name = "CausaExencion")
    @XmlSchemaType(name = "string")
    protected CausaExencionType causaExencion;
    @XmlElement(name = "BaseImponible", required = true)
    protected String baseImponible;

    /**
     * Obtiene el valor de la propiedad causaExencion.
     * 
     * @return
     *     possible object is
     *     {@link CausaExencionType }
     *     
     */
    public CausaExencionType getCausaExencion() {
        return causaExencion;
    }

    /**
     * Define el valor de la propiedad causaExencion.
     * 
     * @param value
     *     allowed object is
     *     {@link CausaExencionType }
     *     
     */
    public void setCausaExencion(CausaExencionType value) {
        this.causaExencion = value;
    }

    /**
     * Obtiene el valor de la propiedad baseImponible.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBaseImponible() {
        return baseImponible;
    }

    /**
     * Define el valor de la propiedad baseImponible.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBaseImponible(String value) {
        this.baseImponible = value;
    }

}
