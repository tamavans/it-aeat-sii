
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaInmueblesAdicionalesType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaInmueblesAdicionalesType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaInmueblesType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaInmueblesAdicionales" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaInmueblesAdicionalesType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaInmueblesAdicionalesType", propOrder = {
    "registroRespuestaConsultaInmueblesAdicionales"
})
public class RespuestaConsultaInmueblesAdicionalesType
    extends RespuestaConsultaInmueblesType
{

    @XmlElement(name = "RegistroRespuestaConsultaInmueblesAdicionales")
    protected List<RegistroRespuestaConsultaInmueblesAdicionalesType> registroRespuestaConsultaInmueblesAdicionales;

    /**
     * Gets the value of the registroRespuestaConsultaInmueblesAdicionales property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaInmueblesAdicionales property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaInmueblesAdicionales().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaInmueblesAdicionalesType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaInmueblesAdicionales property.
     */
    public List<RegistroRespuestaConsultaInmueblesAdicionalesType> getRegistroRespuestaConsultaInmueblesAdicionales() {
        if (registroRespuestaConsultaInmueblesAdicionales == null) {
            registroRespuestaConsultaInmueblesAdicionales = new ArrayList<>();
        }
        return this.registroRespuestaConsultaInmueblesAdicionales;
    }

}
