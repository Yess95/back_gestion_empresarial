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
import com.ptech.gemp.domain._Clientes;

@Mapper
public interface ClienteMapper {
   @Insert({" insert into cliente(id_empresa,tipo_doc,nro_doc,razon_social,razon_comercial,email,direccion_fiscal,movil,fijo,cuenta_detraccion)values(#{id_empresa},#{tipo_doc},#{nro_doc},#{razon_social},#{razon_comercial},#{email},#{direccion_fiscal},#{movil},#{fijo},#{cuenta_detraccion});"})
   @SelectKey(
      statement = {"select currval('sec_cliente') as id_cliente"},
      keyProperty = "id_cliente",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_cliente",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarCliente(_Clientes var1);

   @Select({"select * from cliente where id_empresa=#{id_empresa};"})
   List<_Clientes> listarCliente(_Clientes var1);

   List<_Clientes> listarClientePorEmpresa(@Param("param") _Clientes var1);

   @Update({"update cliente set id_empresa=#{id_empresa}, tipo_doc=#{tipo_doc}, nro_doc=#{nro_doc},razon_social=#{razon_social}, razon_comercial=#{razon_comercial}, email=#{email},direccion_fiscal=#{direccion_fiscal}, movil=#{movil}, fijo=#{fijo}, cuenta_detraccion=#{cuenta_detraccion} where id_cliente=#{id_cliente};"})
   Integer actualizarCliente(_Clientes var1);

   @Delete({" delete from cliente where id_cliente=#{id_cliente}; "})
   Integer eliminarCliente(_Clientes var1);

   @Delete({"delete from documento where id_cliente=#{id_cliente};"})
   Integer eliminarDocumentoPorIdCliente(_Clientes var1);

   _Clientes retornaClientePorIdcliente(@Param("param") _Clientes var1);

   @Update({"update cliente set id_empresa=#{id_empresa}, tipo_doc=#{tipo_doc}, nro_doc=#{nro_doc},razon_social=#{razon_social}, razon_comercial=#{razon_comercial}, email=#{email},direccion_fiscal=#{direccion_fiscal}, movil=#{movil}, fijo=#{fijo}, cuenta_detraccion=#{cuenta_detraccion} where nro_doc=#{nro_doc};"})
   Integer actualizarClientePorNumDocumento(_Clientes var1);

   @Select({"select id_cliente,razon_social,nro_doc from cliente"})
   List<_Clientes> listarClienteDocumento(_Clientes var1);
}
