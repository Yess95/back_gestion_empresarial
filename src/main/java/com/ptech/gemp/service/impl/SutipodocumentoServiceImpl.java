package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Sutipodocumento;
import com.ptech.gemp.mappers.SutipodocumentoMapper;
import com.ptech.gemp.service.SutipodocumentoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("sutipodocumentoService")
public class SutipodocumentoServiceImpl implements SutipodocumentoService {
   @Resource(
      name = "sutipodocumentoMapper"
   )
   SutipodocumentoMapper sutipodocumentoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<Sutipodocumento> retornaSutipodocumentoPorEstado(Sutipodocumento sutipodocumento) {
      new ArrayList();

      try {
         return this.sutipodocumentoMapper.retornaSutipodocumentoPorEstado(sutipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaSutipodocumentoPorEstado. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<Sutipodocumento> comboSutipodocumentoidentidad() {
      new ArrayList();

      try {
         return this.sutipodocumentoMapper.comboSutipodocumentoidentidad();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " comboSutipodocumentoidentidad. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public Integer insertarSutipodocumento(Sutipodocumento sutipodocumento) {
      Integer insertar = 0;

      try {
         return this.sutipodocumentoMapper.insertarSuTipoDocumento(sutipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarSutipodocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarSutipodocumento(Sutipodocumento sutipodocumento) {
      Integer update = 0;

      try {
         return this.sutipodocumentoMapper.actualizarSuTipoDocumento(sutipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarSutipodocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarSutipodocumento(Sutipodocumento sutipodocumento) {
      Integer delete = 0;

      try {
         return this.sutipodocumentoMapper.eliminarSuTipoDocumento(sutipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarSutipodocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer verificarSutipodocumento(Sutipodocumento sutipodocumento) {
      Integer auxiliar = 0;

      try {
         return this.sutipodocumentoMapper.verificarCodSunat(sutipodocumento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " verificarSutipodocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
