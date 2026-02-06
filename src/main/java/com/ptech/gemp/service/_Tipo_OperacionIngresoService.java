package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._TipoOperacionIngreso;

public interface _Tipo_OperacionIngresoService {
   List<_TipoOperacionIngreso> retornaTipoOperacionIngreso(_TipoOperacionIngreso var1);

   Integer insertaTipoOperacionIngreso(_TipoOperacionIngreso var1);

   Integer eliminarTipoOperacionIngreso(_TipoOperacionIngreso var1);

   Integer actualizarTipoOperacionIngreso(_TipoOperacionIngreso var1);
}
