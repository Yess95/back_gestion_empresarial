package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.mappers.ClienteMapper;
import com.ptech.gemp.service._ClienteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("clienteService")
public class _ClienteServiceImpl implements _ClienteService {
   @Resource(
      name = "clienteMapper"
   )
   ClienteMapper clienteMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarCliente(_Clientes cliente) {
      Integer auxiliar = 0;

      try {
         return this.clienteMapper.insertarCliente(cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Clientes> listarCliente(_Clientes cod_cliente) {
      new ArrayList();

      try {
         return this.clienteMapper.listarClientePorEmpresa(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Clientes> listarClienteDocumento(_Clientes cod_cliente) {
      new ArrayList();

      try {
         return this.clienteMapper.listarClienteDocumento(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarClienteDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Clientes> listarClientePorEmpresa(_Clientes cod_cliente) {
      new ArrayList();

      try {
         return this.clienteMapper.listarCliente(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarClientePorEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarCliente(_Clientes cod_cliente) {
      Integer update = 0;

      try {
         return this.clienteMapper.actualizarCliente(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarCliente(_Clientes cod_cliente) {
      Integer delete = 0;

      try {
         return this.clienteMapper.eliminarCliente(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarDocumentoPorIdCliente(_Clientes documento) {
      Integer delete = 0;

      try {
         return this.clienteMapper.eliminarDocumentoPorIdCliente(documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarDocumentoPorIdCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Clientes retornaClientePorIdcliente(_Clientes cod_cliente) {
      new _Clientes();

      try {
         return this.clienteMapper.retornaClientePorIdcliente(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaClientePorIdcliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarClientePorNumDocumento(_Clientes cod_cliente) {
      Integer update = 0;

      try {
         return this.clienteMapper.actualizarClientePorNumDocumento(cod_cliente);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarClientePorNumDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
