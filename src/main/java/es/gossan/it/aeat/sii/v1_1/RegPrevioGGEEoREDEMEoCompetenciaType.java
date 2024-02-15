
package es.gossan.it.aeat.sii.v1_1;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RegPrevioGGEEoREDEMEoCompetenciaType.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <p>
 * <pre>
 * &lt;simpleType name="RegPrevioGGEEoREDEMEoCompetenciaType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="S"/>
 *     &lt;enumeration value="N"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "RegPrevioGGEEoREDEMEoCompetenciaType")
@XmlEnum
public enum RegPrevioGGEEoREDEMEoCompetenciaType {

    S,
    N;

    public String value() {
        return name();
    }

    public static RegPrevioGGEEoREDEMEoCompetenciaType fromValue(String v) {
        return valueOf(v);
    }

}
