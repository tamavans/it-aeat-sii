
package es.gossan.it.aeat.sii.respuestaconsultalr;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RespuestaConsultaLRVentaBienesConsignaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaConsultaLRVentaBienesConsignaType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RespuestaConsultaLRVentaBVType">
 *       <sequence>
 *         <element name="RegistroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}RegistroRespuestaConsultaVentaBienesConsignaType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaConsultaLRVentaBienesConsignaType", propOrder = {
    "registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna"
})
public class RespuestaConsultaLRVentaBienesConsignaType
    extends RespuestaConsultaLRVentaBVType
{

    @XmlElement(name = "RegistroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna")
    protected List<RegistroRespuestaConsultaVentaBienesConsignaType> registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna;

    /**
     * Gets the value of the registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRegistroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RegistroRespuestaConsultaVentaBienesConsignaType }
     * </p>
     * 
     * 
     * @return
     *     The value of the registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna property.
     */
    public List<RegistroRespuestaConsultaVentaBienesConsignaType> getRegistroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna() {
        if (registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna == null) {
            registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna = new ArrayList<>();
        }
        return this.registroRespuestaConsultaLRDetOperacionIntracomunitariaVentasEnConsigna;
    }

}
