package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import com.ptech.gemp.domain._Centro_Costo_Cuenta;

@Mapper
public interface CentroCostosCuentasMapper {
   @Select({"select * from centro_costo_cuentas where id_centro_costo=#{id_centro_costo}"})
   List<_Centro_Costo_Cuenta> listarCentroCostos(_Centro_Costo_Cuenta var1);

   @Select({"select ccc.*  from centro_costo_cuentas ccc  inner join cuenta c on c.id_cuenta=ccc.id_cuenta  where ccc.id_centro_costo=#{id_centro_costo} and c.cod_tipo_cuenta=#{cod_tipo_cuenta}"})
   List<_Centro_Costo_Cuenta> listarCentroCostosCuentasConsumo(_Centro_Costo_Cuenta var1);
}
