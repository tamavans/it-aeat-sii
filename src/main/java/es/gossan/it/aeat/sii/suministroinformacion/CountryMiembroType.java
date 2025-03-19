
package es.gossan.it.aeat.sii.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para CountryMiembroType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="CountryMiembroType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="DE"/>
 *     <enumeration value="AT"/>
 *     <enumeration value="BE"/>
 *     <enumeration value="BG"/>
 *     <enumeration value="CZ"/>
 *     <enumeration value="CY"/>
 *     <enumeration value="HR"/>
 *     <enumeration value="DK"/>
 *     <enumeration value="SK"/>
 *     <enumeration value="SI"/>
 *     <enumeration value="ES"/>
 *     <enumeration value="EE"/>
 *     <enumeration value="FI"/>
 *     <enumeration value="FR"/>
 *     <enumeration value="GR"/>
 *     <enumeration value="HU"/>
 *     <enumeration value="IE"/>
 *     <enumeration value="IT"/>
 *     <enumeration value="LV"/>
 *     <enumeration value="LT"/>
 *     <enumeration value="LU"/>
 *     <enumeration value="MT"/>
 *     <enumeration value="NL"/>
 *     <enumeration value="PL"/>
 *     <enumeration value="PT"/>
 *     <enumeration value="GB"/>
 *     <enumeration value="RO"/>
 *     <enumeration value="SE"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "CountryMiembroType")
@XmlEnum
public enum CountryMiembroType {

    DE,
    AT,
    BE,
    BG,
    CZ,
    CY,
    HR,
    DK,
    SK,
    SI,
    ES,
    EE,
    FI,
    FR,
    GR,
    HU,
    IE,
    IT,
    LV,
    LT,
    LU,
    MT,
    NL,
    PL,
    PT,
    GB,
    RO,
    SE;

    public String value() {
        return name();
    }

    public static CountryMiembroType fromValue(String v) {
        return valueOf(v);
    }

}
