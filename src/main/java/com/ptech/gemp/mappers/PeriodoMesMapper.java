package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain.PeriodoMes;

@Mapper
public interface PeriodoMesMapper {
   @Select({"select id_periodo_mes,cod_pdo_mes,desc_periodo_mes,abrv_periodo_mes from periodo_mes ;"})
   List<PeriodoMes> listarPeriodoMes();
}
