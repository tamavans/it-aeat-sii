
package es.gossan.it.aeat.sii.respuestasuministro;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Respuesta a un envío Sii
 * 
 * <p>Clase Java para RespuestaLRCobrosEmitidasType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaLRCobrosEmitidasType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaSuministro.xsd}RespuestaCobrosPagosType">
 *       <sequence>
 *         <element name="RespuestaLinea" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaSuministro.xsd}RespuestaExpedidaCobroType" maxOccurs="10000" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaLRCobrosEmitidasType", propOrder = {
    "respuestaLinea"
})
public class RespuestaLRCobrosEmitidasType
    extends RespuestaCobrosPagosType
{

    /**
     * Estado detallado de cada línea del suministro.
     * 
     */
    @XmlElement(name = "RespuestaLinea")
    protected List<RespuestaExpedidaCobroType> respuestaLinea;

    /**
     * Estado detallado de cada línea del suministro.
     * 
     * Gets the value of the respuestaLinea property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the respuestaLinea property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getRespuestaLinea().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RespuestaExpedidaCobroType }
     * </p>
     * 
     * 
     * @return
     *     The value of the respuestaLinea property.
     */
    public List<RespuestaExpedidaCobroType> getRespuestaLinea() {
        if (respuestaLinea == null) {
            respuestaLinea = new ArrayList<>();
        }
        return this.respuestaLinea;
    }

}
