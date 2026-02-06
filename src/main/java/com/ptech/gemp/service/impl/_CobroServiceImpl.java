package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Cobro;
import com.ptech.gemp.domain._TipoCobro;
import com.ptech.gemp.mappers.TipoCobroMapper;
import com.ptech.gemp.service._CobroService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("cobroService")
public class _CobroServiceImpl implements _CobroService {
   @Resource(
      name = "tipoCobroMapper"
   )
   TipoCobroMapper tipoCobroMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_TipoCobro> retornaTipoCobro(_TipoCobro tipocobro) {
      new ArrayList();

      try {
         return this.tipoCobroMapper.retornaTipoCobro(tipocobro);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipoCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cobro> retornaCobro(_Cobro cobro) {
      new ArrayList();

      try {
         return this.tipoCobroMapper.retornaCobro(cobro);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaTipoCobro(_TipoCobro tipo) {
      Integer auxiliar = 0;

      try {
         return this.tipoCobroMapper.insertartipo_cobro(tipo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaTipoCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertarTipoCobro(_TipoCobro tipocobro) {
      Integer auxiliar = 0;

      try {
         return this.tipoCobroMapper.insertartipo_cobro(tipocobro);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarTipoCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarTipoCobro(_TipoCobro id_tipo_cobro) {
      Integer update = 0;

      try {
         return this.tipoCobroMapper.actualizarTipoCobro(id_tipo_cobro);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarTipoCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarTipoCobro(_TipoCobro id_tipo_cobro) {
      Integer delete = 0;

      try {
         return this.tipoCobroMapper.eliminarTipoCobro(id_tipo_cobro);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarTipoCobro. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
