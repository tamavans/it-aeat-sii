
package es.gossan.it.aeat.sii.suministrolr;

import es.gossan.it.aeat.sii.suministroinformacion.FacturaExpedidaType;
import es.gossan.it.aeat.sii.suministroinformacion.IDFacturaExpedidaType;
import es.gossan.it.aeat.sii.suministroinformacion.RegistroSii;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Datos correspondientes al libro de Facturas emitidas
 * 
 * <p>Clase Java para LRfacturasEmitidasType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="LRfacturasEmitidasType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}RegistroSii">
 *       <sequence>
 *         <element name="IDFactura" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}IDFacturaExpedidaType"/>
 *         <element name="FacturaExpedida" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}FacturaExpedidaType"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LRfacturasEmitidasType", propOrder = {
    "idFactura",
    "facturaExpedida"
})
public class LRfacturasEmitidasType
    extends RegistroSii
{

    @XmlElement(name = "IDFactura", required = true)
    protected IDFacturaExpedidaType idFactura;
    /**
     * Factura correspondiente al libro de facturas expedidas.
     * 
     */
    @XmlElement(name = "FacturaExpedida", required = true)
    protected FacturaExpedidaType facturaExpedida;

    /**
     * Obtiene el valor de la propiedad idFactura.
     * 
     * @return
     *     possible object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public IDFacturaExpedidaType getIDFactura() {
        return idFactura;
    }

    /**
     * Define el valor de la propiedad idFactura.
     * 
     * @param value
     *     allowed object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public void setIDFactura(IDFacturaExpedidaType value) {
        this.idFactura = value;
    }

    /**
     * Factura correspondiente al libro de facturas expedidas.
     * 
     * @return
     *     possible object is
     *     {@link FacturaExpedidaType }
     *     
     */
    public FacturaExpedidaType getFacturaExpedida() {
        return facturaExpedida;
    }

    /**
     * Define el valor de la propiedad facturaExpedida.
     * 
     * @param value
     *     allowed object is
     *     {@link FacturaExpedidaType }
     *     
     * @see #getFacturaExpedida()
     */
    public void setFacturaExpedida(FacturaExpedidaType value) {
        this.facturaExpedida = value;
    }

}
