package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain.Perfiles;

@Mapper
public interface PaginaMapper {
   @Select({"select idpagina,idmodulo,descripcion,url,parametros,icono,estado from pagina ;"})
   List<Pagina> retornaPagina();

   @Select({"select idpagina,idmodulo,descripcion,url,parametros,icono,estado from pagina where estado='1';"})
   List<Pagina> retornaPaginaTodas();

   List<Pagina> retornaPaginaPorEstado(@Param("pagina") Pagina var1);

   List<Pagina> retornaPaginaLikePorNombre(@Param("pagina") Pagina var1);

   @Select({"select idpagina,idmodulo,descripcion,url,parametros,icono,estado from pagina where idpagina =#{idpagina}"})
   Pagina retornaObjPagina(Pagina var1);

   @Update({"update pagina set  idmodulo=#{idmodulo}, descripcion=#{descripcion}, url=#{url}, parametros=#{parametros}, icono=#{icono}, estado=#{estado} where idpagina =#{idpagina};"})
   Integer updatePagina(Pagina var1);

   @Insert({" insert into pagina(idmodulo,descripcion,url,parametros,icono,estado)values(#{idmodulo},#{descripcion},#{url},#{parametros},#{icono},#{estado});"})
   Integer insertaPagina(Pagina var1);

   @Delete({" delete from  pagina where idpagina=#{idpagina}; "})
   Integer eliminaPagina(Pagina var1);

   List<Pagina> retornaPaginasMapPorPerfil(Perfiles var1);

   Pagination retornaCantidadList(@Param("pagina") Pagina var1);
}
