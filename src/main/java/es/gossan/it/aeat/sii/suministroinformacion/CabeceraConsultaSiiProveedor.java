
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Datos de contexto de un suministro sin especificar el tipo de comunicacion
 * 
 * <p>Clase Java para CabeceraConsultaSiiProveedor complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="CabeceraConsultaSiiProveedor">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="IDVersionSii" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}VersionSiiType"/>
 *         <element name="TitularLRFR" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}PersonaFisicaJuridicaUnicaESType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CabeceraConsultaSiiProveedor", propOrder = {
    "idVersionSii",
    "titularLRFR"
})
public class CabeceraConsultaSiiProveedor {

    @XmlElement(name = "IDVersionSii", required = true)
    protected String idVersionSii;
    /**
     * Titular del libro de registro de facturas recibidas
     * 
     */
    @XmlElement(name = "TitularLRFR", required = true)
    protected PersonaFisicaJuridicaUnicaESType titularLRFR;

    /**
     * Obtiene el valor de la propiedad idVersionSii.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIDVersionSii() {
        return idVersionSii;
    }

    /**
     * Define el valor de la propiedad idVersionSii.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIDVersionSii(String value) {
        this.idVersionSii = value;
    }

    /**
     * Titular del libro de registro de facturas recibidas
     * 
     * @return
     *     possible object is
     *     {@link PersonaFisicaJuridicaUnicaESType }
     *     
     */
    public PersonaFisicaJuridicaUnicaESType getTitularLRFR() {
        return titularLRFR;
    }

    /**
     * Define el valor de la propiedad titularLRFR.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonaFisicaJuridicaUnicaESType }
     *     
     * @see #getTitularLRFR()
     */
    public void setTitularLRFR(PersonaFisicaJuridicaUnicaESType value) {
        this.titularLRFR = value;
    }

}
