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
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._TipoOperacionIngreso;

@Mapper
public interface IngresoMapper {
   @Insert({" insert into ingreso(id_empresa,cuenta_ingreso,tipo_cobro,cobro,cuenta_numero,fecha_estimada_cobro,fecha_real_cobro,descripcion,id_centro_costo) values(#{id_empresa},#{cuenta_ingreso},#{tipo_cobro},#{cobro},#{cuenta_numero},#{fecha_estimada_cobro},#{fecha_real_cobro},#{descripcion},#{id_centro_costo});"})
   @SelectKey(
      statement = {"select currval('sec_ingreso') as id_ingreso"},
      keyProperty = "id_ingreso",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_ingreso",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarIngreso(_Ingreso var1);

   List<_Ingreso> listarIngreso(@Param("ingreso") _Ingreso var1);

   List<_Ingreso> listarIngresoPorCentroCosto(@Param("ingreso") _Ingreso var1);

   List<_Ingreso> listarIngresosPorCobrar(@Param("ingreso") _Ingreso var1);

   _Ingreso retornaTotalEgresosPorCC(@Param("ingreso") _Ingreso var1);

   @Insert({" update ingreso set id_empresa=#{id_empresa},cuenta_ingreso=#{cuenta_ingreso},tipo_cobro=#{tipo_cobro},cobro=#{cobro},cuenta_numero=#{cuenta_numero},fecha_estimada_cobro=#{fecha_estimada_cobro},fecha_real_cobro=#{fecha_real_cobro},descripcion=#{descripcion}where id_ingreso=#{id_ingreso};"})
   Integer actualizarIngreso(_Ingreso var1);

   @Insert({" update ingreso set cobro=#{cobro} where id_ingreso=#{id_ingreso} ;"})
   Integer actualizarEstadoIngreso(_Ingreso var1);

   @Delete({" delete from ingreso where id_ingreso=#{id_ingreso}; "})
   Integer eliminarIngreso(_Ingreso var1);

   @Select({" select id_tipo_operac_ingreso,desc_tipo_operac from  tipo_operac_ingreso;"})
   List<_TipoOperacionIngreso> retornaTipoOpeIngreso(_TipoOperacionIngreso var1);
}
