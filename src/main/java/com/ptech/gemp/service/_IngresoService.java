package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._TipoOperacionIngreso;

public interface _IngresoService {
   Integer insertarIngreso(_Ingreso var1);

   Integer actualizarIngreso(_Ingreso var1);

   Integer eliminarIngreso(_Ingreso var1);

   List<_Ingreso> listarIngreso(_Ingreso var1);

   List<_TipoOperacionIngreso> retornaTipoOpeIngreso(_TipoOperacionIngreso var1);

   List<_Ingreso> listarIngresosPorCobrar(_Ingreso var1);

   Integer actualizarEstadoIngreso(_Ingreso var1);

   Integer retornaTotalRegistrosIngresos(_Ingreso var1);
}
