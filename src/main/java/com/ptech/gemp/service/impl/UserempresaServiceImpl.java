package com.ptech.gemp.service.impl;

import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Userempresa;
import com.ptech.gemp.mappers.UserempresaMapper;
import com.ptech.gemp.service.UserempresaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("userempresaService")
public class UserempresaServiceImpl implements UserempresaService {
   @Resource(
      name = "userempresaMapper"
   )
   UserempresaMapper userempresaMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertUserEmpr(Userempresa userempresa) {
      Integer auxiliar = 0;

      try {
         return this.userempresaMapper.insertUserEmpr(userempresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaSutipooperacionPorEstado. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarUserEmpr(Userempresa userempresa) {
      Integer user = 0;

      try {
         return this.userempresaMapper.eliminarUserEmpr(userempresa);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaSutipooperacionPorEstado. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
