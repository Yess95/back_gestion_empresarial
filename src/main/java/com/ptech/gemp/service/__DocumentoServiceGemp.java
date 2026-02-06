package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Periodo;
import com.ptech.gemp.domain.__DocumentoGemp;

public interface __DocumentoServiceGemp {
   List<__DocumentoGemp> listarDocumentoPorIdCliente(__DocumentoGemp var1);

   Integer insertarDocumento(__DocumentoGemp var1);

   Integer actualizarDocumento(__DocumentoGemp var1);

   Integer eliminarDocumento(__DocumentoGemp var1);

   __DocumentoGemp retornaDocumentoId(__DocumentoGemp var1);

   Double[] retornaDocumentoPorIdCentroCostoIngreso(__DocumentoGemp var1);

   Double[] retornaDocumentoPorIdCentroCostoEgreso(__DocumentoGemp var1);

   Double[] retornaDocumentoFlujoInversionIngresos(__DocumentoGemp var1);

   Double[] retornaDocumentoFlujoInversionEgresos(__DocumentoGemp var1);

   Double[] retornaDocumentoFlujoFinancieroIngresos(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroIngresosSemanal(__DocumentoGemp var1);

   Double[] retornaDocumentoFlujoFinancieroEgreso(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroEgresoSemanal(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres2(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanal(__DocumentoGemp var1);

   List<__DocumentoGemp> listarCentroCostosFlujodeInversionEgresosxCuenta(__DocumentoGemp var1);

   List<__DocumentoGemp> listarCentroCostosFlujodeInversionIngresosxCuenta(__DocumentoGemp var1);

   Double[] retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(__DocumentoGemp var1);

   Double[] retornaDocumentoPorIdCentroCostoCostoVentasServicios(__DocumentoGemp var1);

   Double[] retornaDocumentoPorCuentaYCentroCostoEgreso(__DocumentoGemp var1);

   Double[] retornaDocumentoPorCuentaYCentroCostoIngreso(__DocumentoGemp var1);

   Double retornaTotalPagosDocumentoSemanal(List<__DocumentoGemp> var1, __DocumentoGemp var2, String var3);

   Double[] retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
      List<__DocumentoGemp> var1, List<String> var2, List<String> var3, Periodo var4, String var5
   ) throws Exception;

   Boolean evualarDocumentoCancelado(__DocumentoGemp var1);

   Double[] retornaDocumentoPorIdCentroCostoUtilidadBrutaVNPorcentaje(__DocumentoGemp var1);
}
