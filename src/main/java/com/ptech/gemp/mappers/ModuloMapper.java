package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Pagination;

@Mapper
public interface ModuloMapper {
   @Select({"select idmodulo,descripcion,icono,estado,orden from modulo ;"})
   List<Modulo> retornaModulo();

   @Select({"select idmodulo,descripcion,raiz,icono,estado from modulo where estado='1';"})
   List<Modulo> retornaModuloTodas();

   List<Modulo> retornaModuloPorEstado(@Param("modulo") Modulo var1);

   List<Modulo> retornaModuloLikePorNombre(@Param("modulo") Modulo var1);

   @Select({"select idmodulo,descripcion,raiz,icono,estado,orden from modulo where idmodulo =#{idmodulo}"})
   Modulo retornaObjModulo(Modulo var1);

   @Update({"update modulo set  descripcion=#{descripcion},raiz=#{raiz}, icono=#{icono}, estado=#{estado} where idmodulo =#{idmodulo};"})
   Integer updateModulo(Modulo var1);

   @Insert({" insert into modulo(descripcion,icono,estado,raiz,orden)values(#{descripcion},#{icono},#{estado},#{raiz},#{orden});"})
   Integer insertaModulo(Modulo var1);

   @Delete({" delete from  modulo where idmodulo=#{idmodulo}; "})
   Integer eliminaModulo(Modulo var1);

   Pagination retornaCantidadList(@Param("modulo") Modulo var1);
}
