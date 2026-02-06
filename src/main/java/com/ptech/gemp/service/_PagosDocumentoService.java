package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.domain.__Pagos_documento;

public interface _PagosDocumentoService {
   Integer registrarPagoDocumento(__DocumentoGemp var1);

   List<Double[]> listarPagosPorDocumento_FM(List<__Pagos_documento> var1, String var2, Double var3);

   Double retornaTotalPagosSemanal(__Pagos_documento var1);
}
