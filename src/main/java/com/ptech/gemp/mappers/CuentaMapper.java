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
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;

@Mapper
public interface CuentaMapper {
   @Insert({" insert into cuenta(id_empresa,cod_tipo_cuenta,descripcion_cuenta,numero_cuenta)values(#{id_empresa},#{cod_tipo_cuenta},#{descripcion_cuenta},#{numero_cuenta});"})
   @SelectKey(
      statement = {"select currval('sec_cuenta') as id_cuenta"},
      keyProperty = "id_cuenta",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_cuenta",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCuenta(_Cuenta var1);

   @Select({"select * from cuenta where id_empresa=#{id_empresa};"})
   List<_Cuenta> listarCuenta(_Cuenta var1);

   @Select({"select id_cuenta, id_empresa, cod_tipo_cuenta, descripcion_cuenta, numero_cuenta from cuenta where id_empresa=#{id_empresa};"})
   List<_Cuenta> listarCuentaPorEmpresa(_Cuenta var1);

   @Update({"update cuenta set id_empresa=#{id_empresa}, cod_tipo_cuenta=#{cod_tipo_cuenta}, descripcion_cuenta=#{descripcion_cuenta},numero_cuenta=#{numero_cuenta} where id_cuenta=#{id_cuenta};"})
   Integer actualizarCuenta(_Cuenta var1);

   @Delete({" delete from cuenta where id_cuenta=#{id_cuenta}; "})
   Integer eliminarCuenta(_Cuenta var1);

   @Select({"select * from cuenta where cod_tipo_cuenta=#{cod_tipo_cuenta} and id_empresa=#{id_empresa} ; "})
   List<_Cuenta> listarCuentaxIngreso(_Cuenta var1);

   @Select({"select * from cuenta where cod_tipo_cuenta=#{cod_tipo_cuenta} and id_empresa=#{id_empresa} ; "})
   List<_Cuenta> listarCuentaxEgreso(_Cuenta var1);

   @Select({"select * from cuenta where cod_tipo_cuenta=#{cod_tipo_cuenta} and id_empresa=#{id_empresa} ; "})
   List<_Cuenta> listarCuentaxConsumo(_Cuenta var1);

   @Select({"select id_cuenta, id_empresa, cod_tipo_cuenta, descripcion_cuenta, numero_cuenta from cuenta where id_cuenta=#{id_cuenta};"})
   _Cuenta listarCuentaPorId(_Cuenta var1);

   _Cuenta listaCuenta(@Param("datos") _Datos_adicionales var1);

   List<_Cuenta> listarCuentasCentroCostoCuenta(@Param("cuenta") _Cuenta var1);

   @Select({"select id_cuenta, id_empresa, cod_tipo_cuenta, descripcion_cuenta, numero_cuenta from cuenta where id_empresa=#{id_empresa} and cod_tipo_cuenta =#{cod_tipo_cuenta};"})
   List<_Cuenta> listarCuentaPorEmpresaTipoCuenta(_Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuenta(@Param("cuenta") _Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(@Param("cuenta") _Cuenta var1);

   List<_Cuenta> retornaCuentasPorCentroCostoCostoVenta(@Param("cuenta") _Cuenta var1);

   @Select({"select id_cuenta,descripcion_cuenta, cod_tipo_cuenta from cuenta where id_empresa=#{id_empresa} and cod_tipo_cuenta =#{cod_tipo_cuenta};"})
   _Cuenta retornaCuentaPorTipoDeCuenta(_Cuenta var1);
}
