package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain.Sutipooperacion;
import org.springframework.stereotype.Repository;

@Repository("sutipooperacionMapper")
public interface SutipooperacionMapper {
   @Select({" select * from sutipooperacion where estado=#{estado} "})
   List<Sutipooperacion> retornaSutipooperacionPorEstado(Sutipooperacion var1);

   @Delete({" delete from  sutipooperacion where id_sutipooperacion=#{id_sutipooperacion}; "})
   Integer eliminaProducto(Sutipooperacion var1);
}
