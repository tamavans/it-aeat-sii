package es.gossan.it.aeat.sii;

import es.gossan.it.aeat.sii.v1_1.BajaLRFacturasEmitidas;
import es.gossan.it.aeat.sii.v1_1.RespuestaLRBajaFEmitidasType;
import es.gossan.it.aeat.sii.v1_1.RespuestaLRFEmitidasType;
import es.gossan.it.aeat.sii.v1_1.SiiSOAP;
import es.gossan.it.aeat.sii.v1_1.SuministroLRFacturasEmitidas;

public class AEATServiceImpl_11 implements AEATService {

    private SiiSOAP service = null;

    public AEATServiceImpl_11(SiiSOAP service) {
        this.service = service;
    }

    public RespuestaLRFEmitidasType send(SuministroLRFacturasEmitidas invoices) throws DataException {
        try {
            return service.suministroLRFacturasEmitidas(invoices);
        } catch (jakarta.xml.ws.soap.SOAPFaultException soapEx) {
            throw new DataException(soapEx.getFault().getFaultString(), soapEx);
        }
    }

    public RespuestaLRBajaFEmitidasType remove(BajaLRFacturasEmitidas invoices) throws DataException {
        try {
            return service.anulacionLRFacturasEmitidas(invoices);
        } catch (jakarta.xml.ws.soap.SOAPFaultException soapEx) {
            throw new DataException(soapEx.getFault().getFaultString(), soapEx);
        }
    }
}
