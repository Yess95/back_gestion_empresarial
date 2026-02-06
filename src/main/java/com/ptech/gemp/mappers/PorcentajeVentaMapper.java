package com.ptech.gemp.mappers;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain._Porcentaje_Venta;
import org.springframework.stereotype.Repository;

@Repository("porcentajeVentaMapper")
public interface PorcentajeVentaMapper {
   @Select({" select * from porcentaje_venta where id_centro_costo = #{id_centro_costo} and niveles = #{niveles};"})
   _Porcentaje_Venta retornaPorcentajeVenta(_Porcentaje_Venta var1);

   @Insert({" insert into porcentaje_venta(id_centro_costo,niveles,porcentaje) values(#{id_centro_costo},#{niveles},#{porcentaje});"})
   @SelectKey(
      statement = {"select currval('sec_porcentaje_ventas') as id_porcentaje_venta"},
      keyProperty = "id_porcentaje_venta",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_porcentaje_venta",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaPorcentajeVenta(_Porcentaje_Venta var1);

   @Update({" update porcentaje_venta set porcentaje=#{porcentaje} where id_centro_costo=#{id_centro_costo} and niveles = #{niveles}; "})
   Integer actualizaPorcentajeVenta(_Porcentaje_Venta var1);
}
