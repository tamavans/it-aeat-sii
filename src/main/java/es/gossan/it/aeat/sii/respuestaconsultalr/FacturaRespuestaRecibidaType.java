
package es.gossan.it.aeat.sii.respuestaconsultalr;

import es.gossan.it.aeat.sii.suministroinformacion.DeducirEnPeriodoPosteriorType;
import es.gossan.it.aeat.sii.suministroinformacion.DesgloseFacturaRecibidasType;
import es.gossan.it.aeat.sii.suministroinformacion.PersonaFisicaJuridicaType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Apunte correspondiente al libro de facturas recibidas.
 * 
 * <p>Clase Java para FacturaRespuestaRecibidaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="FacturaRespuestaRecibidaType">
 *   <complexContent>
 *     <extension base="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}FacturaRespuestaType">
 *       <sequence>
 *         <element name="DesgloseFactura" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}DesgloseFacturaRecibidasType"/>
 *         <element name="Contraparte" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}PersonaFisicaJuridicaType"/>
 *         <element name="FechaRegContable" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}fecha"/>
 *         <element name="CuotaDeducible" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}ImporteSgn12.2Type"/>
 *         <element name="Pagos" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaConsultaLR.xsd}FacturaARType"/>
 *         <element name="ADeducirEnPeriodoPosterior" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}DeducirEnPeriodoPosteriorType" minOccurs="0"/>
 *         <element name="EjercicioDeduccion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}YearType" minOccurs="0"/>
 *         <element name="PeriodoDeduccion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}TipoPeriodoType" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FacturaRespuestaRecibidaType", propOrder = {
    "desgloseFactura",
    "contraparte",
    "fechaRegContable",
    "cuotaDeducible",
    "pagos",
    "aDeducirEnPeriodoPosterior",
    "ejercicioDeduccion",
    "periodoDeduccion"
})
public class FacturaRespuestaRecibidaType
    extends FacturaRespuestaType
{

    @XmlElement(name = "DesgloseFactura", required = true)
    protected DesgloseFacturaRecibidasType desgloseFactura;
    /**
     * Contraparte de la operación. Proveedor (Obligatorio) en facturas recibidas.
     * 
     */
    @XmlElement(name = "Contraparte", required = true)
    protected PersonaFisicaJuridicaType contraparte;
    @XmlElement(name = "FechaRegContable", required = true)
    protected String fechaRegContable;
    @XmlElement(name = "CuotaDeducible", required = true)
    protected String cuotaDeducible;
    @XmlElement(name = "Pagos", required = true)
    @XmlSchemaType(name = "string")
    protected FacturaARType pagos;
    @XmlElement(name = "ADeducirEnPeriodoPosterior")
    @XmlSchemaType(name = "string")
    protected DeducirEnPeriodoPosteriorType aDeducirEnPeriodoPosterior;
    @XmlElement(name = "EjercicioDeduccion")
    protected String ejercicioDeduccion;
    @XmlElement(name = "PeriodoDeduccion")
    protected String periodoDeduccion;

    /**
     * Obtiene el valor de la propiedad desgloseFactura.
     * 
     * @return
     *     possible object is
     *     {@link DesgloseFacturaRecibidasType }
     *     
     */
    public DesgloseFacturaRecibidasType getDesgloseFactura() {
        return desgloseFactura;
    }

    /**
     * Define el valor de la propiedad desgloseFactura.
     * 
     * @param value
     *     allowed object is
     *     {@link DesgloseFacturaRecibidasType }
     *     
     */
    public void setDesgloseFactura(DesgloseFacturaRecibidasType value) {
        this.desgloseFactura = value;
    }

    /**
     * Contraparte de la operación. Proveedor (Obligatorio) en facturas recibidas.
     * 
     * @return
     *     possible object is
     *     {@link PersonaFisicaJuridicaType }
     *     
     */
    public PersonaFisicaJuridicaType getContraparte() {
        return contraparte;
    }

    /**
     * Define el valor de la propiedad contraparte.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonaFisicaJuridicaType }
     *     
     * @see #getContraparte()
     */
    public void setContraparte(PersonaFisicaJuridicaType value) {
        this.contraparte = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaRegContable.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaRegContable() {
        return fechaRegContable;
    }

    /**
     * Define el valor de la propiedad fechaRegContable.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaRegContable(String value) {
        this.fechaRegContable = value;
    }

    /**
     * Obtiene el valor de la propiedad cuotaDeducible.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCuotaDeducible() {
        return cuotaDeducible;
    }

    /**
     * Define el valor de la propiedad cuotaDeducible.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCuotaDeducible(String value) {
        this.cuotaDeducible = value;
    }

    /**
     * Obtiene el valor de la propiedad pagos.
     * 
     * @return
     *     possible object is
     *     {@link FacturaARType }
     *     
     */
    public FacturaARType getPagos() {
        return pagos;
    }

    /**
     * Define el valor de la propiedad pagos.
     * 
     * @param value
     *     allowed object is
     *     {@link FacturaARType }
     *     
     */
    public void setPagos(FacturaARType value) {
        this.pagos = value;
    }

    /**
     * Obtiene el valor de la propiedad aDeducirEnPeriodoPosterior.
     * 
     * @return
     *     possible object is
     *     {@link DeducirEnPeriodoPosteriorType }
     *     
     */
    public DeducirEnPeriodoPosteriorType getADeducirEnPeriodoPosterior() {
        return aDeducirEnPeriodoPosterior;
    }

    /**
     * Define el valor de la propiedad aDeducirEnPeriodoPosterior.
     * 
     * @param value
     *     allowed object is
     *     {@link DeducirEnPeriodoPosteriorType }
     *     
     */
    public void setADeducirEnPeriodoPosterior(DeducirEnPeriodoPosteriorType value) {
        this.aDeducirEnPeriodoPosterior = value;
    }

    /**
     * Obtiene el valor de la propiedad ejercicioDeduccion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEjercicioDeduccion() {
        return ejercicioDeduccion;
    }

    /**
     * Define el valor de la propiedad ejercicioDeduccion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEjercicioDeduccion(String value) {
        this.ejercicioDeduccion = value;
    }

    /**
     * Obtiene el valor de la propiedad periodoDeduccion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPeriodoDeduccion() {
        return periodoDeduccion;
    }

    /**
     * Define el valor de la propiedad periodoDeduccion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPeriodoDeduccion(String value) {
        this.periodoDeduccion = value;
    }

}
