
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para TipoOperacionSujetaNoExentaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="TipoOperacionSujetaNoExentaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S1"/>
 *     <enumeration value="S2"/>
 *     <enumeration value="S3"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "TipoOperacionSujetaNoExentaType")
@XmlEnum
public enum TipoOperacionSujetaNoExentaType {


    /**
     * No exenta- Sin inversion sujeto pasivo
     * 
     */
    @XmlEnumValue("S1")
    S_1("S1"),

    /**
     * No exenta - Con Inversion sujeto pasivo
     * 
     */
    @XmlEnumValue("S2")
    S_2("S2"),

    /**
     * No exenta - Sin inversion sujeto pasivo y con inversion sujeto Pasivo
     * 
     */
    @XmlEnumValue("S3")
    S_3("S3");
    private final String value;

    TipoOperacionSujetaNoExentaType(String v) {
        value = v;
    }

    /**
     * Gets the value associated to the enum constant.
     * 
     * @return
     *     The value linked to the enum.
     */
    public String value() {
        return value;
    }

    /**
     * Gets the enum associated to the value passed as parameter.
     * 
     * @param v
     *     The value to get the enum from.
     * @return
     *     The enum which corresponds to the value, if it exists.
     * @throws IllegalArgumentException
     *     If no value matches in the enum declaration.
     */
    public static TipoOperacionSujetaNoExentaType fromValue(String v) {
        for (TipoOperacionSujetaNoExentaType c: TipoOperacionSujetaNoExentaType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
