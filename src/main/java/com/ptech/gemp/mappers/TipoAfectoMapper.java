package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain._TipoAfecto;
import org.springframework.stereotype.Repository;

@Repository("tipoafectoMapper")
public interface TipoAfectoMapper {
   @Select({" select * from tipo_afecto"})
   List<_TipoAfecto> retornarTipoAfecto();
}
