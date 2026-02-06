package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Datos_adicionales_Iniciales;

public interface _DatosAdicionalesService {
   List<_Datos_adicionales> listarDatosAdicionales(_Datos_adicionales var1);

   List<_Datos_adicionales> listarDatosAdicionalesxAñoyIdCuenta(_Datos_adicionales var1);

   Integer insertarDatosAdicionales(_Datos_adicionales var1);

   Integer actualizarDatosAdiconales(_Datos_adicionales var1);

   Integer actualizarDatosAdicionalesPorMesPorAno(_Datos_adicionales var1);

   Integer eliminarDatosAdiconales(_Datos_adicionales var1);

   _Datos_adicionales ltDatosAdicionales(_Datos_adicionales var1);

   _Datos_adicionales retornaDatoAdicional(_Datos_adicionales var1);

   Integer insertarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   Integer actualizarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   _Datos_adicionales_Iniciales listaDatosAdicionalesInicialesPorAño(_Datos_adicionales_Iniciales var1);

   _Datos_adicionales_Iniciales listaDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   _Datos_adicionales_Iniciales RetornarInventarioInicial(_Datos_adicionales_Iniciales var1);

   _Datos_adicionales RetornaDepreciacion(_Datos_adicionales var1);

   Double[] retornaDatosAdicionalesPorCuentaYCentroCosto(_Datos_adicionales var1);

   Double[] retornaDatosAdicionalesPorCuentaYCentroCostoPadre(_Datos_adicionales var1);

   _Datos_adicionales_Iniciales RetornarInventarioInicialxAnio(_Datos_adicionales_Iniciales var1);

   _Datos_adicionales retornaDatoAdicionalDepreciacion(_Datos_adicionales var1);

   Integer insertarDatosAdicionalesDepreciacion(_Datos_adicionales var1);

   Integer actualizarDatosAdicionalesDepreciacionPorMesPorAno(_Datos_adicionales var1);

   _Datos_adicionales RetornarDepreciacion(_Datos_adicionales var1);

   List<_Datos_adicionales> listarDepreciacionxAñoyIdCuenta(_Datos_adicionales var1);

   List<_Datos_adicionales> retornaDatosAdicionalesPorCuenta(_Datos_adicionales var1);

   _Datos_adicionales RetornarInventarioAdicional(_Datos_adicionales var1);
}
