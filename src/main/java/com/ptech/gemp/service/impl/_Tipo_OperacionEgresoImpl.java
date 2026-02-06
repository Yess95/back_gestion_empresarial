package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._TipoOperacionEgreso;
import com.ptech.gemp.mappers.TipoOperacionEgresoMapper;
import com.ptech.gemp.service._Tipo_OperacionEgresoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("tipoOperacionEgresoService")
public class _Tipo_OperacionEgresoImpl implements _Tipo_OperacionEgresoService {
   @Resource(
      name = "tipoOperacionEgresoMapper"
   )
   TipoOperacionEgresoMapper tipoOperacionEgresoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_TipoOperacionEgreso> retornaTipoOperacionEgreso(_TipoOperacionEgreso tipoOpeEgreso) {
      new ArrayList();

      try {
         return this.tipoOperacionEgresoMapper.retornaTipoOperacionEgreso(tipoOpeEgreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipoOperacionEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaTipoOperacionEgreso(_TipoOperacionEgreso tipoOpeEgreso) {
      Integer insert = 0;

      try {
         return this.tipoOperacionEgresoMapper.insertarTipoOperacionEgreso(tipoOpeEgreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaTipoOperacionEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarTipoOperacionEgreso(_TipoOperacionEgreso tipoOpeEgreso) {
      Integer delete = 0;

      try {
         return this.tipoOperacionEgresoMapper.eliminarTipoOperacionEgreso(tipoOpeEgreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarTipoOperacionEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarTipoOperacionEgreso(_TipoOperacionEgreso tipoOpeEgreso) {
      Integer update = 0;

      try {
         return this.tipoOperacionEgresoMapper.actualizarTipoOperacionEgreso(tipoOpeEgreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarTipoOperacionEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
