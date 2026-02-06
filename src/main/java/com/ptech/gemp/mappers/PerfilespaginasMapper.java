package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain.Perfilespaginas;

@Mapper
public interface PerfilespaginasMapper {
   @Select({"select perfilesespaginas,id_perfiles,idpagina,estado from perfilespaginas ;"})
   List<Perfilespaginas> retornaPerfilespaginas();

   @Select({"select perfilesespaginas,id_perfiles,idpagina,estado from perfilespaginas where estado='1';"})
   List<Perfilespaginas> retornaPerfilespaginasTodas();

   @Select({"select perfilesespaginas,idagrupadormodulos,id_perfiles,idpagina,estado from perfilespaginas where id_perfiles=#{id_perfiles};"})
   List<Perfilespaginas> retornaPerfilespaginasPorPerfil(Perfilespaginas var1);

   List<Perfilespaginas> retornaPerfilespaginasPorEstado(@Param("perfilespaginas") Perfilespaginas var1);

   List<Perfilespaginas> retornaPerfilespaginasLikePorNombre(@Param("perfilespaginas") Perfilespaginas var1);

   @Select({"select perfilesespaginas,id_perfiles,idpagina,estado from perfilespaginas where idperfilesespaginas =#{idperfilesespaginas}"})
   Perfilespaginas retornaObjPerfilespaginas(Perfilespaginas var1);

   @Update({"update perfilespaginas set  id_perfiles=#{id_perfiles}, idpagina=#{idpagina}, estado=#{estado} where idperfilesespaginas =#{idperfilesespaginas};"})
   Integer updatePerfilespaginas(Perfilespaginas var1);

   @Insert({" insert into perfilespaginas(id_perfiles,idpagina,estado,idagrupadormodulos)values(#{id_perfiles},#{idpagina},#{estado},#{idagrupadormodulos});"})
   Integer insertaPerfilespaginas(Perfilespaginas var1);

   Integer insertaPerfilespaginaslist(@Param("list") List<Perfilespaginas> var1);

   @Delete({" delete from  perfilespaginas where idperfilesespaginas=#{idperfilesespaginas}; "})
   Integer eliminaPerfilespaginas(Perfilespaginas var1);

   @Select({"select idperfilesespaginas,id_perfiles,idpagina,estado from perfilespaginas where id_perfiles =#{id_perfiles} and idpagina=#{idpagina} and idagrupadormodulos=#{idagrupadormodulos}"})
   Perfilespaginas retornaObjPerfilespaginasPorIdPerIdPagina(Perfilespaginas var1);
}
