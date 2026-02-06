package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import com.ptech.gemp.domain.PeriodoAno;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.mappers.PeriodoMapper;
import com.ptech.gemp.service.PeriodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("periodoService")
public class PeriodoServiceImpl implements PeriodoService {
   @Autowired
   PeriodoMapper periodoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<PeriodoMes> listarPeriodoMes() {
      new ArrayList();

      try {
         return this.periodoMapper.listarPeriodoMes();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listarPeriodoMes. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public List<PeriodoAno> listarPeriodoAno() {
      return null;
   }

   @Override
   public List<PeriodoAno> lsAnoFiltro(PeriodoAno obj) {
      new PeriodoAno();
      new ArrayList();

      try {
         PeriodoAno lsano1 = this.periodoMapper.lsPrimerAno();
         Calendar fecha = new GregorianCalendar();
         Integer b = fecha.get(1);
         obj.setPrimer_ano(lsano1.getDesc_periodo_año());
         obj.setActual_ano(b.toString());
         return this.periodoMapper.lsAnoFiltro(obj);
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " lsAnoFiltro. ERROR : " + var6.getMessage());
         throw var6;
      }
   }
}
