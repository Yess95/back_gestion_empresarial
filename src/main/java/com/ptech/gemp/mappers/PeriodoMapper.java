package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain.PeriodoAno;
import com.ptech.gemp.domain.PeriodoMes;

@Mapper
public interface PeriodoMapper {
   @Select({"select id_periodo_mes,cod_pdo_mes,desc_periodo_mes from periodo_mes ;"})
   List<PeriodoMes> listarPeriodoMes();

   @Select({"select id_periodo_año, desc_periodo_año from periodo_año;"})
   List<PeriodoAno> listarPeriodoAno();

   @Select({"SELECT * FROM periodo_año  ORDER BY desc_periodo_año ASC FETCH NEXT 1 ROW ONLY"})
   PeriodoAno lsPrimerAno();

   @Select({"SELECT id_periodo_año, desc_periodo_año FROM periodo_año WHERE desc_periodo_año BETWEEN #{primer_ano} AND #{actual_ano} order by desc_periodo_año desc  "})
   List<PeriodoAno> lsAnoFiltro(PeriodoAno var1);
}
