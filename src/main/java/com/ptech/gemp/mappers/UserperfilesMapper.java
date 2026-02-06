package com.ptech.gemp.mappers;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain.Userperfiles;

@Mapper
public interface UserperfilesMapper {
   @Insert({" insert into userperfiles(id_perfiles,id_usuarios,estado)values(#{id_perfiles},#{id_usuarios},#{estado});"})
   @SelectKey(
      statement = {"select currval('sec_userperfiles') as id_user_perfiles"},
      keyProperty = "id_user_perfiles",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_user_perfiles",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertUserperf(Userperfiles var1);

   @Update({"update userperfiles set id_perfiles=#{id_perfiles} where id_usuarios=#{id_usuarios};"})
   Integer actualizarUserperfil(Userperfiles var1);

   @Delete({" delete from userperfiles where id_usuarios=#{id_usuarios}; "})
   Integer eliminarUserPerfil(Userperfiles var1);
}
