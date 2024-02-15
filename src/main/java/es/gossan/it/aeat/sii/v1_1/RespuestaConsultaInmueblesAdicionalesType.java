
package es.gossan.it.aeat.sii.v1_1;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaInmueblesAdicionalesType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RespuestaConsultaInmueblesAdicionalesType">
 *   &lt;complexContent>
 *     &lt;extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaInmueblesType">
 *       &lt;sequence>
 *         &lt;element name="RegistroRespuestaConsultaInmueblesAdicionales" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaInmueblesAdicionalesType" maxOccurs="10000" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaInmueblesAdicionalesType", namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd", propOrder = {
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
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaInmueblesAdicionales property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRegistroRespuestaConsultaInmueblesAdicionales().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaInmueblesAdicionalesType }
     * 
     * 
     */
    public List<RegistroRespuestaConsultaInmueblesAdicionalesType> getRegistroRespuestaConsultaInmueblesAdicionales() {
        if (registroRespuestaConsultaInmueblesAdicionales == null) {
            registroRespuestaConsultaInmueblesAdicionales = new ArrayList<RegistroRespuestaConsultaInmueblesAdicionalesType>();
        }
        return this.registroRespuestaConsultaInmueblesAdicionales;
    }

}
