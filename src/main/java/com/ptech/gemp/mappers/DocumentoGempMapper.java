package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain.__DocumentoGemp;

@Mapper
public interface DocumentoGempMapper {
   List<__DocumentoGemp> listarCentroCostosFlujodeInversionIngresos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarCentroCostosFlujodeInversionEgresos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroIngresos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroIngresosSemanal(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroEgreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoFinancieroEgresoSemanal(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCostoIngreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto2Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto3Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto4Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCostoEgreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto2Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto3Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCosto4Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres2(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanal(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarCentroCostosFlujodeInversionEgresosxCuenta(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarCentroCostosFlujodeInversionIngresosxCuenta(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCentroCostoNivel1VN(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCentroCostoNivel2VN(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCentroCostoNivel3VN(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCentroCostoNivel4VN(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel1Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel2Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel3Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel4Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel1Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel2Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel3Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocPorCuentaYCentroCostoNivel4Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosIngreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos2Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos3Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos4Ingreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosEgreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos2Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos3Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos4Egreso(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosEgresoAnio(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos2EgresoAnio(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos3EgresoAnio(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostos4EgresoAnio(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosNIv1Gastos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosNIv2Gastos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosNIv3Gastos(@Param("documentoGemp") __DocumentoGemp var1);

   List<__DocumentoGemp> listarDocumentosporIdcentroCostosNIv4Gastos(@Param("documentoGemp") __DocumentoGemp var1);

   @Select({" select * from documento where id_cliente=#{id_cliente}; "})
   List<__DocumentoGemp> listarDocumentoPorIdCliente(__DocumentoGemp var1);
}
