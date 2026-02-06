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
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Centro_Costo_Cuenta;

@Mapper
public interface CentroCostoMapper {
   @Insert({" insert into centro_costo(id_tipo_centro_costo, descripcion, nombre, niveles, id_empresa)values(#{id_tipo_centro_costo}, #{descripcion}, #{nombre}, #{niveles}, #{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_centro_costo') as id_centro_costo"},
      keyProperty = "id_centro_costo",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_centro_costo",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCentro_Costo(_Centro_Costo var1);

   @Update({"update centro_costo set id_tipo_centro_costo=#{id_tipo_centro_costo}, descripcion=#{descripcion}, nombre=#{nombre},niveles=#{niveles} where id_centro_costo=#{id_centro_costo};"})
   Integer actualizarCentro_Costo(_Centro_Costo var1);

   @Insert({" insert into centro_costo_2(id_centro_costo, descripcion, nombre)values(#{id_centro_costo}, #{descripcion}, #{nombre});"})
   @SelectKey(
      statement = {"select currval('sec_centro_costo_2') as id_centro_costo_2"},
      keyProperty = "id_centro_costo_2",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_centro_costo_2",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCentro_Costo2(_Centro_Costo var1);

   @Select({"select id_centro_costo_2 from centro_costo_2 where id_centro_costo=#{id_centro_costo}"})
   List<_Centro_Costo> retornaCentroCosto2(_Centro_Costo var1);

   @Update({"update centro_costo_2 set  descripcion=#{descripcion}, nombre=#{nombre} where id_centro_costo_2=#{id_centro_costo_2};"})
   Integer actualizarCentro_Costo2(_Centro_Costo var1);

   @Delete({" delete from centro_costo_2 where id_centro_costo_2=#{id_centro_costo_2}  ; "})
   Integer deleteCentro_Costo2(_Centro_Costo var1);

   @Delete({" delete from centro_costo  where id_centro_costo=#{id_centro_costo}  ; "})
   Integer deleteCentro_Costo(_Centro_Costo var1);

   @Delete({" delete from centro_costo_2 where id_centro_costo=#{id_centro_costo}  ; "})
   Integer deleteCentro_Costo2PorCC1(_Centro_Costo var1);

   @Delete({" delete from centro_costo_3 where id_centro_costo_2=#{id_centro_costo_2}  ; "})
   Integer deleteCentro_Costo3PorCC2(_Centro_Costo var1);

   @Delete({" delete from centro_costo_4 where id_centro_costo_3=#{id_centro_costo_3}  ; "})
   Integer deleteCentro_Costo4PorCC3(_Centro_Costo var1);

   @Select({"select * from centro_costo_2"})
   List<_Centro_Costo> listarCentro_Costo2();

   @Select({"select * from centro_costo_3"})
   List<_Centro_Costo> listarCentro_Costo3();

   @Insert({" insert into centro_costo_3(id_centro_costo_2, descripcion, nombre)values(#{id_centro_costo_2}, #{descripcion}, #{nombre});"})
   @SelectKey(
      statement = {"select currval('sec_centro_costo_3') as id_centro_costo_3"},
      keyProperty = "id_centro_costo_3",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_centro_costo_3",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCentro_Costo3(_Centro_Costo var1);

   @Select({"select id_centro_costo_3 from centro_costo_3 where id_centro_costo_2=#{id_centro_costo_2}"})
   List<_Centro_Costo> retornaCentroCosto3(_Centro_Costo var1);

   @Update({"update centro_costo_3 set  descripcion=#{descripcion}, nombre=#{nombre} where id_centro_costo_3=#{id_centro_costo_3};"})
   Integer actualizarCentro_Costo3(_Centro_Costo var1);

   @Delete({" delete from centro_costo_3 where id_centro_costo_3=#{id_centro_costo_3}  ; "})
   Integer deleteCentro_Costo3(_Centro_Costo var1);

   @Insert({" insert into centro_costo_4(id_centro_costo_3, descripcion, nombre)values(#{id_centro_costo_3}, #{descripcion}, #{nombre});"})
   @SelectKey(
      statement = {"select currval('sec_centro_costo_4') as id_centro_costo_4"},
      keyProperty = "id_centro_costo_4",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_centro_costo_4",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCentro_Costo4(_Centro_Costo var1);

   @Update({"update centro_costo_4 set  descripcion=#{descripcion}, nombre=#{nombre} where id_centro_costo_4=#{id_centro_costo_4};"})
   Integer actualizarCentro_Costo4(_Centro_Costo var1);

   @Delete({" delete from centro_costo_4 where id_centro_costo_4=#{id_centro_costo_4}  ; "})
   Integer deleteCentro_Costo4(_Centro_Costo var1);

   @Select({"select id_centro_costo_4 from centro_costo_4 where id_centro_costo_3=#{id_centro_costo_3}"})
   List<_Centro_Costo> retornaCentroCosto4(_Centro_Costo var1);

   @Insert({" insert into centro_costo_cuentas(id_centro_costo, id_cuenta, reporte1, tipo_comportamiento_reporte1, reporte2, tipo_comportamiento_reporte2,niveles)values(#{id_centro_costo}, #{id_cuenta}, #{reporte1}, #{tipo_comportamiento_reporte1}, #{reporte2}, #{tipo_comportamiento_reporte2},#{niveles});"})
   @SelectKey(
      statement = {"select currval('sec_centro_costo_cuentas') as id_centro_costo_cuentas"},
      keyProperty = "id_centro_costo_cuentas",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_centro_costo_cuentas",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCentro_Costo_Cuenta(_Centro_Costo_Cuenta var1);

   @Delete({" delete from centro_costo_cuentas where id_centro_costo=#{id_centro_costo} and niveles=#{niveles}  ; "})
   Integer deleteCentro_Costo_Cuenta(_Centro_Costo var1);

   @Delete({" delete from centro_costo_cuentas where id_centro_costo=#{id_centro_costo}"})
   Integer deleteCentro_Costo_CuentaNvl1(_Centro_Costo var1);

   @Delete({"delete from centro_costo_cuentas where id_centro_costo = #{id_centro_costo} AND niveles = #{niveles}"})
   Integer elminarCeCostoxIdCeCostoNivel(_Centro_Costo var1);

   @Select({" select *from centro_costo where id_tipo_centro_costo in (#{filtro_tipo_centro_de_costo1},#{filtro_tipo_centro_de_costo5}) and id_empresa=#{id_empresa} "})
   List<_Centro_Costo> retornaListaCosto(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo in (#{filtro_tipo_centro_de_costo1},#{filtro_tipo_centro_de_costo5}) order by id_tipo_centro_costo desc;"})
   List<_Centro_Costo> listarCentroCostosIngresosOperativos(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo in (#{filtro_tipo_centro_de_costo3},#{filtro_tipo_centro_de_costo4},#{filtro_tipo_centro_de_costo5},#{filtro_tipo_centro_de_costo6},#{filtro_tipo_centro_de_costo7}) order by id_tipo_centro_costo asc;"})
   List<_Centro_Costo> listarCentroCostosEgresosOperativos(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo in (#{filtro_tipo_centro_de_costo4},#{filtro_tipo_centro_de_costo5},#{filtro_tipo_centro_de_costo7}) order by id_tipo_centro_costo asc;"})
   List<_Centro_Costo> listarCentroCostosEgresosOperativosServicios(_Centro_Costo var1);

   List<_Centro_Costo> listarCuentasFlujodeInversion(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCuentasIngresosFinancieros(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCuentasEgresosFinancieros(@Param("ccostos") _Centro_Costo var1);

   @Select({"select * from centro_costo_2 where id_centro_costo=#{id_centro_costo};"})
   List<_Centro_Costo> listarCentroCostosNivel2(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosNivel3(@Param("cc2") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosNivel4(@Param("cc3") _Centro_Costo var1);

   @Select({"select * from centro_costo where id_centro_costo=#{id_centro_costo};"})
   List<_Centro_Costo> listarCentroCostos1(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos2(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos3(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos4(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listaCentroCostoxIdEmpresDA(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listaCentroCostoxIdEmpres(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostos(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosIngreso(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresoProductora(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosEgresoServicios(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listaCentroCostoxTipo(@Param("costo") _Centro_Costo var1);

   List<_Centro_Costo> listCCporEmpresa(@Param("costo") _Centro_Costo var1);

   _Centro_Costo retornaCCporIdCentroCostoNivel2(@Param("ccostos") _Centro_Costo var1);

   _Centro_Costo retornaCCporIdCentroCostoNivel3(@Param("ccostos") _Centro_Costo var1);

   _Centro_Costo retornaCCporIdCentroCostoNivel4(@Param("ccostos") _Centro_Costo var1);

   _Centro_Costo retornaCCporIdCentroCostoNivel1(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporCodigoFlujoYnivel1(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporCodigoFlujoYnivel2(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporCodigoFlujoYnivel3(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporCodigoFlujoYnivel4(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporNivel1(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporNivel2(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporNivel3(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> retornaCCporNivel4(@Param("ccostos") _Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo  = #{filtro_tipo_centro_de_costo5} ;"})
   List<_Centro_Costo> listarCentroCostosUtilidadBrutaVentasNetas(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo  = #{filtro_tipo_centro_de_costo6} ;"})
   List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostoVentasTip6(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo  in( #{filtro_tipo_centro_de_costo5},#{filtro_tipo_centro_de_costo6}) order by id_tipo_centro_costo asc ;"})
   List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentas(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo  = #{filtro_tipo_centro_de_costo4} ;"})
   List<_Centro_Costo> listarCentroCostosUtilidadOperativa(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo  = #{filtro_tipo_centro_de_costo5} ;"})
   List<_Centro_Costo> listarCentroCostosCCT5(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo in(#{filtro_tipo_centro_de_costo1},#{filtro_tipo_centro_de_costo2},#{filtro_tipo_centro_de_costo3}) order by id_tipo_centro_costo asc ;"})
   List<_Centro_Costo> listarCentroCostosUtilidadNetaIgv(_Centro_Costo var1);

   @Select({"select id_centro_costo,id_tipo_centro_costo,nombre,id_empresa,niveles  from centro_costo where id_empresa=#{id_empresa} and id_tipo_centro_costo = #{filtro_tipo_centro_de_costo7} ;"})
   List<_Centro_Costo> listarCentroCostoUtilidadNeta(_Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosPorIdPadreNivel2(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosPorIdPadreNivel3(@Param("ccostos") _Centro_Costo var1);

   List<_Centro_Costo> listarCentroCostosPorIdPadreNivel4(@Param("ccostos") _Centro_Costo var1);

   @Select({"select * from centro_costo where id_tipo_centro_costo = #{id_tipo_centro_costo} and id_empresa = #{id_empresa} AND nombre = #{nombre}"})
   _Centro_Costo listarCentroCostoPorTipoDesc(_Centro_Costo var1);
}
