
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRAgenciasViajesType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRAgenciasViajesType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRFacturasType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRAgenciasViajes" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaAgenciasViajesType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRAgenciasViajesType", propOrder = {
    "registroRespuestaConsultaLRAgenciasViajes"
})
public class RespuestaConsultaLRAgenciasViajesType
    extends RespuestaConsultaLRFacturasType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRAgenciasViajes")
    protected List<RegistroRespuestaConsultaAgenciasViajesType> registroRespuestaConsultaLRAgenciasViajes;

    /**
     * Gets the value of the registroRespuestaConsultaLRAgenciasViajes property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRAgenciasViajes property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRAgenciasViajes().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaAgenciasViajesType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRAgenciasViajes property.
     */
    public List<RegistroRespuestaConsultaAgenciasViajesType> getRegistroRespuestaConsultaLRAgenciasViajes() {
        if (registroRespuestaConsultaLRAgenciasViajes == null) {
            registroRespuestaConsultaLRAgenciasViajes = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRAgenciasViajes;
    }

}
