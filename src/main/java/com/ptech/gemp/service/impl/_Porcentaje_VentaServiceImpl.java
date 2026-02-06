package com.ptech.gemp.service.impl;

import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Porcentaje_Venta;
import com.ptech.gemp.mappers.PorcentajeVentaMapper;
import com.ptech.gemp.service._Porcentaje_VentaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("porcentajeVentaService")
public class _Porcentaje_VentaServiceImpl implements _Porcentaje_VentaService {
   @Resource(
      name = "porcentajeVentaMapper"
   )
   PorcentajeVentaMapper porcentajeVentaMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public _Porcentaje_Venta retornaPorcentajeVenta(_Porcentaje_Venta porcentajeV) {
      new _Porcentaje_Venta();

      try {
         return this.porcentajeVentaMapper.retornaPorcentajeVenta(porcentajeV);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaPorcentajeVenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertaPorcentajeVenta(_Porcentaje_Venta porcentajeV) {
      Integer insert = 0;

      try {
         return this.porcentajeVentaMapper.insertaPorcentajeVenta(porcentajeV);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertaPorcentajeVenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizaPorcentajeVenta(_Porcentaje_Venta porcentajeV) {
      Integer update = 0;

      try {
         return this.porcentajeVentaMapper.actualizaPorcentajeVenta(porcentajeV);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizaPorcentajeVenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
