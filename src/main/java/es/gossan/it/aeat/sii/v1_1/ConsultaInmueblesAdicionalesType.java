
package es.gossan.it.aeat.sii.v1_1;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ConsultaInmueblesAdicionalesType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ConsultaInmueblesAdicionalesType">
 *   &lt;complexContent>
 *     &lt;extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}ConsultaInformacion">
 *       &lt;sequence>
 *         &lt;element name="FiltroConsultaInmueblesAdicionales" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd}LRFiltroInmueblesAdicionalesType"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ConsultaInmueblesAdicionalesType", namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/ConsultaLR.xsd", propOrder = {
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
