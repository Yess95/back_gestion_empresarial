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
import com.ptech.gemp.domain._Cobro;
import com.ptech.gemp.domain._TipoCobro;

@Mapper
public interface TipoCobroMapper {
   @Select({" select id_tipo_cobro,descripcion from  tipo_cobro where id_empresa = #{id_empresa} order by id_tipo_cobro  ; "})
   List<_TipoCobro> retornaTipoCobro(_TipoCobro var1);

   @Select({" select id_cobro,descripcion from  cobro; "})
   List<_Cobro> retornaCobro(_Cobro var1);

   @Insert({" insert into tipo_cobro(descripcion, id_empresa)values(#{descripcion}, #{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_tipo_cobro') as id_tipo_cobro"},
      keyProperty = "id_tipo_cobro",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_tipo_cobro",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertartipo_cobro(_TipoCobro var1);

   @Update({"update tipo_cobro set descripcion=#{descripcion} where id_tipo_cobro=#{id_tipo_cobro};"})
   Integer actualizarTipoCobro(_TipoCobro var1);

   @Delete({" delete from tipo_cobro where id_tipo_cobro=#{id_tipo_cobro}; "})
   Integer eliminarTipoCobro(_TipoCobro var1);
}
