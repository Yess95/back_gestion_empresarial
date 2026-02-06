package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain._TipoDocumento;

@Mapper
public interface TipoDocumentoMapper {
   @Select({" select * from sutipodocumento"})
   List<_TipoDocumento> listarTipoDocumento(_TipoDocumento var1);

   @Insert({" insert into sutipodocumento(codigosunat,descripcion,estado)values(#{codigosunat},#{descripcion},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_sutipodocumento') as idsutipodocumento"},
      keyProperty = "idsutipodocumento",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "idsutipodocumento",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertTipoDocumento(_TipoDocumento var1);

   @Update({"update sutipodocumento set codigosunat=#{codigosunat},descripcion=#{descripcion},estado=1 where idsutipodocumento=#{idsutipodocumento};"})
   Integer actualizarTipoDocumento(_TipoDocumento var1);

   @Delete({" delete from sutipodocumento where idsutipodocumento=#{idsutipodocumento}; "})
   Integer eliminarTipoDocumento(_TipoDocumento var1);
}
