package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.PeriodoAno;
import com.ptech.gemp.domain.PeriodoMes;

public interface PeriodoService {
   List<PeriodoMes> listarPeriodoMes();

   List<PeriodoAno> listarPeriodoAno();

   List<PeriodoAno> lsAnoFiltro(PeriodoAno var1);
}
