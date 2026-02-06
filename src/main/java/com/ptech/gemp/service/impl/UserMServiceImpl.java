package com.ptech.gemp.service.impl;

import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.User;
import com.ptech.gemp.mappers.UserMapper;
import com.ptech.gemp.service.UserMService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service("userMService")
@Transactional(
   propagation = Propagation.REQUIRED,
   rollbackFor = {Exception.class}
)
public class UserMServiceImpl implements UserMService {
   @Resource(
      name = "userMapper"
   )
   private UserMapper userMapper;

   @Override
   public Integer insertaUsuario(User u) {
      return this.userMapper.insertUser(u);
   }

   @Override
   public List<User> retorna() {
      return this.userMapper.findAllUsers();
   }
}
