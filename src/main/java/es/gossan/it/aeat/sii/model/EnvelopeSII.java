package es.gossan.it.aeat.sii.model;

import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasEmitidas;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Envelope", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
public class EnvelopeSII {

    private BodySii body;

    public EnvelopeSII() {
    }

    public EnvelopeSII(SuministroLRFacturasEmitidas suministro) {
        body = new BodySii();
        body.setSuministroLRFacturasEmitidas(suministro);
    }

    @XmlElement(name = "Body", namespace = "http://schemas.xmlsoap.org/soap/envelope/", required = true)
    public BodySii getBody() {
        return body;
    }

    public void setBody(BodySii body) {
        this.body = body;
    }

}
