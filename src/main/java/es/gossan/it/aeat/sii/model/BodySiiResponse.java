package es.gossan.it.aeat.sii.model;

import es.gossan.it.aeat.sii.respuestasuministro.RespuestaLRFEmitidasType;
import jakarta.xml.bind.annotation.XmlElement;

public class BodySiiResponse {
    private RespuestaLRFEmitidasType respuestaLRFEmitidasType;

    @XmlElement(name = "RespuestaLRFacturasEmitidas", namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/RespuestaSuministro.xsd")
    public RespuestaLRFEmitidasType getRespuestaLRFEmitidasType() {
        return respuestaLRFEmitidasType;
    }

    public void setRespuestaLRFEmitidasType(RespuestaLRFEmitidasType respuestaLRFEmitidasType) {
        this.respuestaLRFEmitidasType = respuestaLRFEmitidasType;
    }

}
