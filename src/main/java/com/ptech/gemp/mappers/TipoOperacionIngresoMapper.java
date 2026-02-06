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
import com.ptech.gemp.domain._TipoOperacionIngreso;

@Mapper
public interface TipoOperacionIngresoMapper {
   @Select({"select id_tipo_operac_ingreso,desc_tipo_operac from tipo_operac_ingreso where id_empresa = #{id_empresa} order by id_tipo_operac_ingreso"})
   List<_TipoOperacionIngreso> retornaTipoOperacionIngreso(_TipoOperacionIngreso var1);

   @Insert({" insert into tipo_operac_ingreso(desc_tipo_operac, id_empresa)values(#{desc_tipo_operac}, #{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_tipo_operac_ingreso') as id_tipo_operac_ingreso"},
      keyProperty = "id_tipo_operac_ingreso",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_tipo_operac_ingreso",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarTipoOperacionIngreso(_TipoOperacionIngreso var1);

   @Update({"update tipo_operac_ingreso set desc_tipo_operac=#{desc_tipo_operac} where id_tipo_operac_ingreso=#{id_tipo_operac_ingreso};"})
   Integer actualizarTipoOperacionIngreso(_TipoOperacionIngreso var1);

   @Delete({" delete from tipo_operac_ingreso where id_tipo_operac_ingreso=#{id_tipo_operac_ingreso}; "})
   Integer eliminarTipoOperacionIngreso(_TipoOperacionIngreso var1);
}
