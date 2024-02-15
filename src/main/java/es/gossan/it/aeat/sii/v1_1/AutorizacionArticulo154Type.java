
package es.gossan.it.aeat.sii.v1_1;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para AutorizacionArticulo15.4Type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <p>
 * <pre>
 * &lt;simpleType name="AutorizacionArticulo15.4Type">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="S"/>
 *     &lt;enumeration value="N"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "AutorizacionArticulo15.4Type")
@XmlEnum
public enum AutorizacionArticulo154Type {

    S,
    N;

    public String value() {
        return name();
    }

    public static AutorizacionArticulo154Type fromValue(String v) {
        return valueOf(v);
    }

}
