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
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain.Perfiles;

@Mapper
public interface PerfilesMapper {
   @Select({"select id_perfiles,nombres,estado,ambito from perfiles where estado = 1"})
   List<Perfiles> retornaPerfiles();

   @Select({"select id_perfiles,nombres,estado,ambito from perfiles where estado='1';"})
   List<Perfiles> retornaPerfilesTodas();

   List<Pagina> retornaPaginasMapPorPerfil(Perfiles var1);

   List<Modulo> retornaPaginasMapPorPerfilAgrupado(Perfiles var1);

   List<Perfiles> retornaPerfilesPorEstado(@Param("perfiles") Perfiles var1);

   List<Perfiles> retornaPerfilesLikePorNombre(@Param("perfiles") Perfiles var1);

   @Select({"select id_perfiles,nombres,estado,ambito from perfiles where id_perfiles =#{id_perfiles}"})
   Perfiles retornaObjPerfiles(Perfiles var1);

   Pagination retornaCantidadList(@Param("perfiles") Perfiles var1);

   @Insert({" insert into perfiles(idempresa,nombres,estado,ambito)values(#{idempresa},#{nombres},#{estado},#{ambito});"})
   @SelectKey(
      statement = {"select currval('sec_perfiles') as id_perfiles"},
      keyProperty = "id_perfiles",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_perfiles",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaPerfiles(Perfiles var1);

   @Insert({" insert into perfiles(nombres,estado)values(#{nombres},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_perfiles') as id_perfiles"},
      keyProperty = "id_perfiles",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_perfiles",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarPerfiles(Perfiles var1);

   @Insert({"insert into perfilespaginas(id_perfiles, idpagina, estado)values(#{id_perfiles},#{idpagina},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_perfilespaginas') as idperfilespaginas"},
      keyProperty = "idperfilespaginas",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "idperfilespaginas",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertarPerfilesPagina(Pagina var1);

   @Delete({"delete from perfilespaginas where id_perfiles=#{id_perfiles} and idpagina=#{idpagina}; "})
   Integer eliminaPerfilesPagina(Pagina var1);

   @Select({"select id_perfiles,nombres,estado from perfiles"})
   List<Perfiles> listPerfiles();

   @Update({"update perfiles set  nombres=#{nombres}, estado=#{estado} where id_perfiles =#{id_perfiles};"})
   Integer updatePerfiles(Perfiles var1);

   @Delete({"delete from  perfiles where id_perfiles=#{id_perfiles}; "})
   Integer eliminaPerfiles(Perfiles var1);

   List<Pagina> listPaginas(@Param("perfilespaginas") Pagina var1);
}
