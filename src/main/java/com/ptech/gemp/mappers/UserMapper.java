package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ptech.gemp.domain.User;

@Mapper
public interface UserMapper {
   Integer insertUser(User var1);

   User findUserById(Integer var1);

   User findByUsername(String var1);

   List<User> findAllUsers();
}
