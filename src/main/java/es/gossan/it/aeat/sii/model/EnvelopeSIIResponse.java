package es.gossan.it.aeat.sii.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Envelope", namespace = "http://schemas.xmlsoap.org/soap/envelope/")
public class EnvelopeSIIResponse {

    private BodySiiResponse body;

    public EnvelopeSIIResponse() {
    }

    @XmlElement(name = "Body", namespace = "http://schemas.xmlsoap.org/soap/envelope/", required = true)
    public BodySiiResponse getBody() {
        return body;
    }

    public void setBody(BodySiiResponse body) {
        this.body = body;
    }

}
