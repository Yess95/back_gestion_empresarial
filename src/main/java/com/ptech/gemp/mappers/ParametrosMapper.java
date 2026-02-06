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
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain._Parametros;

@Mapper
public interface ParametrosMapper {
   @Select({"select * from parametros where  id_empresa=#{id_empresa};"})
   List<_Parametros> retornalsPorEmpresa(_Parametros var1);

   @Select({"select * from parametros where   id_empresa=#{id_empresa};"})
   List<_Parametros> retornalsGlobales(_Parametros var1);

   @Select({"select * from parametros where id_empresa=#{id_empresa} AND grupo=#{grupo};"})
   List<_Parametros> retornalsCuentasxEmpr(_Parametros var1);

   @Select({"SELECT valor FROM parametros WHERE codigo=#{codigo} AND grupo=#{grupo};"})
   _Parametros retornaValIGV(_Parametros var1);

   @Select({"SELECT valor FROM parametros WHERE codigo=#{codigo} AND grupo=#{grupo};"})
   _Parametros retornaValISC(_Parametros var1);

   @Select({"SELECT valor FROM parametros WHERE codigo=#{codigo} AND grupo=#{grupo};"})
   String retornaValor(_Parametros var1);

   List<_Parametros> retornaTipCuenParametroOtros(@Param("parametros") _Parametros var1);

   List<_Parametros> retornaParametrosPorEstadoCorreos(@Param("parametros") _Parametros var1);

   List<_Parametros> retornaParametrosPorEstado(@Param("parametros") _Parametros var1);

   List<_Parametros> retornaParametrosLikePorNombre(@Param("parametros") _Parametros var1);

   @Select({"select id_parametros,nombre,grupo,descripcion,codigo,valor,estado from parametros where id_parametros =#{id_parametros}"})
   _Parametros retornaObjParametros(_Parametros var1);

   @Select({"select id_parametros,nombre,grupo,descripcion,codigo,valor,estado from parametros where codigo=#{codigo} and id_empresa=#{id_empresa};"})
   _Parametros retornaObjParametroPorEmpresaCodigo(_Parametros var1);

   @Select({"select id_parametros,nombre,grupo,descripcion,codigo,valor,estado from parametros where grupo =#{grupo} and id_empresa=#{id_empresa}"})
   List<_Parametros> retornaObjParametrosPorGrupo(_Parametros var1);

   @Select({"select id_parametros,nombre,grupo,descripcion,codigo,valor,estado from parametros where grupo =#{grupo} and id_empresa=#{id_empresa}"})
   List<_Parametros> retornaObjParametrosPorGrupoEmpresa(_Parametros var1);

   @Select({"select id_parametros,nombre,grupo,descripcion,codigo,valor,estado from parametros where codigo =#{codigo} and id_empresa=#{id_empresa}"})
   _Parametros retornaObjParametrosPorCosigo(_Parametros var1);

   @Update({"update parametros set nombre=#{nombre},grupo=#{grupo}, descripcion=#{descripcion}, codigo=#{codigo}, valor=#{valor}, estado=#{estado} where id_parametros =#{id_parametros};"})
   Integer updateParametros(_Parametros var1);

   @Insert({" insert into parametros(id_empresa,nombre,grupo,descripcion,codigo,valor,estado)values(#{id_empresa},#{nombre},#{grupo},#{descripcion},#{codigo},#{valor},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_parametros') as id_parametros"},
      keyProperty = "id_parametros",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_parametros",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaParametros(_Parametros var1);

   @Delete({" delete from  parametros where id_parametros=#{id_parametros}; "})
   Integer eliminaParametros(_Parametros var1);

   Pagination retornaCantidadList(@Param("parametros") _Parametros var1);

   Pagination retornaCantidadListCorrep(@Param("parametros") _Parametros var1);

   @Select({"select * from parametros where grupo=#{grupo} order by codigo desc limit 1"})
   List<_Parametros> listarUltimoRegistroGlobal(_Parametros var1);

   @Select({"select * from parametros where grupo=#{grupo} and id_empresa=#{id_empresa} order by codigo desc limit 1"})
   List<_Parametros> listarUltimoRegistroEmpresa(_Parametros var1);

   @Insert({" insert into parametros(descripcion,codigo,valor,estado,grupo,nombre,id_empresa)values(#{descripcion},#{codigo},#{valor},#{estado},#{grupo},#{nombre},#{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_parametros') as id_parametros"},
      keyProperty = "id_parametros",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_parametros",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaRegistroGlobal(_Parametros var1);

   @Insert({" insert into parametros(descripcion,codigo,valor,estado,grupo,nombre,id_empresa)values(#{descripcion},#{codigo},#{valor},#{estado},#{grupo},#{nombre},#{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_parametros') as id_parametros"},
      keyProperty = "id_parametros",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_parametros",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaRegistroEmpresa(_Parametros var1);

   @Update({"update parametros set nombre=#{nombre},grupo=#{grupo}, descripcion=#{descripcion}, codigo=#{codigo}, valor=#{valor}, estado=#{estado} where id_parametros =#{id_parametros};"})
   Integer updateParamEmpGlb(_Parametros var1);

   @Select({"select id_parametros,descripcion,codigo,valor,estado,grupo,nombre from parametros ;"})
   List<_Parametros> retornaParametros();

   @Select({"select id_parametros,descripcion,codigo,valor,estado,grupo,nombre from parametros where estado='1';"})
   List<_Parametros> retornaParametrosTodas();

   @Select({"select id_parametros,descripcion,codigo,valor,estado,grupo,nombre from parametros where grupo=#{grupo};"})
   List<_Parametros> retornaParametrosPorGrupo(_Parametros var1);

   @Select({"select id_parametros,descripcion,codigo,valor,estado,grupo,nombre from parametros where codigo=#{codigo} ;"})
   _Parametros retornaObjParametrosPorCodigo(_Parametros var1);
}
