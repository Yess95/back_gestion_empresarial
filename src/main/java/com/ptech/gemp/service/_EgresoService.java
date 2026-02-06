package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._TipoOperacionEgreso;

public interface _EgresoService {
   Integer insertarEgreso(_Egreso var1);

   Integer eliminarEgreso(_Egreso var1);

   List<_Egreso> listarEgreso(_Egreso var1);

   _Egreso selecEgresoxId(_Egreso var1);

   Integer actualizarEgreso(_Egreso var1);

   List<_TipoOperacionEgreso> retornaTipoOpeEgreso(_TipoOperacionEgreso var1);

   List<_Egreso> listarEgresosPorPagar(_Egreso var1);

   Integer actualizarEstadoEgreso(_Egreso var1);

   Integer retornaTotalRegistrosEgreso(_Egreso var1);
}
