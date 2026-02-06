package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Sutipooperacion;
import com.ptech.gemp.mappers.SutipooperacionMapper;
import com.ptech.gemp.service.SutipooperacionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("sutipooperacionService")
public class SutipooperacionServiceImpl implements SutipooperacionService {
   @Resource(
      name = "sutipooperacionMapper"
   )
   SutipooperacionMapper sutipooperacionMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<Sutipooperacion> retornaSutipooperacionPorEstado(Sutipooperacion sutipooperacion) {
      new ArrayList();

      try {
         return this.sutipooperacionMapper.retornaSutipooperacionPorEstado(sutipooperacion);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaSutipooperacionPorEstado. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
