package com.ptech.gemp.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._TipoOperacionEgreso;
import com.ptech.gemp.mappers.EgresoMapper;
import com.ptech.gemp.service._EgresoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("egresoService")
public class _EgresoServiceImpl implements _EgresoService {
   @Resource(
      name = "egresoMapper"
   )
   EgresoMapper egresoMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarEgreso(_Egreso egreso) {
      Integer auxiliar = 0;

      try {
         return this.egresoMapper.insertarEgreso(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarEgreso(_Egreso egreso) {
      Integer auxiliar = 0;

      try {
         return this.egresoMapper.eliminarEgreso(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Egreso> listarEgreso(_Egreso egreso) {
      new ArrayList();

      try {
         Integer indice = egreso.getInd_pag();
         Integer cantidad = egreso.getCan_pag();
         egreso.setOffset(Integer.valueOf((indice - 1) * cantidad));
         egreso.setLimit(cantidad);
         return this.egresoMapper.listarEgresoPorCentroCosto(egreso);
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " listarEgreso. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Integer retornaTotalRegistrosEgreso(_Egreso egreso) {
      Integer total = 0;
      new _Egreso();

      try {
         _Egreso egre = this.egresoMapper.retornaTotalEgresosPorCC(egreso);
         if (egre != null) {
            total = egre.getTotal_registros();
         }

         return total;
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalRegistrosEgreso. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public List<_Egreso> listarEgresosPorPagar(_Egreso egreso) {
      new ArrayList();

      try {
         List<_Egreso> lsEgresos = this.egresoMapper.listarEgresosPorPagar(egreso);

         for (_Egreso e : lsEgresos) {
            int diferencia_dias = 0;
            if (e.getLsFechasEstimadas() != null && e.getLsFechasEstimadas().size() > 0) {
               Date primera_fecha_estimada = e.getLsFechasEstimadas().get(0).getFecha_estimada();
               if (e.getLsFechasEstimadas().size() > 1) {
                  e.setPrimera_fecha_programada(new Timestamp(primera_fecha_estimada.getTime()));
                  Date ultima_fecha_estimada = e.getFecha_estimada_cobro();
                  diferencia_dias = (int)((primera_fecha_estimada.getTime() - ultima_fecha_estimada.getTime()) / 86400000L);
               } else {
                  Date fecha_hoy = new Date();
                  if (primera_fecha_estimada != null) {
                     diferencia_dias = (int)((primera_fecha_estimada.getTime() - fecha_hoy.getTime()) / 86400000L);
                     diferencia_dias++;
                  }
               }

               if (primera_fecha_estimada != null) {
                  e.setPrimera_fecha_programada(new Timestamp(primera_fecha_estimada.getTime()));
                  e.setFecha_estimada_cobro(null);
                  Date fecha_hoyx = new Date();
                  diferencia_dias = (int)((primera_fecha_estimada.getTime() - fecha_hoyx.getTime()) / 86400000L);
                  diferencia_dias++;
               }
            } else {
               diferencia_dias = 0;
            }

            e.setDias_pendientes(diferencia_dias);
         }

         return lsEgresos;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " listarEgresosPorPagar. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Override
   public Integer actualizarEstadoEgreso(_Egreso egreso) {
      Integer auxiliar = 0;

      try {
         return this.egresoMapper.actualizarEstadoEgreso(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarEstadoEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Egreso selecEgresoxId(_Egreso egreso) {
      new _Egreso();

      try {
         return this.egresoMapper.selecEgresoxId(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " selecEgresoxId. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarEgreso(_Egreso egreso) {
      Integer auxiliar = 0;

      try {
         return this.egresoMapper.actualizarEgreso(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_TipoOperacionEgreso> retornaTipoOpeEgreso(_TipoOperacionEgreso egreso) {
      new ArrayList();

      try {
         return this.egresoMapper.retornaTipoOpeEgreso(egreso);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaTipoOpeEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
