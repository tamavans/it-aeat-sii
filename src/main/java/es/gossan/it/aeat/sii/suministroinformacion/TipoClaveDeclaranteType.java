
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para TipoClaveDeclaranteType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="TipoClaveDeclaranteType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="V"/>
 *     <enumeration value="A"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "TipoClaveDeclaranteType")
@XmlEnum
public enum TipoClaveDeclaranteType {

    V,
    A;

    public String value() {
        return name();
    }

    public static TipoClaveDeclaranteType fromValue(String v) {
        return valueOf(v);
    }

}
