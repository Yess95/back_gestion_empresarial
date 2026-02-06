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
import com.ptech.gemp.domain.Users;

@Mapper
public interface UsersMapper {
   @Insert({" insert into usuarios(username,password,email,name,estado)values(#{username},#{password},#{email},#{name},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_usuarios') as id_usuarios"},
      keyProperty = "id_usuarios",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_usuarios",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertUsers(Users var1);

   @Select({"SELECT COUNT (username) FROM usuarios where username=#{username} ;"})
   Integer verificarUsername(Users var1);

   @Select({"select * from usuarios order by id_usuarios desc limit 1;"})
   List<Users> listUltUser();

   List<Users> retornaUsuarios(@Param("users") Users var1);

   @Delete({" delete from usuarios where id_usuarios=#{id_usuarios}; "})
   Integer eliminaUsuario(Users var1);

   @Update({"update usuarios set name=#{name},username=#{username},email=#{email},password=#{password} where id_usuarios=#{id_usuarios};"})
   Integer actualizarUser(Users var1);

   @Select({"select *  from usuarios where username=#{username}"})
   Users findByUsername(@Param("username") String var1);

   Users loginUsers(@Param("users") Users var1);

   List<Modulo> retornaModulosPaginasPorPerfil(Users var1);

   Users retornaUsuariosxIdUsuario(@Param("users") Users var1);
}
