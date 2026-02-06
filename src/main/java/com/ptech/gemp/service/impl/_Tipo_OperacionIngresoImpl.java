package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._TipoOperacionIngreso;
import com.ptech.gemp.mappers.TipoOperacionIngresoMapper;
import com.ptech.gemp.service._Tipo_OperacionIngresoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("tipoOperacionIngresoService")
public class _Tipo_OperacionIngresoImpl implements _Tipo_OperacionIngresoService {
   @Resource(
      name = "tipoOperacionIngresoMapper"
   )
   TipoOperacionIngresoMapper tipoOperacionIngresoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_TipoOperacionIngreso> retornaTipoOperacionIngreso(_TipoOperacionIngreso tipoOpeIngreso) {
      new ArrayList();

      try {
         return this.tipoOperacionIngresoMapper.retornaTipoOperacionIngreso(tipoOpeIngreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipoOperacionEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaTipoOperacionIngreso(_TipoOperacionIngreso tipoOpeIngreso) {
      Integer insert = 0;

      try {
         return this.tipoOperacionIngresoMapper.insertarTipoOperacionIngreso(tipoOpeIngreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaTipoOperacionIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarTipoOperacionIngreso(_TipoOperacionIngreso tipoOpeIngreso) {
      Integer update = 0;

      try {
         return this.tipoOperacionIngresoMapper.actualizarTipoOperacionIngreso(tipoOpeIngreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarTipoOperacionIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarTipoOperacionIngreso(_TipoOperacionIngreso tipoOpeIngreso) {
      Integer delete = 0;

      try {
         return this.tipoOperacionIngresoMapper.eliminarTipoOperacionIngreso(tipoOpeIngreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarTipoOperacionIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
