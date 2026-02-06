package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain._TipoCuenta;
import org.springframework.stereotype.Repository;

@Repository("tipocuentaMapper")
public interface Tipo_CuentaMapper {
   @Select({"select cod_tipo_cuenta,descripcion from tipo_cuenta"})
   List<_TipoCuenta> comboTipoCuenta();
}
