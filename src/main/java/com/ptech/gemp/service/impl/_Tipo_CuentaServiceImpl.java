package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._TipoCuenta;
import com.ptech.gemp.mappers.Tipo_CuentaMapper;
import com.ptech.gemp.service._Tipo_CuentaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("tipocuentaService")
public class _Tipo_CuentaServiceImpl implements _Tipo_CuentaService {
   @Resource(
      name = "tipocuentaMapper"
   )
   Tipo_CuentaMapper tipocuentaMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_TipoCuenta> comboTipoCuenta() {
      new ArrayList();

      try {
         return this.tipocuentaMapper.comboTipoCuenta();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " retornaPorcentajeVenta. ERROR : " + var3.getMessage());
         throw var3;
      }
   }
}
