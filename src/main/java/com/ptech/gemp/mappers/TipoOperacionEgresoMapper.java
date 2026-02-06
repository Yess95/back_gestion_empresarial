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
import com.ptech.gemp.domain._TipoOperacionEgreso;

@Mapper
public interface TipoOperacionEgresoMapper {
   @Select({"select id_tipo_operac_egreso,desc_tipo_operac from tipo_operac_egreso where id_empresa = #{id_empresa} order by id_tipo_operac_egreso asc"})
   List<_TipoOperacionEgreso> retornaTipoOperacionEgreso(_TipoOperacionEgreso var1);

   @Insert({"insert into tipo_operac_egreso(desc_tipo_operac, id_empresa)values(#{desc_tipo_operac}, #{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_tipo_operac_egreso') as id_tipo_operac_egreso"},
      keyProperty = "id_tipo_operac_egreso",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_tipo_operac_egreso",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarTipoOperacionEgreso(_TipoOperacionEgreso var1);

   @Update({"update tipo_operac_egreso set desc_tipo_operac=#{desc_tipo_operac} where id_tipo_operac_egreso=#{id_tipo_operac_egreso};"})
   Integer actualizarTipoOperacionEgreso(_TipoOperacionEgreso var1);

   @Delete({" delete from tipo_operac_egreso where id_tipo_operac_egreso=#{id_tipo_operac_egreso}; "})
   Integer eliminarTipoOperacionEgreso(_TipoOperacionEgreso var1);
}
