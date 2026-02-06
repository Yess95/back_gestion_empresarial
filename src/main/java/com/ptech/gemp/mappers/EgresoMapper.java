package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._TipoOperacionEgreso;

@Mapper
public interface EgresoMapper {
   @Insert({" insert into egreso(id_empresa,cuenta_egreso,tipo_cobro,cobro,cuenta_numero,fecha_estimada_cobro,fecha_real_cobro,descripcion,id_centro_costo) values(#{id_empresa},#{cuenta_egreso},#{tipo_cobro},#{cobro},#{cuenta_numero},#{fecha_estimada_cobro},#{fecha_real_cobro},#{descripcion},#{id_centro_costo});"})
   @SelectKey(
      statement = {"select currval('sec_egreso') as id_egreso"},
      keyProperty = "id_egreso",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_egreso",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarEgreso(_Egreso var1);

   List<_Egreso> listarEgreso(@Param("egreso") _Egreso var1);

   List<_Egreso> listarEgresoPorCentroCosto(@Param("egreso") _Egreso var1);

   _Egreso retornaTotalEgresosPorCC(@Param("egreso") _Egreso var1);

   List<_Egreso> listarEgresosPorPagar(@Param("egreso") _Egreso var1);

   @Insert({" update egreso set cobro=#{cobro} where id_egreso=#{id_egreso} ;"})
   Integer actualizarEstadoEgreso(_Egreso var1);

   _Egreso selecEgresoxId(@Param("egreso") _Egreso var1);

   @Insert({" update egreso set id_empresa=#{id_empresa},cuenta_egreso=#{cuenta_egreso},tipo_cobro=#{tipo_cobro},cobro=#{cobro},cuenta_numero=#{cuenta_numero},fecha_estimada_cobro=#{fecha_estimada_cobro},fecha_real_cobro=#{fecha_real_cobro},descripcion=#{descripcion}where id_egreso=#{id_egreso};"})
   Integer actualizarEgreso(_Egreso var1);

   @Delete({" delete from egreso where id_egreso=#{id_egreso}; "})
   Integer eliminarEgreso(_Egreso var1);

   @Select({" select id_tipo_operac_egreso,desc_tipo_operac from  tipo_operac_egreso; "})
   List<_TipoOperacionEgreso> retornaTipoOpeEgreso(_TipoOperacionEgreso var1);
}
