package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain._DocumentoCpe;
import com.ptech.gemp.domain.__DocumentoGemp;

@Mapper
public interface DocumentoMapper {
   @Insert({" insert into documento(id_empresa,id_centro_costo,id_cuenta,total_percepciones,total_detracciones,id_ingreso,subtotal_soles, total_soles,subtotal_dolares,total_dolares,id_cliente,serie_comprobante,nro_comprobante,fecha_documento,cod_moneda,descripcion,cod_tipo_documento,tipo_operacion ,total_igv, estado_pagado,tipo_cambio,id_egreso,monto_detraccion,monto_percepcion,fecha_pago_detraccion,monto_igv,total_pagado) values(#{id_empresa},#{id_centro_costo},#{id_cuenta},#{total_percepciones},#{total_detracciones},#{id_ingreso},#{subtotal_soles},#{total_soles},#{subtotal_dolares},#{total_dolares},#{id_cliente},#{serie_comprobante},#{nro_comprobante},#{fecha_documento},#{cod_moneda},#{descripcion},#{cod_tipo_documento},#{tipo_operacion},#{total_igv},#{estado_pagado},#{tipo_cambio},#{id_egreso},#{monto_detraccion},#{monto_percepcion},#{fecha_pago_detraccion},#{monto_igv},#{total_pagado});"})
   @SelectKey(
      statement = {"select currval('sec_documento') as id_documento"},
      keyProperty = "id_documento",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_documento",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarDocumento(__DocumentoGemp var1);

   List<_DocumentoCpe> listarDocumento(_DocumentoCpe var1);

   @Select({"SELECT * FROM documento WHERE id_documento=#{id_documento};"})
   __DocumentoGemp retornaDocumentoId(__DocumentoGemp var1);

   @Select({"select nro_comprobante from documento where id_empresa=#{id_empresa} order by CAST ( nro_comprobante AS integer ) desc limit 1"})
   String retornaultimonrocomprobante(__DocumentoGemp var1);

   __DocumentoGemp retornaDocumentoPorId(@Param("docu") __DocumentoGemp var1);

   __DocumentoGemp retornaDocumentoCPEXML(@Param("docu") __DocumentoGemp var1);

   @Update({"update documento set total_percepciones=#{total_percepciones}, total_detracciones=#{total_detracciones}, id_ingreso=#{id_ingreso},subtotal_soles=#{subtotal_soles},monto_percepcion=#{monto_percepcion},monto_detraccion=#{monto_detraccion},total_soles=#{total_soles},subtotal_dolares=#{subtotal_dolares},total_dolares=#{total_dolares},id_cliente=#{id_cliente},serie_comprobante=#{serie_comprobante},nro_comprobante=#{nro_comprobante},fecha_documento=#{fecha_documento},cod_moneda=#{cod_moneda},descripcion=#{descripcion},cod_tipo_documento=#{cod_tipo_documento},tipo_operacion=#{tipo_operacion},total_igv=#{total_igv},estado_pagado=#{estado_pagado},tipo_cambio=#{tipo_cambio},id_egreso=#{id_egreso},total_pagado=#{total_pagado}  where id_documento=#{id_documento};"})
   Integer actualizarDocumento(__DocumentoGemp var1);

   @Delete({" delete from documento where id_documento=#{id_documento}; "})
   Integer eliminarDocumento(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCostoIngreso(__DocumentoGemp var1);

   List<__DocumentoGemp> retornaDocumentoPorIdCentroCostoEgreso(__DocumentoGemp var1);
}
