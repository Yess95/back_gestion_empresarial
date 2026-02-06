package com.ptech.gemp.service;

import java.util.List;
import java.util.Map;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Cuenta;

public interface _Centro_CostoService {
   Integer insertarCentro_Costo(_Centro_Costo var1);

   Integer actualizarCentro_Costo(_Centro_Costo var1);

   Integer insertarCentro_Costo2(_Centro_Costo var1);

   Integer actualizarCentro_Costo2(_Centro_Costo var1);

   Integer insertarCentro_Costo3(_Centro_Costo var1);

   Integer actualizarCentro_Costo3(_Centro_Costo var1);

   Integer insertarCentro_Costo4(_Centro_Costo var1);

   Integer actualizarCentro_Costo4(_Centro_Costo var1);

   List<_Centro_Costo> listarCentro_Costo2();

   List<_Centro_Costo> listarCentro_Costo3();

   List<_Centro_Costo> lsCentroCostoxIdEmpres(_Centro_Costo var1);

   Integer elminarCeCostoxIdCeCostoNivel(_Centro_Costo var1);

   List<_Centro_Costo> listCCporEmpresa(_Centro_Costo var1);

   List<_Centro_Costo> listaCentroCostoxIdEmpresDA(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos(_Centro_Costo var1);

   List<_Centro_Costo> retornaListaCosto(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosIngresosOperativos(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresosOperativos(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresosOperativosServicios(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosNivel2(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosNivel4(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos1(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos2(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos3(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos4(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosNivel3(_Centro_Costo var1);

   Integer eliminarCentroCosto(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosTipoVentaNivel1(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosTipoVentaNivel2(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosTipoVentaNivel3(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosTipoVentaNivel4(_Centro_Costo var1);

   List<_Centro_Costo> listaCentroCostoxTipo(_Centro_Costo var1);

   List<_Centro_Costo> listarCuentasFlujodeInversion(_Cuenta var1) throws Exception;

   List<_Centro_Costo> retornaListaCentroCostoRepFlujoSemIngresosOper(_Centro_Costo var1) throws Exception;

   List<_Centro_Costo> retornaListaCentroCostoEgrTipo3(_Centro_Costo var1) throws Exception;

   List<_Centro_Costo> listarCuentasFlujoIngresosFinancierosSemanal(_Cuenta var1) throws Exception;

   List<_Centro_Costo> listarCuentasFlujoEgresosFinancierosSemanal(_Cuenta var1) throws Exception;

   List<_Centro_Costo> listarCuentasCentroCostoYCuentas(_Cuenta var1);

   List<_Centro_Costo> listarCuentasCentroCostoYCuentasFlujoFinan(_Cuenta var1);

   List<_Centro_Costo> listarCentroCostospoNivel(_Centro_Costo var1);

   List<_Centro_Costo> listarCuentasCentroCostoYCuentasFlujoOperativoEgresosServicios(_Cuenta var1);

   List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetasPorcentaje(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetas(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostoUtilidadBrutaCostoVentasServicios(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentas(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadOperativa(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadNetaIgv(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostoUtilidadNeta(_Centro_Costo var1);

   List<_Centro_Costo> retornaListaFlujoOperativoSemanalEgresos(_Centro_Costo var1) throws Exception;

   List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetasResumen(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentasResumen(_Centro_Costo var1, List<Double[]> var2);

   List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentasResumenEServicios(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadOperativaResumen(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosUtilidadNetaIgvResumen(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostoUtilidadNetaResumen(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosIngreso(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresoProductora(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresoServicios(_Centro_Costo var1);

   List<_Centro_Costo> retornaListaFlujoOperativoSemanalEgresosServicios(_Centro_Costo var1) throws Exception;

   Double[] listarCentroCostoUtilidadBrutaVentasNetasPorcentajeUtilidades(_Centro_Costo var1);

   Double[] listarCentroCostosUtilidadBrutaCostosVentasPorcentajeUtilidades(_Centro_Costo var1);

   Double[] listarCentroCostosUtilidadOperativaPorcentajeUtilidades(_Centro_Costo var1);

   Map<String, Double[]> listarCentroCostosUtilidadNetaIgvPorcentajeUtilidades(_Centro_Costo var1);

   Double[] listarCentroCostoUtilidadNetaPorcentajeUtilidades(_Centro_Costo var1);

   Double[] retornaTotalIngresosOperativosFlujoCaja(_Centro_Costo var1);

   Double[] retornaTotalEgresosOperativosFlujoCaja(_Centro_Costo var1);

   _Centro_Costo listarCentroCostoPorTipoDesc(_Centro_Costo var1);
}
