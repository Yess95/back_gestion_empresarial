package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain._Clientes;

public interface _ClienteService {
   Integer insertarCliente(_Clientes var1);

   List<_Clientes> listarCliente(_Clientes var1);

   List<_Clientes> listarClienteDocumento(_Clientes var1);

   List<_Clientes> listarClientePorEmpresa(_Clientes var1);

   Integer actualizarCliente(_Clientes var1);

   Integer eliminarCliente(_Clientes var1);

   Integer eliminarDocumentoPorIdCliente(_Clientes var1);

   _Clientes retornaClientePorIdcliente(_Clientes var1);

   Integer actualizarClientePorNumDocumento(_Clientes var1);
}
