
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRFactInformadasAgrupadasProveedorType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRFactInformadasAgrupadasProveedorType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRFacturasAgrupadasProveedorType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRFactInformadasAgrupadasProveedor" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRFactInformadasAgrupadasProveedorType", propOrder = {
    "registroRespuestaConsultaLRFactInformadasAgrupadasProveedor"
})
public class RespuestaConsultaLRFactInformadasAgrupadasProveedorType
    extends RespuestaConsultaLRFacturasAgrupadasProveedorType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRFactInformadasAgrupadasProveedor")
    protected List<RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType> registroRespuestaConsultaLRFactInformadasAgrupadasProveedor;

    /**
     * Gets the value of the registroRespuestaConsultaLRFactInformadasAgrupadasProveedor property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRFactInformadasAgrupadasProveedor property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRFactInformadasAgrupadasProveedor().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRFactInformadasAgrupadasProveedor property.
     */
    public List<RegistroRespuestaConsultaFactInformadasAgrupadasProveedorType> getRegistroRespuestaConsultaLRFactInformadasAgrupadasProveedor() {
        if (registroRespuestaConsultaLRFactInformadasAgrupadasProveedor == null) {
            registroRespuestaConsultaLRFactInformadasAgrupadasProveedor = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRFactInformadasAgrupadasProveedor;
    }

}
