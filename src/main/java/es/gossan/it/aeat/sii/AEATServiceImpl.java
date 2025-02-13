package es.gossan.it.aeat.sii;

import es.gossan.it.aeat.sii.respuestasuministro.RespuestaLRBajaFEmitidasType;
import es.gossan.it.aeat.sii.respuestasuministro.RespuestaLRFEmitidasType;
import es.gossan.it.aeat.sii.suministrofactEmitidas.SiiSOAP;
import es.gossan.it.aeat.sii.suministrolr.BajaLRFacturasEmitidas;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasEmitidas;
import jakarta.xml.ws.soap.SOAPFaultException;

public class AEATServiceImpl implements AEATService {

    private SiiSOAP service = null;

    public AEATServiceImpl(SiiSOAP service) {
        this.service = service;
    }

    public RespuestaLRFEmitidasType send(SuministroLRFacturasEmitidas invoices) throws DataException {
        try {
            return service.suministroLRFacturasEmitidas(invoices);
        } catch (SOAPFaultException soapEx) {
            throw new DataException(soapEx.getFault().getFaultString(), soapEx);
        }
    }

    public RespuestaLRBajaFEmitidasType remove(BajaLRFacturasEmitidas invoices) throws DataException {
        try {
            return service.anulacionLRFacturasEmitidas(invoices);
        } catch (SOAPFaultException soapEx) {
            throw new DataException(soapEx.getFault().getFaultString(), soapEx);
        }
    }
}
