package com.ptech.gemp.service.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.FechaPago;
import com.ptech.gemp.mappers.FechaPagoMapper;
import com.ptech.gemp.service.FechaPagoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("fechaPagoService")
public class FechaPagoServiceImpl implements FechaPagoService {
   @Resource(
      name = "fechaPagoMapper"
   )
   FechaPagoMapper fechaPagoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertar_fechaPago(FechaPago fecha) {
      new ArrayList();
      Integer auxiliar = 0;

      try {
         fecha.setEstado(0);
         auxiliar = this.fechaPagoMapper.actualizarEstado(fecha);
         fecha.setEstado(1);
         return this.fechaPagoMapper.insertar_fechaPago(fecha);
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " insertar_fechaPago. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Integer eliminarFechaPagoAll(FechaPago fecha) {
      Integer delete = 0;

      try {
         return this.fechaPagoMapper.eliminarFechaPagoAll(fecha);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarFechaPagoAll. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<FechaPago> listaFechaPago(FechaPago fecha) {
      new ArrayList();

      try {
         return this.fechaPagoMapper.listaFechaPagoPorOperacion(fecha);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaFechaPago. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public String retornaFechaEstimada(Integer id_operacion, String fecha_pago) throws Exception {
      FechaPago fecha = new FechaPago();
      int dias = 0;
      String diass = "";

      try {
         fecha.setId_operacion(id_operacion);
         fecha = this.fechaPagoMapper.retornaFechaEstimada(fecha);
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         Date fini = dateFormat.parse(fecha.getFecha_estimada().toString());
         Date fin = dateFormat.parse(fecha_pago);
         dias = (int)((fin.getTime() - fini.getTime()) / 86400000L);
         diass = Integer.toString(dias);
         if (dias > 0) {
            diass = "+" + dias;
         }

         return diass;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " retornaFechaEstimada. ERROR : " + var9.getMessage());
         throw var9;
      }
   }
}
