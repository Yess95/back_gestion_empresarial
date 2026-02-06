package com.ptech.gemp.mappers;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain._Log;

@Mapper
public interface LogMapper {
   @Insert({" insert into tabla_log(mensage) values(#{mensage}) ;"})
   @SelectKey(
      statement = {"select currval('sec_log') as id_log"},
      keyProperty = "id_log",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_log",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer insertaMsgLog(_Log var1);
}
