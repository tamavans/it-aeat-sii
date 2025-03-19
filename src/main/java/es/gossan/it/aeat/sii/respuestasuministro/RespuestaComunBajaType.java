
package es.gossan.it.aeat.sii.respuestasuministro;

import es.gossan.it.aeat.sii.suministroinformacion.CabeceraSiiBaja;
import es.gossan.it.aeat.sii.suministroinformacion.DatosPresentacionType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlSeeAlso;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Respuesta a un envío Sii de baja
 * 
 * <p>Clase Java para RespuestaComunBajaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RespuestaComunBajaType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CSV" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DatosPresentacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}DatosPresentacionType" minOccurs="0"/>
 *         <element name="Cabecera" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroInformacion.xsd}CabeceraSiiBaja"/>
 *         <element name="EstadoEnvio" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaSuministro.xsd}EstadoEnvioType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespuestaComunBajaType", propOrder = {
    "csv",
    "datosPresentacion",
    "cabecera",
    "estadoEnvio"
})
@XmlSeeAlso({
    RespuestaLRBajaFEmitidasType.class,
    RespuestaLRBajaFRecibidasType.class,
    RespuestaLRBajaBienesInversionType.class,
    RespuestaLRBajaOComunitariasType.class,
    RespuestaLRBajaIMetalicoType.class,
    RespuestaLRBajaAgenciasViajesType.class,
    RespuestaLRBajaOperacionesSegurosType.class,
    RespuestaLRBajaVentaBienesConsignaType.class,
    RespuestaLRBajaFRecibidasPagosType.class
})
public class RespuestaComunBajaType {

    /**
     * CSV asociado al envío generado por AEAT. Solo se genera si no hay rechazo del envio
     * 
     */
    @XmlElement(name = "CSV")
    protected String csv;
    /**
     * Se devuelven datos de la presentacion realizada. Solo se genera si no hay rechazo del envio
     * 
     */
    @XmlElement(name = "DatosPresentacion")
    protected DatosPresentacionType datosPresentacion;
    /**
     * Se devuelve la cabecera que se incluó en el envío.
     * 
     */
    @XmlElement(name = "Cabecera", required = true)
    protected CabeceraSiiBaja cabecera;
    /**
     * Estado del envío en conjunto. 
     * 						Si los datos de cabecera y todos los registros son correctos,el estado es correcto. 
     * 						En caso de estructura y cabecera correctos donde todos los registros son incorrectos, el estado es incorrecto
     * 						En caso de estructura y cabecera correctos con al menos un registro incorrecto o aceptado con errores, el estado global es parcialmente correcto.
     * 
     */
    @XmlElement(name = "EstadoEnvio", required = true)
    @XmlSchemaType(name = "string")
    protected EstadoEnvioType estadoEnvio;

    /**
     * CSV asociado al envío generado por AEAT. Solo se genera si no hay rechazo del envio
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCSV() {
        return csv;
    }

    /**
     * Define el valor de la propiedad csv.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getCSV()
     */
    public void setCSV(String value) {
        this.csv = value;
    }

    /**
     * Se devuelven datos de la presentacion realizada. Solo se genera si no hay rechazo del envio
     * 
     * @return
     *     possible object is
     *     {@link DatosPresentacionType }
     *     
     */
    public DatosPresentacionType getDatosPresentacion() {
        return datosPresentacion;
    }

    /**
     * Define el valor de la propiedad datosPresentacion.
     * 
     * @param value
     *     allowed object is
     *     {@link DatosPresentacionType }
     *     
     * @see #getDatosPresentacion()
     */
    public void setDatosPresentacion(DatosPresentacionType value) {
        this.datosPresentacion = value;
    }

    /**
     * Se devuelve la cabecera que se incluó en el envío.
     * 
     * @return
     *     possible object is
     *     {@link CabeceraSiiBaja }
     *     
     */
    public CabeceraSiiBaja getCabecera() {
        return cabecera;
    }

    /**
     * Define el valor de la propiedad cabecera.
     * 
     * @param value
     *     allowed object is
     *     {@link CabeceraSiiBaja }
     *     
     * @see #getCabecera()
     */
    public void setCabecera(CabeceraSiiBaja value) {
        this.cabecera = value;
    }

    /**
     * Estado del envío en conjunto. 
     * 						Si los datos de cabecera y todos los registros son correctos,el estado es correcto. 
     * 						En caso de estructura y cabecera correctos donde todos los registros son incorrectos, el estado es incorrecto
     * 						En caso de estructura y cabecera correctos con al menos un registro incorrecto o aceptado con errores, el estado global es parcialmente correcto.
     * 
     * @return
     *     possible object is
     *     {@link EstadoEnvioType }
     *     
     */
    public EstadoEnvioType getEstadoEnvio() {
        return estadoEnvio;
    }

    /**
     * Define el valor de la propiedad estadoEnvio.
     * 
     * @param value
     *     allowed object is
     *     {@link EstadoEnvioType }
     *     
     * @see #getEstadoEnvio()
     */
    public void setEstadoEnvio(EstadoEnvioType value) {
        this.estadoEnvio = value;
    }

}
