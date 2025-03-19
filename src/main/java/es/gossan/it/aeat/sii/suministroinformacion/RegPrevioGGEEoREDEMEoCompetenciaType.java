
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para RegPrevioGGEEoREDEMEoCompetenciaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="RegPrevioGGEEoREDEMEoCompetenciaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *     <enumeration value="N"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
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
