package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Periodo;

public interface ReporteService {
   List<Periodo> LunesPorMes(String var1) throws Exception;
}
