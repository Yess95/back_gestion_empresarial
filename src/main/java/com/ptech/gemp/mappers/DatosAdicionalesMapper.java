package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Datos_adicionales_Iniciales;

@Mapper
public interface DatosAdicionalesMapper {
   @Select({" select * from  datos_adicionales; "})
   List<_Datos_adicionales> listarDatosAdicionales(_Datos_adicionales var1);

   @Select({" select * from  datos_adicionales where ano=#{ano} and id_cuenta=#{id_cuenta} and id_centro_costo=#{id_centro_costo} order by mes asc ; "})
   List<_Datos_adicionales> listarDatosAdicionalesxAñoyIdCuenta(_Datos_adicionales var1);

   @Select({" select * from  datos_adicionales where ano=#{ano} and id_cuenta=#{id_cuenta} order by mes asc ; "})
   List<_Datos_adicionales> listarDepreciacionxAñoyIdCuenta(_Datos_adicionales var1);

   @Insert({"insert into datos_adicionales (inventario_inicio, compra_mes, inventario_fin, id_cuenta, depreciacion, fecha_operacion, id_centro_costo, mes, ano) values(#{inventario_inicio}, #{compra_mes}, #{inventario_fin}, #{id_cuenta}, #{depreciacion}, #{fecha_operacion}, #{id_centro_costo},#{mes},#{ano});"})
   @SelectKey(
      statement = {"select currval('sec_datos_adicionales') as id_datos_adicionales"},
      keyProperty = "id_datos_adicionales",
      before = false,
      resultType = int.class
   )
   Integer insertarDatosAdicionales(_Datos_adicionales var1);

   @Update({"update datos_adicionales set inventario_inicio=#{inventario_inicio}, compra_mes=#{compra_mes}, inventario_fin=#{inventario_fin}, id_cuenta=#{id_cuenta}, depreciacion=#{depreciacion}, fecha_operacion=#{fecha_operacion}, id_centro_costo=#{id_centro_costo}, mes=#{mes}, ano=#{ano} where id_datos_adicionales=#{id_datos_adicionales};"})
   Integer actualizarDatosAdicionales(_Datos_adicionales var1);

   @Delete({" delete from datos_adicionales where id_datos_adicionales=#{id_datos_adicionales}; "})
   Integer eliminarDatosAdicionales(_Datos_adicionales var1);

   @Select({"SELECT * FROM datos_adicionales WHERE id_cuenta = #{id_cuenta} and ano = #{ano} and id_centro_costo = #{id_centro_costo} and mes = #{mes} "})
   _Datos_adicionales ltDatosAdicionales(_Datos_adicionales var1);

   @Insert({"insert into datos_adicionales (id_cuenta, depreciacion, mes, ano, fecha_operacion) values(#{id_cuenta}, #{depreciacion}, #{mes}, #{ano}, #{fecha_operacion});"})
   @SelectKey(
      statement = {"select currval('sec_datos_adicionales') as id_datos_adicionales"},
      keyProperty = "id_datos_adicionales",
      before = false,
      resultType = int.class
   )
   Integer insertarDatosAdicionalesDepreciacion(_Datos_adicionales var1);

   @Insert({"insert into datos_adicionales_iniciales (id_cuenta, id_centro_costo, mes, ano, inventario_inicio) values(#{id_cuenta}, #{id_centro_costo}, #{mes}, #{ano}, #{inventario_inicio});"})
   @SelectKey(
      statement = {"select currval('sec_datos_adicionales_iniciales') as id_datos_adicionales_iniciales"},
      keyProperty = "id_datos_adicionales_iniciales",
      before = false,
      resultType = int.class
   )
   Integer insertarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   @Select({"SELECT * FROM datos_adicionales_iniciales WHERE ano = #{ano}  and id_centro_costo = #{id_centro_costo} and id_cuenta=#{id_cuenta} "})
   _Datos_adicionales_Iniciales listaDatosAdicionalesInicialesPorAño(_Datos_adicionales_Iniciales var1);

   @Select({"SELECT * FROM datos_adicionales_iniciales WHERE id_cuenta = #{id_cuenta} and id_centro_costo = #{id_centro_costo} order by ano desc limit 1 "})
   _Datos_adicionales_Iniciales listaDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   @Update({"update datos_adicionales_iniciales set inventario_inicio=#{inventario_inicio}, id_cuenta=#{id_cuenta},  id_centro_costo=#{id_centro_costo}, mes=#{mes}, ano=#{ano} where id_datos_adicionales_iniciales=#{id_datos_adicionales_iniciales}"})
   Integer actualizarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales var1);

   @Select({" select * from  datos_adicionales_iniciales where id_cuenta=#{id_cuenta} and id_centro_costo=#{id_centro_costo} and mes=#{mes} and ano=#{ano} order by mes asc; "})
   _Datos_adicionales_Iniciales RetornarInventarioInicial(_Datos_adicionales_Iniciales var1);

   @Select({"select * from datos_adicionales where id_cuenta=#{id_cuenta} and id_centro_costo=#{id_centro_costo} and mes=#{mes} and ano=#{ano} order by mes asc; "})
   _Datos_adicionales RetornarInventarioAdicional(_Datos_adicionales var1);

   @Select({" select id_datos_adicionales,id_cuenta,depreciacion,mes,ano from  datos_adicionales where id_cuenta=#{id_cuenta} and mes=#{mes} and ano=#{ano} order by mes asc; "})
   _Datos_adicionales RetornaDepreciacion(_Datos_adicionales var1);

   @Select({" select * from  datos_adicionales where id_cuenta=#{id_cuenta} and mes=#{mes} and ano=#{ano} "})
   _Datos_adicionales RetornarDepreciacion(_Datos_adicionales var1);

   @Select({" select * from  datos_adicionales where id_cuenta=#{id_cuenta} and mes=#{mes} and ano=#{ano} "})
   _Datos_adicionales RetornarlsDepreciacion(_Datos_adicionales var1);

   @Select({" select * from  datos_adicionales where id_cuenta=#{id_cuenta} and id_centro_costo=#{id_centro_costo} and mes=#{mes} and ano=#{ano} order by mes asc; "})
   _Datos_adicionales RetornarInventarioFinal(_Datos_adicionales_Iniciales var1);

   @Update({"update datos_adicionales set inventario_inicio=#{inventario_inicio}, compra_mes=#{compra_mes}, inventario_fin=#{inventario_fin} , depreciacion=#{depreciacion}, fecha_operacion=#{fecha_operacion}  where id_centro_costo=#{id_centro_costo} and mes=#{mes} and  ano=#{ano} and  id_cuenta=#{id_cuenta};"})
   Integer actualizarDatosAdicionalesPorMesPorAno(_Datos_adicionales var1);

   @Update({"update datos_adicionales set inventario_inicio=#{inventario_inicio}   where id_centro_costo=#{id_centro_costo} and mes=#{mes} and  ano=#{ano} and id_cuenta=#{id_cuenta};"})
   Integer actualizarInventatioInicialPorMesPorAno(_Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoNivel1(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoNivel2(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoNivel3(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoNivel4(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoPadreNivel1(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoPadreNivel2(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoPadreNivel3(@Param("datosadicionales") _Datos_adicionales var1);

   List<_Datos_adicionales> retornaDAPorCuentaYCentroCostoPadreNivel4(@Param("datosadicionales") _Datos_adicionales var1);

   @Select({" select id_datos_adicionales,depreciacion,mes,ano from  datos_adicionales where id_cuenta=#{id_cuenta} and ano=#{ano} "})
   List<_Datos_adicionales> retornaDAPorCuenta(_Datos_adicionales var1);

   @Select({"SELECT * FROM datos_adicionales_iniciales WHERE id_cuenta = #{id_cuenta} and id_centro_costo = #{id_centro_costo} and ano = #{ano}"})
   _Datos_adicionales_Iniciales RetornarInventarioInicialxAnio(_Datos_adicionales_Iniciales var1);

   @Update({"update datos_adicionales set depreciacion=#{depreciacion}, fecha_operacion=#{fecha_operacion} where mes=#{mes} and  ano=#{ano} and  id_cuenta=#{id_cuenta};"})
   Integer actualizarDepreciacionPorMesPorAno(_Datos_adicionales var1);
}
