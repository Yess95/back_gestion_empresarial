package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.Update;
import org.apache.ibatis.annotations.Options.FlushCachePolicy;
import com.ptech.gemp.domain.__Pagos_documento;

@Mapper
public interface PagosDocumentoMapper {
   List<__Pagos_documento> listarPagosPorDoc(__Pagos_documento var1);

   @Insert({" insert into pagos_documento(id_documento,monto_pagado,moneda,fecha_pago)values(#{id_documento},#{monto_pagado},#{moneda},#{fecha_pago});"})
   @SelectKey(
      statement = {"select currval('sec_pagos_documento') as id"},
      keyProperty = "id_pagos_documento",
      before = false,
      resultType = int.class
   )
   @Options(
      useGeneratedKeys = true,
      keyProperty = "id_pagos_documento",
      flushCache = FlushCachePolicy.TRUE
   )
   Integer registrarPago(__Pagos_documento var1);

   @Update({"update pagos_documento set  monto_pagado=#{monto_pagado},  fecha_pago=#{fecha_pago}  where id_pagos_documento =#{id_pagos_documento};"})
   Integer updatePago(__Pagos_documento var1);

   List<__Pagos_documento> listarPagosPorDocumento(@Param("pagosdocumento") __Pagos_documento var1);

   Double retornaSumaPorDocumento(@Param("pagosdocumento") __Pagos_documento var1);

   @Delete({" delete from pagos_documento where id_documento=#{id_documento} "})
   Integer eliminarPagosDocumentoAll(__Pagos_documento var1);
}
