package com.ptech.gemp.service.impl;

import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Log;
import com.ptech.gemp.mappers.LogMapper;
import com.ptech.gemp.service._LogService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("logService")
public class _LogServiceImpl implements _LogService {
   @Resource(
      name = "logMapper"
   )
   LogMapper logMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertaMsgLog(_Log log) {
      Integer auxiliar = 0;

      try {
         return this.logMapper.insertaMsgLog(log);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
