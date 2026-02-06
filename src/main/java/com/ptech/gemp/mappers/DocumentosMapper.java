package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain.Documentos;
import com.ptech.gemp.domain.Pagination;

@Mapper
public interface DocumentosMapper {
   List<Documentos> retornaDocumentosPorDocReferenciaTipoOperacion(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorEstado(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorEstadoPorIdCliente(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorEstadoPorIdClienteRetencion(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorEstadoPorIdClientePercepcion(@Param("documentos") Documentos var1);

   Documentos retornaDocumentosPorTipoVentaCompra(@Param("documentos") Documentos var1);

   Documentos retornaCodigoMaxPorTipoDocVentaCompra(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosVentasPorEstado(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosCobranzaPorEstado(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroCobrosVentas(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPagosCompras(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosFiltroPagosCompras(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroComprasReporte(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroVentasReporte(@Param("documentos") Documentos var1);

   Pagination retornaCantidadDocumentosComprasPorEstado(@Param("documentos") Documentos var1);

   Pagination retornaCantidadDocumentosVentasPorEstado(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosComprasPorEstado(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosComprasTotales(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosComprasPorDocumentoProveedorGuias(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosVentasTotales(@Param("documentos") Documentos var1);

   Documentos retornaDocumentosComprasPorCodigoSeriearaGuias(@Param("documentos") Documentos var1);

   Documentos retornaDocumentosVentasPorCodigoSeriearaGuias(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroCompras(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroVentasParaCobranza(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroVentas(@Param("documentos") Documentos var1);

   List<Documentos> retornaDocumentosPorFiltroCobranzaVentas(@Param("documentos") Documentos var1);

   List<Documentos> retornaLibroVentasIngresos(@Param("documentos") Documentos var1);

   List<Documentos> retornaLibroCompras(@Param("documentos") Documentos var1);

   Documentos retornaObjDocumentosPorCodigoSerieCliente(@Param("documentos") Documentos var1);

   Documentos retornaObjDocumentosPorCodigoSerie(@Param("documentos") Documentos var1);

   @Select({" select codigo,serie from  documentos where codigo=#{codigo} and serie=#{serie} and idsutipocomprovantepagodocumento=#{idsutipocomprovantepagodocumento} and idcliente=#{idcliente} and idperiodo=#{idperiodo}; "})
   Documentos retornaObjDocumentosRepetidos(Documentos var1);

   @Select({" select * from  documentos where  iddocumentos=#{iddocumentos} and idempresa=#{idempresa} and idperiodo=#{idperiodo}; "})
   Documentos retornaDocuemntoCabeceraPorId(Documentos var1);

   List<Documentos> retornaObjDocumentosPorSerie(@Param("documentos") Documentos var1);

   Documentos retornaObjDocumentosPorCodigoSerieVentas(@Param("documentos") Documentos var1);

   Documentos retornaObjDocumentosPorCodigoSerieCompras(@Param("documentos") Documentos var1);

   Documentos retornaObjDocumentos(@Param("documentos") Documentos var1);

   @Update({"update documentos set idproyecto=#{idproyecto},estadosalida=#{estadosalida},estadotesoreria=#{estadotesoreria}, estado=#{estado}, estadodetraccion=#{estadodetraccion}, estadopercepcion=#{estadopercepcion}  where iddocumentos =#{iddocumentos};"})
   Integer anuladocumentosGeneral(Documentos var1);

   @Update({"update documentos set estadodetraccion=#{estadodetraccion} where iddocumentos =#{iddocumentos};"})
   Integer updateEstadoDetraccion(Documentos var1);

   @Update({"update documentos set estadopercepcion=#{estadopercepcion} where iddocumentos =#{iddocumentos};"})
   Integer updateEstadoPercepcion(Documentos var1);

   @Update({"update documentos set estadoretencion=#{estadoretencion} where iddocumentos =#{iddocumentos};"})
   Integer updateEstadoRetencion(Documentos var1);

   @Update({"update documentos set subtotal=#{subtotal},impuesto=#{impuesto},total=#{total} where iddocumentos =#{iddocumentos};"})
   Integer updateDocumentoImportes(Documentos var1);

   @Update({"update documentos set estadoretencion=#{estadoretencion},estadopercepcion=#{estadopercepcion}, estadodetraccion=#{estadodetraccion}, estadosalida=#{estadosalida},impuestocancelado=#{impuestocancelado},subtotalcancelado=#{subtotalcancelado},porcentajeanticipo= #{porcentajeanticipo},montocancelado=#{montocancelado},idtipomoneda=#{idtipomoneda}, idcondicionespago=#{idcondicionespago}, idcliente=#{idcliente}, subtotal=#{subtotal}, impuesto=#{impuesto}, descuento=#{descuento}, total=#{total}, comentario=#{comentario}, estado=#{estado}, fecharegistro=now(), codigo=#{codigo} where iddocumentos =#{iddocumentos};"})
   Integer updateDocumentos(Documentos var1);

   @Update({"update documentos set   notadebitocredito=#{documentos.notadebitocredito} where iddocumentos =#{documentos.documentoreferencia};"})
   Integer updateDocumentosCantidadNotadebitoCredito(@Param("documentos") Documentos var1);

   @Update({"update documentos set  montocancelado=#{documentos.montocancelado},estadotesoreria=#{documentos.estadotesoreria},fechapagoultima=now() where iddocumentos =#{documentos.iddocumentos};"})
   Integer updateDocumentosEstadoPAgo(@Param("documentos") Documentos var1);

   @Update({"update documentos set  estadosalida=#{documentos.estadosalida} where iddocumentos =#{documentos.iddocumentos};"})
   Integer updateDocumentosEstadoGuiado(@Param("documentos") Documentos var1);

   @Insert({" insert into documentos(idseriedocumentos,idproyecto,idtipoconcepto,tipodecambio,tipooperacion,idsutipooperacion,idperiodo,estadosalida,impuestocancelado,subtotalcancelado,porcentajeanticipo,montocancelado,estadotesoreria,serie,idempresa,tipodocasociado,documentoreferencia,idsutipocomprovantepagodocumento,idtipomoneda,idcondicionespago,idcliente,subtotal,impuesto,descuento,total,comentario,estado,codigo,fechapago,diaspago,idcreditoclientes,entregadias,fechaentrega)values(#{idseriedocumentos},#{idproyecto},#{idtipoconcepto},#{tipodecambio},#{tipooperacion},#{idsutipooperacion},#{idperiodo},#{estadosalida},#{impuestocancelado},#{subtotalcancelado},#{porcentajeanticipo},#{montocancelado},#{estadotesoreria},#{serie},#{idempresa},#{tipodocasociado},#{documentoreferencia},#{idsutipocomprovantepagodocumento},#{idtipomoneda},#{idcondicionespago},#{idcliente},#{subtotal},#{impuesto},#{descuento},#{total},#{comentario},#{estado},#{codigo},#{fechapago},#{diaspago},#{idcreditoclientes},#{entregadias},#{fechaentrega});"})
   @SelectKey(
      statement = {"select currval('sec_documentos') as iddocumentos"},
      keyProperty = "iddocumentos",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "iddocumentos",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaDocumentos(Documentos var1);

   @Update({" update  documentos set estado=0 where iddocumentos=#{iddocumentos}; "})
   Integer eliminaDocumentos(Documentos var1);

   @Select({" select * from  documentos where iddocumentos=#{iddocumentos}; "})
   Documentos retornaDocumentosPorId(Documentos var1);
}
