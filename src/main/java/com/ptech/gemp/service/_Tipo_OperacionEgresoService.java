package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._TipoOperacionEgreso;

public interface _Tipo_OperacionEgresoService {
   List<_TipoOperacionEgreso> retornaTipoOperacionEgreso(_TipoOperacionEgreso var1);

   Integer insertaTipoOperacionEgreso(_TipoOperacionEgreso var1);

   Integer eliminarTipoOperacionEgreso(_TipoOperacionEgreso var1);

   Integer actualizarTipoOperacionEgreso(_TipoOperacionEgreso var1);
}
