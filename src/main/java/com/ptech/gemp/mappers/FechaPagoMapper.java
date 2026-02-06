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
import com.ptech.gemp.domain.FechaPago;

public interface FechaPagoMapper {
   @Mapper
   @Select({"select id_fecha_pago,id_operacion,estado,fecha_estimada,fecha_operacion from fecha_pago where id_operacion =#{id_operacion}"})
   List<FechaPago> listaFechaPagoPorOperacion(FechaPago var1);

   @Update({"update fecha_pago set estado=#{estado} where id_operacion =#{id_operacion};"})
   Integer actualizarEstado(FechaPago var1);

   @Update({"update fecha_pago set estado=#{estado} where id_fecha_pago =#{id_fecha_pago};"})
   Integer actualizarEstadoPorIdFecha(FechaPago var1);

   @Select({"select fecha_estimada from fecha_pago where estado =1 and id_operacion=#{id_operacion}"})
   FechaPago retornaFechaEstimada(FechaPago var1);

   @Select({"select id_operacion from fecha_pago where id_fecha_pago =#{id_fecha_pago}"})
   FechaPago listarIdOperacion(FechaPago var1);

   @Select({"SELECT * from fecha_pago where id_operacion=#{id_operacion} order by id_fecha_pago desc limit 1"})
   FechaPago listarUltimoEstado(FechaPago var1);

   @Insert({" insert into fecha_pago(id_operacion,fecha_estimada,estado,fecha_operacion,operacion)values(#{id_operacion},#{fecha_estimada},#{estado},#{fecha_operacion},#{operacion});"})
   @SelectKey(
      statement = {"select currval('sec_fechapago') as id_fecha_pago"},
      keyProperty = "id_fecha_pago",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_fecha_pago",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertar_fechaPago(FechaPago var1);

   @Delete({" delete from fecha_pago where id_fecha_pago=#{id_fecha_pago} "})
   Integer eliminarFechaPago(FechaPago var1);

   @Delete({" delete from fecha_pago where id_operacion=#{id_operacion} and operacion=#{operacion}"})
   Integer eliminarFechaPagoAll(FechaPago var1);
}
