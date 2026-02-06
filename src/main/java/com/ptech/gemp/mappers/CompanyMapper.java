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
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Tipo_Empresa;

@Mapper
public interface CompanyMapper {
   List<_Company> listEmpresa();

   List<_Company> listEmpresaxIdUsuario(@Param("param") _Company var1);

   @Select({"select tipo_empresa from company where id_empresa=#{id_empresa}"})
   String listTipoEmpresaxId(Integer var1);

   @Select({"select * from tipo_empresa"})
   List<_Tipo_Empresa> listTipoEmpresa();

   @Insert({" insert into company(nro_documento_empresa,tipo_doc_empresa,nombre_comercial_empresa,codigo_ubigeo_empresa,direccion_empresa,razon_social_empresa,usuario_sol_empresa,pass_sol_empresa,estado,logo,urlimagen,tipo_empresa,habilitado)values(#{nro_documento_empresa},#{tipo_doc_empresa},#{nombre_comercial_empresa},#{codigo_ubigeo_empresa},#{direccion_empresa},#{razon_social_empresa},#{usuario_sol_empresa},#{pass_sol_empresa},#{estado},#{logo},#{urlimagen},#{tipo_empresa},#{habilitado});"})
   @SelectKey(
      statement = {"select currval('sec_company') as id_empresa"},
      keyProperty = "id_empresa",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_empresa",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertEmpresa(_Company var1);

   @Delete({" delete from company where id_empresa=#{id_empresa}; "})
   Integer eliminarEmpresa(_Company var1);

   @Update({"update company set nro_documento_empresa=#{nro_documento_empresa}, tipo_doc_empresa=#{tipo_doc_empresa}, nombre_comercial_empresa=#{nombre_comercial_empresa},codigo_ubigeo_empresa=#{codigo_ubigeo_empresa}, direccion_empresa=#{direccion_empresa}, razon_social_empresa=#{razon_social_empresa},usuario_sol_empresa=#{usuario_sol_empresa},pass_sol_empresa=#{pass_sol_empresa}, estado=#{estado}, logo=#{logo}, urlimagen=#{urlimagen},urlarchivo=#{urlarchivo}, archivo=#{archivo},tipo_empresa=#{tipo_empresa}  where id_empresa=#{id_empresa};"})
   Integer actualizarEmpresa(_Company var1);

   @Update({"update company set url_firma=#{url_firma} where id_empresa=#{id_empresa};"})
   Integer actualizarFirma(_Company var1);

   @Update({"update company set habilitado=true where id_empresa=#{id_empresa};"})
   Integer habilitarEmpresa(_Company var1);

   @Update({"update company set habilitado=false where id_empresa=#{id_empresa};"})
   Integer desahabilitarEmpresa(_Company var1);

   _Company retornaEmpresaPorIdempresa(@Param("param") _Company var1);

   _Company retornaEmpresaPorIdempresaSinImg(@Param("param") _Company var1);

   @Select({"select id_empresa,urlimagen,nro_documento_empresa,nombre_comercial_empresa from company where id_empresa =#{id_empresa}"})
   _Company retornaUrlImagenPorIdempresa(_Company var1);

   _Company retornarTipo_Centro_CostosxEmpresa(@Param("param") _Company var1);

   @Select({"select * from company where id_empresa=#{id_empresa};"})
   List<_Company> listarEmpresas(_Company var1);
}
