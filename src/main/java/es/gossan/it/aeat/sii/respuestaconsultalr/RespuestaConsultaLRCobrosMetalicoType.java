
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRCobrosMetalicoType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRCobrosMetalicoType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRFacturasType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRCobrosMetalico" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaCobrosMetalicoType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRCobrosMetalicoType", propOrder = {
    "registroRespuestaConsultaLRCobrosMetalico"
})
public class RespuestaConsultaLRCobrosMetalicoType
    extends RespuestaConsultaLRFacturasType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRCobrosMetalico")
    protected List<RegistroRespuestaConsultaCobrosMetalicoType> registroRespuestaConsultaLRCobrosMetalico;

    /**
     * Gets the value of the registroRespuestaConsultaLRCobrosMetalico property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRCobrosMetalico property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRCobrosMetalico().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaCobrosMetalicoType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRCobrosMetalico property.
     */
    public List<RegistroRespuestaConsultaCobrosMetalicoType> getRegistroRespuestaConsultaLRCobrosMetalico() {
        if (registroRespuestaConsultaLRCobrosMetalico == null) {
            registroRespuestaConsultaLRCobrosMetalico = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRCobrosMetalico;
    }

}
