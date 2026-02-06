package com.ptech.gemp.service.impl;

import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Periodo;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.domain.__Pagos_documento;
import com.ptech.gemp.mappers.DocumentoGempMapper;
import com.ptech.gemp.mappers.DocumentoMapper;
import com.ptech.gemp.mappers.PagosDocumentoMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service._PagosDocumentoService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("documentoServiceGemp")
public class __DocumentoServiceImplGemp implements __DocumentoServiceGemp {
   @Resource(
      name = "documentoMapper"
   )
   DocumentoMapper documentoMapper;
   @Autowired
   PeriodoMesService periodomes;
   @Autowired
   DocumentoGempMapper documentoGempMapper;
   @Resource(
      name = "pagosDocumentoMapper"
   )
   PagosDocumentoMapper pagosDocumentoMapper;
   @Autowired
   _PagosDocumentoService pagosDocumentoService;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarDocumento(__DocumentoGemp documento) {
      Integer auxiliar = 0;

      try {
         return this.documentoMapper.insertarDocumento(documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public __DocumentoGemp retornaDocumentoId(__DocumentoGemp documento) {
      return new __DocumentoGemp();
   }

   @Override
   public Boolean evualarDocumentoCancelado(__DocumentoGemp documento) {
      Boolean cancelado = false;
      Double total_documento = 0.0;
      Double monto_cancelado = 0.0;
      Double monto_pendiente = 0.0;

      try {
         if (documento.getCod_moneda().equals("USD")) {
            total_documento = documento.getTotal_dolares();
         } else if (documento.getCod_moneda().equals("PEN")) {
            total_documento = documento.getTotal_soles();
         }

         monto_cancelado = documento.getTotal_pagado();
         if (total_documento != null && monto_cancelado != null) {
            monto_pendiente = total_documento - monto_cancelado;
            if (monto_pendiente > 0.0) {
               cancelado = false;
            } else {
               cancelado = true;
            }
         }

         return cancelado;
      } catch (Exception var7) {
         LOG.error(this.getClass().getSimpleName() + " evualarDocumentoCancelado. ERROR : " + var7.getMessage());
         throw var7;
      }
   }

   @Override
   public List<__DocumentoGemp> listarDocumentoPorIdCliente(__DocumentoGemp doc) {
      new ArrayList();

      try {
         return this.documentoGempMapper.listarDocumentoPorIdCliente(doc);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarDocumentoPorIdCliente. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarDocumento(__DocumentoGemp documento) {
      Integer update = 0;
      Integer pago_nuevo = 0;
      Integer pago_update = 0;
      __Pagos_documento pago_documento = new __Pagos_documento();

      try {
         update = this.documentoMapper.actualizarDocumento(documento);
         pago_documento.setId_documento(documento.getId_documento());
         this.pagosDocumentoMapper.eliminarPagosDocumentoAll(pago_documento);

         for (__Pagos_documento pago : documento.getLsPagos()) {
            pago.setId_documento(documento.getId_documento());
            pago.setMoneda(documento.getCod_moneda());
            pago.setId_documento(documento.getId_documento());
            pago_nuevo = this.pagosDocumentoMapper.registrarPago(pago);
         }

         return update;
      } catch (Exception var8) {
         LOG.error(this.getClass().getSimpleName() + " actualizarDocumento. ERROR : " + var8.getMessage());
         throw var8;
      }
   }

   @Override
   public Integer eliminarDocumento(__DocumentoGemp id_documento) {
      Integer delete = 0;

      try {
         return this.documentoMapper.eliminarDocumento(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarDocumento. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Double[] retornaDocumentoPorIdCentroCostoIngreso(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      new SimpleDateFormat("MM");
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCostoIngreso(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto2Ingreso(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto3Ingreso(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto4Ingreso(id_documento);
         }

         return this.calcularTotalesPorMes(lsdocumentoGemp, "INGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorIdCentroCostoIngreso. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public Double[] retornaDocumentoPorIdCentroCostoEgreso(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      new SimpleDateFormat("MM");
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCostoEgreso(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto2Egreso(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto3Egreso(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoPorIdCentroCosto4Egreso(id_documento);
         }

         return this.calcularTotalesPorMes(lsdocumentoGemp, "EGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorIdCentroCostoEgreso. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   public Double[] calcularTotalesPorMes(List<__DocumentoGemp> lsdocumentoGemp, String tipo_operacion, String periodo_ano) {
      Double[] mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
      SimpleDateFormat dateFormatYEAR = new SimpleDateFormat("yyyy");

      try {
         for (__DocumentoGemp doc : lsdocumentoGemp) {
            List<Double[]> mesames_doc = null;
            Double[] mesames_presente = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
            Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
            Double total_pagado = 0.0;
            Double total_pagado_pasado = 0.0;
            if (doc.getLspagos_documentos() != null && doc.getLspagos_documentos().size() > 0) {
               mesames_doc = this.pagosDocumentoService.listarPagosPorDocumento_FM(doc.getLspagos_documentos(), periodo_ano, doc.getTipo_cambio());
               mesames_presente = mesames_doc.get(0);
               Double[] mesames_pasado = mesames_doc.get(1);

               for (Double d : mesames_presente) {
                  total_pagado = total_pagado + d;
               }

               for (Double d : mesames_pasado) {
                  total_pagado_pasado = total_pagado_pasado + d;
               }
            }

            Timestamp fecha_EstimadaCobro = null;
            if (tipo_operacion.equals("INGRESO")) {
               if (doc.getIngreso().getFecha_estimada_cobro() != null) {
                  fecha_EstimadaCobro = doc.getIngreso().getFecha_estimada_cobro();
               }
            } else if (doc.getEgreso().getFecha_estimada_cobro() != null) {
               fecha_EstimadaCobro = doc.getEgreso().getFecha_estimada_cobro();
            }

            if (fecha_EstimadaCobro != null) {
               Date fecha_pago_aux = new Date(fecha_EstimadaCobro.getTime());
               String ano_pago = dateFormatYEAR.format(fecha_pago_aux);
               if (ano_pago.equals(periodo_ano)) {
                  Date fecha_cobro = new Date(fecha_EstimadaCobro.getTime());
                  Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_cobro));
                  Double monto_faltante = doc.getTotal_soles() - total_pagado - total_pagado_pasado;
                  mesames_presente[mes_cobro - 1] = mesames_presente[mes_cobro - 1] + monto_faltante;
               }

               for (int i = 0; i < 12; i++) {
                  mesames[i] = mesames[i] + mesames_presente[i];
               }
            } else {
               for (int i = 0; i < 12; i++) {
                  mesames[i] = mesames[i] + mesames_presente[i];
               }
            }
         }

         return mesames;
      } catch (Exception var20) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesPorMes. ERROR : " + var20.getMessage());
         throw var20;
      }
   }

   @Override
   public Double[] retornaDocumentoFlujoInversionIngresos(__DocumentoGemp id_documento) {
      new ArrayList();
      new SimpleDateFormat("MM");
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<__DocumentoGemp> lsdocumentoGemp = this.documentoGempMapper.listarCentroCostosFlujodeInversionIngresos(id_documento);
         return this.calcularTotalesPorMes(lsdocumentoGemp, "INGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoInversionIngresos. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public Double[] retornaDocumentoFlujoInversionEgresos(__DocumentoGemp id_documento) {
      new ArrayList();
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<__DocumentoGemp> lsdocumentoGemp = this.documentoGempMapper.listarCentroCostosFlujodeInversionEgresos(id_documento);
         return this.calcularTotalesPorMes(lsdocumentoGemp, "EGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoInversionEgresos. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Double[] retornaDocumentoFlujoFinancieroIngresos(__DocumentoGemp id_documento) {
      new ArrayList();
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<__DocumentoGemp> lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoFlujoFinancieroIngresos(id_documento);
         return this.calcularTotalesPorMes(lsdocumentoGemp, "INGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoFinancieroIngresos. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public List<__DocumentoGemp> retornaDocumentoFlujoFinancieroIngresosSemanal(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.retornaDocumentoFlujoFinancieroIngresosSemanal(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoFinancieroIngresosSemanal. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Double[] retornaDocumentoFlujoFinancieroEgreso(__DocumentoGemp id_documento) {
      new ArrayList();
      Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<__DocumentoGemp> lsdocumentoGemp = this.documentoGempMapper.retornaDocumentoFlujoFinancieroEgreso(id_documento);
         return this.calcularTotalesPorMes(lsdocumentoGemp, "EGRESO", id_documento.getPeriodo_anno());
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoFinancieroEgreso. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public List<__DocumentoGemp> retornaDocumentoFlujoFinancieroEgresoSemanal(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.retornaDocumentoFlujoFinancieroEgresoSemanal(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoFinancieroEgresoSemanal. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.retornaDocumentoFlujoOperativoSemanalEgres(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoOperativoSemanalEgres. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanalEgres2(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.retornaDocumentoFlujoOperativoSemanalEgres2(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoOperativoSemanalEgres2. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<__DocumentoGemp> retornaDocumentoFlujoOperativoSemanal(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.retornaDocumentoFlujoOperativoSemanal(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoFlujoOperativoSemanal. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<__DocumentoGemp> listarCentroCostosFlujodeInversionEgresosxCuenta(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.listarCentroCostosFlujodeInversionEgresosxCuenta(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosFlujodeInversionEgresosxCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<__DocumentoGemp> listarCentroCostosFlujodeInversionIngresosxCuenta(__DocumentoGemp id_documento) {
      new ArrayList();

      try {
         return this.documentoGempMapper.listarCentroCostosFlujodeInversionIngresosxCuenta(id_documento);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosFlujodeInversionIngresosxCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Double[] retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      Double[] tota_mesasmes = new Double[12];
      new ArrayList();

      try {
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel1VN(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel2VN(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel3VN(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel4VN(id_documento);
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         Double[] mesames = new Double[12];

         for (int i = 0; i < lsmeses.size(); i++) {
            Double total_por_mes = 0.0;

            for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
               Date fecha_estimada_cobro = new Date(doc_gemp.getFecha_documento().getTime());
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobro));
               if (mes_cobro == Integer.parseInt(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                  total_por_mes = total_por_mes + doc_gemp.getSubtotal_soles();
               }
            }

            mesames[i] = total_por_mes;
         }

         return mesames;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorIdCentroCostoUtilidadBrutaVN. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public Double[] retornaDocumentoPorCuentaYCentroCostoEgreso(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      Double[] tota_mesasmes = new Double[12];

      try {
         new ArrayList();
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel1Egreso(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel2Egreso(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel3Egreso(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel4Egreso(id_documento);
         }

         List<PeriodoMes> e = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         Double[] mesames = new Double[12];

         for (int i = 0; i < e.size(); i++) {
            Double total_por_mes = 0.0;

            for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
               Date fecha_estimada_cobro = new Date(doc_gemp.getFecha_documento().getTime());
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobro));
               if (mes_cobro == Integer.parseInt(((PeriodoMes)e.get(i)).getCod_pdo_mes())) {
                  total_por_mes = total_por_mes + doc_gemp.getSubtotal_soles();
               }
            }

            mesames[i] = total_por_mes;
         }

         return mesames;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorCuentaYCentroCostoEgreso. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public Double[] retornaDocumentoPorCuentaYCentroCostoIngreso(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      Double[] tota_mesasmes = new Double[12];

      try {
         new ArrayList();
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel1Ingreso(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel2Ingreso(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel3Ingreso(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCuentaYCentroCostoNivel4Ingreso(id_documento);
         }

         List<PeriodoMes> e = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         Double[] mesames = new Double[12];

         for (int i = 0; i < e.size(); i++) {
            Double total_por_mes = 0.0;

            for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
               Date fecha_estimada_cobro = new Date(doc_gemp.getFecha_documento().getTime());
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobro));
               if (mes_cobro == Integer.parseInt(((PeriodoMes)e.get(i)).getCod_pdo_mes())) {
                  total_por_mes = total_por_mes + doc_gemp.getSubtotal_soles();
               }
            }

            mesames[i] = total_por_mes;
         }

         return mesames;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorCuentaYCentroCostoIngreso. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public Double retornaTotalPagosDocumentoSemanal(List<__DocumentoGemp> lsdocumentoGemp, __DocumentoGemp documento, String tipo_operacion) {
      Double monto_total_porcc = 0.0;
      DecimalFormat df2 = new DecimalFormat("#.##");
      DecimalFormatSymbols dfs = new DecimalFormatSymbols();
      dfs.setDecimalSeparator('.');
      df2.setDecimalFormatSymbols(dfs);
      SimpleDateFormat dateFormatYEAR = new SimpleDateFormat("yyyy");

      try {
         for (__DocumentoGemp doc : lsdocumentoGemp) {
            Double total_pagos_semtosem = 0.0;
            if (doc.getLspagos_documentos() != null && doc.getLspagos_documentos().size() > 0) {
               for (__Pagos_documento pago : doc.getLspagos_documentos()) {
                  Date fecha_pago_aux = new Date(pago.getFecha_pago().getTime());
                  String ano_pago = dateFormatYEAR.format(fecha_pago_aux);
                  String ano_actual = dateFormatYEAR.format(documento.getFechaSemanaIni());
                  if (ano_pago.equals(ano_actual)) {
                     if (pago.getFecha_pago().after(documento.getFechaSemanaIni()) && pago.getFecha_pago().before(documento.getFechaSemanaFin())
                        || pago.getFecha_pago().compareTo(documento.getFechaSemanaIni()) == 0) {
                        if (pago.getMoneda().equals("PEN")) {
                           total_pagos_semtosem = total_pagos_semtosem + pago.getMonto_pagado();
                        } else {
                           Double monto_dol_a_soles = 0.0;
                           if (doc.getTipo_cambio() != null && doc.getTipo_cambio() > 0.0) {
                              monto_dol_a_soles = pago.getMonto_pagado() * doc.getTipo_cambio();
                              monto_dol_a_soles = Double.parseDouble(df2.format(monto_dol_a_soles));
                           }

                           total_pagos_semtosem = total_pagos_semtosem + monto_dol_a_soles;
                        }
                     }
                  } else if (pago.getMoneda().equals("PEN")) {
                     total_pagos_semtosem = total_pagos_semtosem - pago.getMonto_pagado();
                  } else {
                     Double monto_dol_a_soles = 0.0;
                     if (doc.getTipo_cambio() != null && doc.getTipo_cambio() > 0.0) {
                        monto_dol_a_soles = pago.getMonto_pagado() * doc.getTipo_cambio();
                        monto_dol_a_soles = Double.parseDouble(df2.format(monto_dol_a_soles));
                     }

                     total_pagos_semtosem = total_pagos_semtosem - monto_dol_a_soles;
                  }
               }
            }

            Timestamp fecha_estimada_cobro = null;
            if (tipo_operacion.equals("INGRESO")) {
               if (doc.getIngreso().getFecha_estimada_cobro() != null) {
                  fecha_estimada_cobro = doc.getIngreso().getFecha_estimada_cobro();
               }
            } else if (doc.getEgreso().getFecha_estimada_cobro() != null) {
               fecha_estimada_cobro = doc.getEgreso().getFecha_estimada_cobro();
            }

            if (fecha_estimada_cobro != null
               && (
                  fecha_estimada_cobro.after(documento.getFechaSemanaIni()) && fecha_estimada_cobro.before(documento.getFechaSemanaFin())
                     || fecha_estimada_cobro.compareTo(documento.getFechaSemanaIni()) == 0
               )) {
               __Pagos_documento pago_documento = new __Pagos_documento();
               pago_documento.setId_documento(doc.getId_documento());
               pago_documento.setFechaFiltroPrimeraSem(documento.getFechaFiltroPrimeraSem());
               pago_documento.setFechaFiltroUltimaSem(documento.getFechaFiltroUltimaSem());
               Double total_pagos_en_ano = this.pagosDocumentoMapper.retornaSumaPorDocumento(pago_documento);
               Double total_restante = 0.0;
               if (doc.getCod_moneda().equals("PEN")) {
                  total_restante = doc.getTotal_soles() - total_pagos_en_ano;
               } else {
                  Double monto_dol_a_soles = 0.0;
                  if (doc.getTipo_cambio() != null && doc.getTipo_cambio() > 0.0) {
                     Double conversion = total_pagos_en_ano * doc.getTipo_cambio();
                     monto_dol_a_soles = Double.parseDouble(df2.format(conversion));
                  }

                  total_restante = monto_dol_a_soles - total_pagos_en_ano;
               }

               total_pagos_semtosem = total_pagos_semtosem + total_restante;
            }

            monto_total_porcc = monto_total_porcc + total_pagos_semtosem;
         }

         return monto_total_porcc;
      } catch (Exception var17) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalPagosDocumentoSemanal. ERROR : " + var17.getMessage());
         throw var17;
      }
   }

   @Override
   public Double[] retornaDocumentoPorIdCentroCostoUtilidadBrutaVNPorcentaje(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      Double[] tota_mesasmes = new Double[12];
      new ArrayList();

      try {
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel1VN(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel2VN(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel3VN(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.retornaDocPorCentroCostoNivel4VN(id_documento);
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         Double[] mesames = new Double[12];

         for (int i = 0; i < lsmeses.size(); i++) {
            Double total_por_mes = 0.0;

            for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
               Date fecha_estimada_cobro = new Date(doc_gemp.getFecha_documento().getTime());
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobro));
               if (mes_cobro == Integer.parseInt(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                  total_por_mes = total_por_mes + doc_gemp.getSubtotal_soles();
               }
            }

            mesames[i] = total_por_mes;
         }

         return mesames;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorIdCentroCostoUtilidadBrutaVNPorcentaje. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public Double[] retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
      List<__DocumentoGemp> lsdocumentoGemp, List<String> ls_lunes, List<String> ls_lunes_prox, Periodo periodo, String anio
   ) throws Exception {
      Double[] totalxSem = new Double[ls_lunes.size()];
      new SimpleDateFormat("yyyy-MM-dd");
      SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
      DecimalFormat df2 = new DecimalFormat("#.##");
      DecimalFormatSymbols dfs = new DecimalFormatSymbols();
      dfs.setDecimalSeparator('.');
      df2.setDecimalFormatSymbols(dfs);
      SimpleDateFormat dateFormatYEAR = new SimpleDateFormat("yyyy");

      try {
         for (int k = 0; k < totalxSem.length; k++) {
            totalxSem[k] = 0.0;
         }

         for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
            if (doc_gemp.getLspagos_documentos() != null && doc_gemp.getLspagos_documentos().size() > 0) {
               for (__Pagos_documento pago_doc : doc_gemp.getLspagos_documentos()) {
                  Date fecha_pago_aux = new Date(pago_doc.getFecha_pago().getTime());
                  String ano_pago = dateFormatYEAR.format(fecha_pago_aux);
                  Integer mes_pago = Integer.parseInt(dateFormat.format(pago_doc.getFecha_pago()));

                  for (int j = 0; j < ls_lunes.size(); j++) {
                     Double sumaTotSem = 0.0;
                     if (ano_pago.equals(anio)) {
                        if (mes_pago == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes.get(j))))
                           || ls_lunes_prox != null
                              && ls_lunes_prox.size() > 0
                              && mes_pago == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes_prox.get(0))))) {
                           if (j == ls_lunes.size() - 1) {
                              if (periodo.getMes().equals("12")) {
                                 if ((
                                       pago_doc.getFecha_pago().compareTo(formatter.parse(ls_lunes.get(j))) == 0
                                          || pago_doc.getFecha_pago().after(formatter.parse(ls_lunes.get(j)))
                                    )
                                    && (
                                       pago_doc.getFecha_pago().compareTo(periodo.getFechaFiltroUltimaSem()) == 0
                                          || pago_doc.getFecha_pago().before(periodo.getFechaFiltroUltimaSem())
                                    )) {
                                    if (pago_doc.getMoneda().equals("PEN")) {
                                       sumaTotSem = pago_doc.getMonto_pagado();
                                    } else {
                                       Double monto_dol_a_soles = 0.0;
                                       if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                          sumaTotSem = pago_doc.getMonto_pagado() * doc_gemp.getTipo_cambio();
                                          monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                       }

                                       sumaTotSem = monto_dol_a_soles;
                                    }

                                    totalxSem[j] = totalxSem[j] + sumaTotSem;
                                 }
                              } else if ((
                                    pago_doc.getFecha_pago().compareTo(formatter.parse(ls_lunes.get(j))) == 0
                                       || pago_doc.getFecha_pago().after(formatter.parse(ls_lunes.get(j)))
                                 )
                                 && pago_doc.getFecha_pago().before(formatter.parse(ls_lunes_prox.get(0)))) {
                                 if (pago_doc.getMoneda().equals("PEN")) {
                                    sumaTotSem = pago_doc.getMonto_pagado();
                                 } else {
                                    Double monto_dol_a_soles = 0.0;
                                    if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                       sumaTotSem = pago_doc.getMonto_pagado() * doc_gemp.getTipo_cambio();
                                       monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                    }

                                    sumaTotSem = monto_dol_a_soles;
                                 }

                                 totalxSem[j] = totalxSem[j] + sumaTotSem;
                              }
                           } else if (pago_doc.getFecha_pago().compareTo(formatter.parse(ls_lunes.get(j))) == 0
                              || pago_doc.getFecha_pago().after(formatter.parse(ls_lunes.get(j)))
                                 && pago_doc.getFecha_pago().before(formatter.parse(ls_lunes.get(j + 1)))) {
                              if (pago_doc.getMoneda().equals("PEN")) {
                                 sumaTotSem = pago_doc.getMonto_pagado();
                              } else {
                                 Double monto_dol_a_soles = 0.0;
                                 if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                    sumaTotSem = pago_doc.getMonto_pagado() * doc_gemp.getTipo_cambio();
                                    monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                 }

                                 sumaTotSem = monto_dol_a_soles;
                              }

                              totalxSem[j] = totalxSem[j] + sumaTotSem;
                              break;
                           }
                        }
                     } else {
                        Date fecha_estimada_cobro = null;
                        if (periodo.getTipo_operacion().equals("INGRESO")) {
                           if (doc_gemp.getIngreso().getFecha_estimada_cobro() != null) {
                              fecha_estimada_cobro = new Date(doc_gemp.getIngreso().getFecha_estimada_cobro().getTime());
                           }
                        } else if (doc_gemp.getEgreso().getFecha_estimada_cobro() != null) {
                           fecha_estimada_cobro = new Date(doc_gemp.getEgreso().getFecha_estimada_cobro().getTime());
                        }

                        if (mes_pago == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes.get(j))))
                           || ls_lunes_prox != null
                              && ls_lunes_prox.size() > 0
                              && mes_pago == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes_prox.get(0))))) {
                           if (j == ls_lunes.size() - 1) {
                              if ((
                                    fecha_estimada_cobro.compareTo(formatter.parse(ls_lunes.get(j))) == 0
                                       || fecha_estimada_cobro.after(formatter.parse(ls_lunes.get(j)))
                                 )
                                 && fecha_estimada_cobro.before(formatter.parse(ls_lunes_prox.get(0)))) {
                                 if (pago_doc.getMoneda().equals("PEN")) {
                                    sumaTotSem = pago_doc.getMonto_pagado();
                                 } else {
                                    Double monto_dol_a_soles = 0.0;
                                    if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                       sumaTotSem = pago_doc.getMonto_pagado() * doc_gemp.getTipo_cambio();
                                       monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                    }

                                    sumaTotSem = monto_dol_a_soles;
                                 }

                                 totalxSem[j] = totalxSem[j] - sumaTotSem;
                              }
                           } else if ((
                                 fecha_estimada_cobro.compareTo(formatter.parse(ls_lunes.get(j))) == 0
                                    || fecha_estimada_cobro.after(formatter.parse(ls_lunes.get(j)))
                              )
                              && fecha_estimada_cobro.before(formatter.parse(ls_lunes.get(j + 1)))) {
                              if (pago_doc.getMoneda().equals("PEN")) {
                                 sumaTotSem = pago_doc.getMonto_pagado();
                              } else {
                                 Double monto_dol_a_soles = 0.0;
                                 if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                    sumaTotSem = pago_doc.getMonto_pagado() * doc_gemp.getTipo_cambio();
                                    monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                 }

                                 sumaTotSem = monto_dol_a_soles;
                              }

                              totalxSem[j] = totalxSem[j] - sumaTotSem;
                           }
                        }
                     }
                  }
               }
            }

            Date fecha_estimada_cobrox = null;
            if (periodo.getTipo_operacion().equals("INGRESO")) {
               if (doc_gemp.getIngreso().getFecha_estimada_cobro() != null) {
                  fecha_estimada_cobrox = new Date(doc_gemp.getIngreso().getFecha_estimada_cobro().getTime());
               }
            } else if (doc_gemp.getEgreso().getFecha_estimada_cobro() != null) {
               fecha_estimada_cobrox = new Date(doc_gemp.getEgreso().getFecha_estimada_cobro().getTime());
            }

            if (fecha_estimada_cobrox != null) {
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobrox));

               for (int jx = 0; jx < ls_lunes.size(); jx++) {
                  Double sumaTotSem = 0.0;
                  if (mes_cobro == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes.get(jx))))
                     || ls_lunes_prox != null
                        && ls_lunes_prox.size() > 0
                        && mes_cobro == Integer.parseInt(dateFormat.format(formatter.parse(ls_lunes_prox.get(0))))) {
                     if (jx == ls_lunes.size() - 1) {
                        if (periodo.getMes().equals("12")) {
                           if ((
                                 fecha_estimada_cobrox.compareTo(formatter.parse(ls_lunes.get(jx))) == 0
                                    || fecha_estimada_cobrox.after(formatter.parse(ls_lunes.get(jx)))
                              )
                              && (
                                 fecha_estimada_cobrox.compareTo((Date)periodo.getFechaFiltroUltimaSem()) == 0
                                    || fecha_estimada_cobrox.before(periodo.getFechaFiltroUltimaSem())
                              )) {
                              __Pagos_documento pd = new __Pagos_documento();
                              pd.setId_documento(doc_gemp.getId_documento());
                              pd.setFechaFiltroPrimeraSem(periodo.getFechaFiltroPrimeraSem());
                              pd.setFechaFiltroUltimaSem(periodo.getFechaFiltroUltimaSem());
                              Double total_pagos = this.pagosDocumentoMapper.retornaSumaPorDocumento(pd);
                              Double total_faltante = 0.0;
                              if (doc_gemp.getCod_moneda().equals("PEN")) {
                                 total_faltante = doc_gemp.getTotal_soles() - total_pagos;
                              } else {
                                 Double monto_dol_a_soles = 0.0;
                                 if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                    sumaTotSem = total_pagos * doc_gemp.getTipo_cambio();
                                    monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                                 }

                                 total_faltante = monto_dol_a_soles - total_pagos;
                              }

                              sumaTotSem = total_faltante;
                           }
                        } else if ((
                              fecha_estimada_cobrox.compareTo(formatter.parse(ls_lunes.get(jx))) == 0
                                 || fecha_estimada_cobrox.after(formatter.parse(ls_lunes.get(jx)))
                           )
                           && fecha_estimada_cobrox.before(formatter.parse(ls_lunes_prox.get(0)))) {
                           __Pagos_documento pd = new __Pagos_documento();
                           pd.setId_documento(doc_gemp.getId_documento());
                           pd.setFechaFiltroPrimeraSem(periodo.getFechaFiltroPrimeraSem());
                           pd.setFechaFiltroUltimaSem(periodo.getFechaFiltroUltimaSem());
                           Double total_pagos = this.pagosDocumentoMapper.retornaSumaPorDocumento(pd);
                           Double total_faltante = 0.0;
                           if (doc_gemp.getCod_moneda().equals("PEN")) {
                              total_faltante = doc_gemp.getTotal_soles() - total_pagos;
                           } else {
                              Double monto_dol_a_soles = 0.0;
                              if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                                 sumaTotSem = total_pagos * doc_gemp.getTipo_cambio();
                                 monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                              }

                              total_faltante = doc_gemp.getTotal_soles() - monto_dol_a_soles;
                           }

                           sumaTotSem = total_faltante;
                        }
                     } else if (fecha_estimada_cobrox.compareTo(formatter.parse(ls_lunes.get(jx))) == 0
                        || fecha_estimada_cobrox.after(formatter.parse(ls_lunes.get(jx)))
                           && fecha_estimada_cobrox.before(formatter.parse(ls_lunes.get(jx + 1)))) {
                        __Pagos_documento pd = new __Pagos_documento();
                        pd.setId_documento(doc_gemp.getId_documento());
                        pd.setFechaFiltroPrimeraSem(periodo.getFechaFiltroPrimeraSem());
                        pd.setFechaFiltroUltimaSem(periodo.getFechaFiltroUltimaSem());
                        Double total_pagos = this.pagosDocumentoMapper.retornaSumaPorDocumento(pd);
                        Double total_faltante = 0.0;
                        if (doc_gemp.getCod_moneda().equals("PEN")) {
                           total_faltante = doc_gemp.getTotal_soles() - total_pagos;
                        } else {
                           Double monto_dol_a_soles = 0.0;
                           if (doc_gemp.getTipo_cambio() != null && doc_gemp.getTipo_cambio() > 0.0) {
                              sumaTotSem = total_pagos * doc_gemp.getTipo_cambio();
                              monto_dol_a_soles = Double.parseDouble(df2.format(sumaTotSem));
                           }

                           total_faltante = monto_dol_a_soles - total_pagos;
                        }

                        sumaTotSem = total_faltante;
                     }

                     totalxSem[jx] = totalxSem[jx] + sumaTotSem;
                  }
               }
            }
         }

         return totalxSem;
      } catch (Exception var24) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero. ERROR : " + var24.getMessage());
         throw var24;
      }
   }

   @Override
   public Double[] retornaDocumentoPorIdCentroCostoCostoVentasServicios(__DocumentoGemp id_documento) {
      List<__DocumentoGemp> lsdocumentoGemp = new ArrayList<>();
      Double[] tota_mesasmes = new Double[12];
      new ArrayList();

      try {
         switch (id_documento.getCentro_costo_nivel()) {
            case 1:
               lsdocumentoGemp = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgresoAnio(id_documento);
               break;
            case 2:
               lsdocumentoGemp = this.documentoGempMapper.listarDocumentosporIdcentroCostos2EgresoAnio(id_documento);
               break;
            case 3:
               lsdocumentoGemp = this.documentoGempMapper.listarDocumentosporIdcentroCostos3EgresoAnio(id_documento);
               break;
            case 4:
               lsdocumentoGemp = this.documentoGempMapper.listarDocumentosporIdcentroCostos4EgresoAnio(id_documento);
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("MM");
         Double[] mesames = new Double[12];

         for (int i = 0; i < lsmeses.size(); i++) {
            Double total_por_mes = 0.0;

            for (__DocumentoGemp doc_gemp : lsdocumentoGemp) {
               Date fecha_estimada_cobro = new Date(doc_gemp.getFecha_documento().getTime());
               Integer mes_cobro = Integer.parseInt(dateFormat.format(fecha_estimada_cobro));
               if (mes_cobro == Integer.parseInt(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                  total_por_mes = total_por_mes + doc_gemp.getSubtotal_soles();
               }
            }

            mesames[i] = total_por_mes;
         }

         return mesames;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaDocumentoPorIdCentroCostoCostoVentasServicios. ERROR : " + var13.getMessage());
         throw var13;
      }
   }
}
