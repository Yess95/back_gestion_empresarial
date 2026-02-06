package com.ptech.gemp.service.impl;

import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Userperfiles;
import com.ptech.gemp.mappers.UserperfilesMapper;
import com.ptech.gemp.service.UserperfilesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("userperfilesService")
public class UserperfilesServiceImpl implements UserperfilesService {
   @Resource(
      name = "userperfilesMapper"
   )
   UserperfilesMapper userperfilesMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertUserperf(Userperfiles userperfiles) {
      Integer auxiliar = 0;

      try {
         return this.userperfilesMapper.insertUserperf(userperfiles);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertUserperf. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarUserPerfil(Userperfiles userperfiles) {
      Integer user = 0;

      try {
         return this.userperfilesMapper.eliminarUserPerfil(userperfiles);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarUserPerfil. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
