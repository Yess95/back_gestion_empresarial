package com.ptech.gemp.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._TipoOperacionIngreso;
import com.ptech.gemp.mappers.IngresoMapper;
import com.ptech.gemp.service._IngresoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("ingresoService")
public class _IngresoServiceImpl implements _IngresoService {
   @Resource(
      name = "ingresoMapper"
   )
   IngresoMapper ingresoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarIngreso(_Ingreso ingreso) {
      Integer auxiliar = 0;

      try {
         return this.ingresoMapper.insertarIngreso(ingreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Ingreso> listarIngreso(_Ingreso ingreso) {
      new ArrayList();

      try {
         Integer indice = ingreso.getInd_pag();
         Integer cantidad = ingreso.getCan_pag();
         ingreso.setOffset(Integer.valueOf((indice - 1) * cantidad));
         ingreso.setLimit(cantidad);
         return this.ingresoMapper.listarIngresoPorCentroCosto(ingreso);
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " listarIngreso. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Integer actualizarIngreso(_Ingreso ingreso) {
      Integer auxiliar = 0;

      try {
         return this.ingresoMapper.actualizarIngreso(ingreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarEstadoIngreso(_Ingreso ingreso) {
      Integer auxiliar = 0;

      try {
         return this.ingresoMapper.actualizarEstadoIngreso(ingreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarEstadoIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarIngreso(_Ingreso ingreso) {
      Integer auxiliar = 0;

      try {
         return this.ingresoMapper.eliminarIngreso(ingreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer retornaTotalRegistrosIngresos(_Ingreso ingreso) {
      Integer total = 0;
      new _Ingreso();

      try {
         _Ingreso ingr = this.ingresoMapper.retornaTotalEgresosPorCC(ingreso);
         if (ingr != null) {
            total = ingr.getTotal_registros();
         }

         return total;
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalRegistrosIngresos. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public List<_Ingreso> listarIngresosPorCobrar(_Ingreso ingreso) {
      new ArrayList();

      try {
         List<_Ingreso> lsIngresos = this.ingresoMapper.listarIngresosPorCobrar(ingreso);

         for (_Ingreso i : lsIngresos) {
            int diferencia_dias = 0;
            if (i.getLsFechasEstimadas() != null && i.getLsFechasEstimadas().size() > 0) {
               Date primera_fecha_estimada = i.getLsFechasEstimadas().get(0).getFecha_estimada();
               if (i.getLsFechasEstimadas().size() > 1) {
                  i.setPrimera_fecha_programada(new Timestamp(primera_fecha_estimada.getTime()));
                  Date ultima_fecha_estimada = i.getFecha_estimada_cobro();
                  diferencia_dias = (int)((primera_fecha_estimada.getTime() - ultima_fecha_estimada.getTime()) / 86400000L);
               } else {
                  Date fecha_hoy = new Date();
                  if (primera_fecha_estimada != null) {
                     i.setPrimera_fecha_programada(new Timestamp(primera_fecha_estimada.getTime()));
                     i.setFecha_estimada_cobro(null);
                     diferencia_dias = (int)((primera_fecha_estimada.getTime() - fecha_hoy.getTime()) / 86400000L);
                     diferencia_dias++;
                  }
               }
            } else {
               diferencia_dias = 0;
            }

            i.setDias_pendientes(diferencia_dias);
         }

         return lsIngresos;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " listarIngresosPorCobrar. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Override
   public List<_TipoOperacionIngreso> retornaTipoOpeIngreso(_TipoOperacionIngreso ingreso) {
      new ArrayList();

      try {
         return this.ingresoMapper.retornaTipoOpeIngreso(ingreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipoOpeIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
