
package es.gossan.it.aeat.sii.consultalr;

import es.gossan.it.aeat.sii.suministroinformacion.ConsultaInformacion;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ConsultaInmueblesAdicionalesType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="ConsultaInmueblesAdicionalesType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}ConsultaInformacion">
 *       <sequence>
 *         <element name="FiltroConsultaInmueblesAdicionales" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd}LRFiltroInmueblesAdicionalesType"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaInmueblesAdicionalesType", propOrder = {
    "filtroConsultaInmueblesAdicionales"
})
public class ConsultaInmueblesAdicionalesType
    extends ConsultaInformacion
{

    @XmlElement(name = "FiltroConsultaInmueblesAdicionales", required = true)
    protected LRFiltroInmueblesAdicionalesType filtroConsultaInmueblesAdicionales;

    /**
     * Obtiene el valor de la propiedad filtroConsultaInmueblesAdicionales.
     * 
     * @return
     *     possible object is
     *     {@link LRFiltroInmueblesAdicionalesType }
     *     
     */
    public LRFiltroInmueblesAdicionalesType getFiltroConsultaInmueblesAdicionales() {
        return filtroConsultaInmueblesAdicionales;
    }

    /**
     * Define el valor de la propiedad filtroConsultaInmueblesAdicionales.
     * 
     * @param value
     *     allowed object is
     *     {@link LRFiltroInmueblesAdicionalesType }
     *     
     */
    public void setFiltroConsultaInmueblesAdicionales(LRFiltroInmueblesAdicionalesType value) {
        this.filtroConsultaInmueblesAdicionales = value;
    }

}
