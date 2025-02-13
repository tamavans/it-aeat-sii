package es.gossan.it.aeat.sii.model;

import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasEmitidas;
import jakarta.xml.bind.annotation.XmlElement;

public class BodySii {
    private SuministroLRFacturasEmitidas suministroLRFacturasEmitidas;

    @XmlElement(name = "SuministroLRFacturasEmitidas", namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/ssii/fact/ws/SuministroLR.xsd")
    public SuministroLRFacturasEmitidas getSuministroLRFacturasEmitidas() {
        return suministroLRFacturasEmitidas;
    }

    public void setSuministroLRFacturasEmitidas(SuministroLRFacturasEmitidas suministroLRFacturasEmitidas) {
        this.suministroLRFacturasEmitidas = suministroLRFacturasEmitidas;
    }

}
