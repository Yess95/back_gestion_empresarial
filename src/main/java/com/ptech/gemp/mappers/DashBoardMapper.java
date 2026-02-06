package com.ptech.gemp.mappers;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain.__DocumentoGemp;

@Mapper
public interface DashBoardMapper {
   List<_Clientes> retornaVentaClientexDocumento(@Param("param") _Clientes var1);

   List<_Clientes> retornaVentaClientexDocumentoCC2(@Param("param") _Clientes var1);

   List<_Clientes> retornaVentaClientexDocumentoCC3(@Param("param") _Clientes var1);

   List<_Clientes> retornaVentaClientexDocumentoCC4(@Param("param") _Clientes var1);

   List<__DocumentoGemp> retornaVentaDelAnio(@Param("param") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaVentaDelAnioCC2(@Param("param") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaVentaDelAnioCC3(@Param("param") __DocumentoGemp var1);

   List<__DocumentoGemp> retornaVentaDelAnioCC4(@Param("param") __DocumentoGemp var1);
}
