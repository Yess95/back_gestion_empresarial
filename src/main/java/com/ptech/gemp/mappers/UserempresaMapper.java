package com.ptech.gemp.mappers;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain.Userempresa;

@Mapper
public interface UserempresaMapper {
   @Insert({" insert into userempresa(id_usuarios,id_empresa)values(#{id_usuarios},#{id_empresa});"})
   @SelectKey(
      statement = {"select currval('sec_userempresa') as id_user_empresa"},
      keyProperty = "id_user_empresa",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_user_empresa",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertUserEmpr(Userempresa var1);

   @Delete({" delete from userempresa where id_usuarios=#{id_usuarios}; "})
   Integer eliminarUserEmpr(Userempresa var1);
}
