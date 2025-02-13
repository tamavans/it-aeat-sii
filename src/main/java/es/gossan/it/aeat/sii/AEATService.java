package es.gossan.it.aeat.sii;

import es.gossan.it.aeat.sii.respuestasuministro.RespuestaLRBajaFEmitidasType;
import es.gossan.it.aeat.sii.respuestasuministro.RespuestaLRFEmitidasType;
import es.gossan.it.aeat.sii.suministrolr.BajaLRFacturasEmitidas;
import es.gossan.it.aeat.sii.suministrolr.SuministroLRFacturasEmitidas;

public interface AEATService {

    RespuestaLRFEmitidasType send(SuministroLRFacturasEmitidas invoices) throws DataException;

    RespuestaLRBajaFEmitidasType remove(BajaLRFacturasEmitidas invoices) throws DataException;
}
