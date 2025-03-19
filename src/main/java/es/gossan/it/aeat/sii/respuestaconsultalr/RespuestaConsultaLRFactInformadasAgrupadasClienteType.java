
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRFactInformadasAgrupadasClienteType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRFactInformadasAgrupadasClienteType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRFacturasAgrupadasClienteType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRFactInformadasAgrupadasCliente" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaFactInformadasAgrupadasClienteType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRFactInformadasAgrupadasClienteType", propOrder = {
    "registroRespuestaConsultaLRFactInformadasAgrupadasCliente"
})
public class RespuestaConsultaLRFactInformadasAgrupadasClienteType
    extends RespuestaConsultaLRFacturasAgrupadasClienteType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRFactInformadasAgrupadasCliente")
    protected List<RegistroRespuestaConsultaFactInformadasAgrupadasClienteType> registroRespuestaConsultaLRFactInformadasAgrupadasCliente;

    /**
     * Gets the value of the registroRespuestaConsultaLRFactInformadasAgrupadasCliente property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRFactInformadasAgrupadasCliente property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRFactInformadasAgrupadasCliente().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaFactInformadasAgrupadasClienteType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRFactInformadasAgrupadasCliente property.
     */
    public List<RegistroRespuestaConsultaFactInformadasAgrupadasClienteType> getRegistroRespuestaConsultaLRFactInformadasAgrupadasCliente() {
        if (registroRespuestaConsultaLRFactInformadasAgrupadasCliente == null) {
            registroRespuestaConsultaLRFactInformadasAgrupadasCliente = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRFactInformadasAgrupadasCliente;
    }

}
