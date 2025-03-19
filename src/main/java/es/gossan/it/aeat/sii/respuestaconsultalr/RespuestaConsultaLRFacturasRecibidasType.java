
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRFacturasRecibidasType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRFacturasRecibidasType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRFacturasType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRFacturasRecibidas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaRecibidasType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRFacturasRecibidasType", propOrder = {
    "registroRespuestaConsultaLRFacturasRecibidas"
})
public class RespuestaConsultaLRFacturasRecibidasType
    extends RespuestaConsultaLRFacturasType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRFacturasRecibidas")
    protected List<RegistroRespuestaConsultaRecibidasType> registroRespuestaConsultaLRFacturasRecibidas;

    /**
     * Gets the value of the registroRespuestaConsultaLRFacturasRecibidas property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRFacturasRecibidas property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRFacturasRecibidas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaRecibidasType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRFacturasRecibidas property.
     */
    public List<RegistroRespuestaConsultaRecibidasType> getRegistroRespuestaConsultaLRFacturasRecibidas() {
        if (registroRespuestaConsultaLRFacturasRecibidas == null) {
            registroRespuestaConsultaLRFacturasRecibidas = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRFacturasRecibidas;
    }

}
