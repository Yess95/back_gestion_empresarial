package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.mappers.PeriodoMesMapper;
import com.ptech.gemp.service.PeriodoMesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("periodomesService")
public class PeriodoMesServiceImpl implements PeriodoMesService {
   @Autowired
   PeriodoMesMapper periodoMesMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<PeriodoMes> listarPeriodoMes() {
      new ArrayList();

      try {
         return this.periodoMesMapper.listarPeriodoMes();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listarPeriodoMes. ERROR : " + var3.getMessage());
         throw var3;
      }
   }
}
