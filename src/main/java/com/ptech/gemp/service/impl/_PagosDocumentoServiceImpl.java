package com.ptech.gemp.service.impl;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.domain.__Pagos_documento;
import com.ptech.gemp.mappers.PagosDocumentoMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service._PagosDocumentoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("_pagosDocumentoService")
public class _PagosDocumentoServiceImpl implements _PagosDocumentoService {
   @Resource(
      name = "pagosDocumentoMapper"
   )
   PagosDocumentoMapper pagosDocumentoMapper;
   @Autowired
   PeriodoMesService periodomesService;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer registrarPagoDocumento(__DocumentoGemp documento) {
      Integer auxiliar = 0;

      try {
         for (__Pagos_documento pago : documento.getLsPagos()) {
            pago.setId_documento(documento.getId_documento());
            pago.setMoneda(documento.getCod_moneda());
            auxiliar = this.pagosDocumentoMapper.registrarPago(pago);
         }

         return auxiliar;
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " registrarPagoDocumento. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public List<Double[]> listarPagosPorDocumento_FM(List<__Pagos_documento> ls_pago_documento, String periodo_anno, Double tipo_cambio) {
      new ArrayList();
      Double[] mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] mesamesPas = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      List<Double[]> lsmesames = new ArrayList<>();
      DecimalFormat df2 = new DecimalFormat("#.##");
      DecimalFormatSymbols dfs = new DecimalFormatSymbols();
      dfs.setDecimalSeparator('.');
      df2.setDecimalFormatSymbols(dfs);

      try {
         List<PeriodoMes> lsmeses = this.periodomesService.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         SimpleDateFormat dateFormatYEAR = new SimpleDateFormat("yyyy");

         for (int i = 0; i < lsmeses.size(); i++) {
            Double total_por_mes = 0.0;
            Double total_por_mes_ante = 0.0;

            for (__Pagos_documento pago : ls_pago_documento) {
               Date fecha_pago_aux = new Date(pago.getFecha_pago().getTime());
               String ano_pago = dateFormatYEAR.format(fecha_pago_aux);
               if (ano_pago.equals(periodo_anno)) {
                  Date fecha_pago = new Date(pago.getFecha_pago().getTime());
                  Integer mes_pago = Integer.parseInt(dateFormat.format(fecha_pago));
                  if (mes_pago == Integer.parseInt(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                     if (pago.getMoneda().equals("PEN")) {
                        total_por_mes = total_por_mes + pago.getMonto_pagado();
                     } else {
                        Double monto_dol_a_soles = 0.0;
                        if (tipo_cambio != null && tipo_cambio > 0.0) {
                           monto_dol_a_soles = pago.getMonto_pagado() * tipo_cambio;
                           monto_dol_a_soles = Double.parseDouble(df2.format(monto_dol_a_soles));
                        }

                        total_por_mes = total_por_mes + monto_dol_a_soles;
                     }
                  }
               } else {
                  Date fecha_pago = new Date(pago.getFecha_pago().getTime());
                  Integer mes_pago = Integer.parseInt(dateFormat.format(fecha_pago));
                  if (mes_pago == Integer.parseInt(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                     if (pago.getMoneda().equals("PEN")) {
                        total_por_mes_ante = total_por_mes_ante + pago.getMonto_pagado();
                     } else {
                        Double monto_dol_a_soles = 0.0;
                        if (tipo_cambio != null && tipo_cambio > 0.0) {
                           monto_dol_a_soles = pago.getMonto_pagado() * tipo_cambio;
                           monto_dol_a_soles = Double.parseDouble(df2.format(monto_dol_a_soles));
                        }

                        total_por_mes_ante = total_por_mes_ante + monto_dol_a_soles;
                     }
                  }
               }
            }

            mesames[i] = total_por_mes;
            mesamesPas[i] = total_por_mes_ante;
         }

         lsmesames.add(mesames);
         lsmesames.add(mesamesPas);
         return lsmesames;
      } catch (Exception var22) {
         LOG.error(this.getClass().getSimpleName() + " listarPagosPorDocumento_FM. ERROR : " + var22.getMessage());
         throw var22;
      }
   }

   @Override
   public Double retornaTotalPagosSemanal(__Pagos_documento pago_documento) {
      Double total_pagos_semtosem = 0.0;
      new ArrayList();
      Double total_pago = 0.0;

      try {
         for (__Pagos_documento pago : this.pagosDocumentoMapper.listarPagosPorDocumento(pago_documento)) {
            total_pago = total_pago + pago.getMonto_pagado();
         }

         return total_pago;
      } catch (Exception var7) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalPagosSemanal. ERROR : " + var7.getMessage());
         throw var7;
      }
   }
}
