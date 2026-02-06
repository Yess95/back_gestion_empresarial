package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._TipoDocumento;
import com.ptech.gemp.mappers.TipoDocumentoMapper;
import com.ptech.gemp.service._TipoDocumentoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("TipoDocumentoService")
public class _TipoDocumentoServiceImpl implements _TipoDocumentoService {
   @Resource(
      name = "tipoDocumentoMapper"
   )
   TipoDocumentoMapper tipoDocumentoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_TipoDocumento> listarTipoDocumento(_TipoDocumento tipodocumento) {
      new ArrayList();

      try {
         return this.tipoDocumentoMapper.listarTipoDocumento(tipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarTipoDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertTipoDocumento(_TipoDocumento tipo) {
      Integer auxiliar = 0;

      try {
         tipo.setEstado(1);
         return this.tipoDocumentoMapper.insertTipoDocumento(tipo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertTipoDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarTipoDocumento(_TipoDocumento tipo) {
      Integer update = 0;

      try {
         return this.tipoDocumentoMapper.actualizarTipoDocumento(tipo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarTipoDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarTipoDocumento(_TipoDocumento tipo) {
      Integer delete = 0;

      try {
         return this.tipoDocumentoMapper.eliminarTipoDocumento(tipo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarTipoDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
