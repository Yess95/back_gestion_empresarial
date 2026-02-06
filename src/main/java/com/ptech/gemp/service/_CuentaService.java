package com.ptech.gemp.service;

import java.util.List;
import java.util.Map;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;

public interface _CuentaService {
   Integer insertarCuenta(_Cuenta var1);

   List<_Cuenta> listarCuenta(_Cuenta var1);

   List<_Cuenta> listarCuentaPorEmpresa(_Cuenta var1);

   Integer actualizarCuenta(_Cuenta var1);

   Integer eliminarCuenta(_Cuenta var1);

   List<_Cuenta> listarCuentaxIngreso(_Cuenta var1);

   List<_Cuenta> listarCuentaxEgreso(_Cuenta var1);

   List<_Cuenta> listarCuentaxConsumo(_Cuenta var1);

   _Cuenta listaCuenta(_Datos_adicionales var1);

   List<_Cuenta> listarCuentasFlujodeInversion(_Cuenta var1);

   List<_Cuenta> listarCuentasCentroCostoCuenta(_Cuenta var1);

   List<_Cuenta> listarCuentasIngresosFinancieros(_Cuenta var1);

   List<_Cuenta> listarCuentaEgresosFinancieros(_Cuenta var1);

   List<_Cuenta> listarCuentaPorEmpresaTipoCuenta(_Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuenta(_Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(_Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoCostoVenta(_Cuenta var1);

   List<_Cuenta> listarCuentaDepreciacion(_Cuenta var1);

   _Cuenta retornaCuentaDAODAA(_Cuenta var1);

   Map<String, Double[]> retornaTotalFlujodeInversionFlujoCaja(_Cuenta var1);

   Double[] retornaTotalIngresosFinancierosFlujoCaja(_Cuenta var1);

   Double[] retornaTotalEgresosFinancierosFlujoCaja(_Cuenta var1);
}
