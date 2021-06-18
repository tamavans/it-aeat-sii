package es.gossan.it.aeat.sii;

import es.gossan.it.aeat.sii.v1_1.BajaLRFacturasEmitidas;
import es.gossan.it.aeat.sii.v1_1.RespuestaLRBajaFEmitidasType;
import es.gossan.it.aeat.sii.v1_1.RespuestaLRFEmitidasType;
import es.gossan.it.aeat.sii.v1_1.SuministroLRFacturasEmitidas;

public interface AEATService {

    RespuestaLRFEmitidasType send(SuministroLRFacturasEmitidas invoices) throws DataException;

    RespuestaLRBajaFEmitidasType remove(BajaLRFacturasEmitidas invoices) throws DataException;
}
