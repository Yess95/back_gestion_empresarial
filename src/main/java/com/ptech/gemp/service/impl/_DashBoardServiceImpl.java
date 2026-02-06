package com.ptech.gemp.service.impl;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.DashBoard;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain.Valores_Iniciales;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.mappers.CentroCostoMapper;
import com.ptech.gemp.mappers.DashBoardMapper;
import com.ptech.gemp.mappers.DocumentoGempMapper;
import com.ptech.gemp.mappers.Valores_inicialesMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.service._DashBoardService;
import com.ptech.gemp.utils.Constantes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service("dashboardService")
public class _DashBoardServiceImpl implements _DashBoardService {
   @Autowired
   DashBoardMapper dashboardMapper;
   @Autowired
   Valores_inicialesMapper valores_inicialesMapper;
   @Autowired
   PeriodoMesService periodomes;
   @Autowired
   DocumentoGempMapper documentoGempMapper;
   @Resource(
      name = "centroCostoMapper"
   )
   CentroCostoMapper centroCostoMapper;
   @Resource(
      name = "centroCostosService"
   )
   _Centro_CostoService centroCostosService;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public DashBoard retornaVentaClientexDocumento(_Clientes cod_cliente) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();
      List<_Clientes> listaLimpia = new ArrayList<>();
      Double contTotalClientes = 0.0;
      DashBoard dash = new DashBoard();

      try {
         dash.setLsnombres_cc(new ArrayList<>());
         dash.setLsporcentaje_acumulado(new ArrayList<>());
         dash.setLs_colores_rgba(new ArrayList<>());
         Map<Integer, _Clientes> maplstmp = new HashMap<>();

         for (_Clientes cli : this.dashboardMapper.retornaVentaClientexDocumento(cod_cliente)) {
            Double total_ventas_anio = 0.0;

            for (__DocumentoGemp cli_doc : cli.getDocumento()) {
               total_ventas_anio = total_ventas_anio + cli_doc.getTotal_soles();
            }

            cli.setTotal_ventas_anio(total_ventas_anio);
            if (maplstmp.size() == 0) {
               maplstmp.put(cli.getId_cliente(), cli);
            } else {
               for (Entry<Integer, _Clientes> map : maplstmp.entrySet()) {
                  if (map.getKey() == cli.getId_cliente()) {
                     cli.setTotal_ventas_anio(map.getValue().getTotal_ventas_anio() + cli.getTotal_ventas_anio());
                  }
               }

               maplstmp.put(cli.getId_cliente(), cli);
            }
         }

         for (_Clientes cli : this.dashboardMapper.retornaVentaClientexDocumentoCC2(cod_cliente)) {
            Double total_ventas_anio = 0.0;

            for (__DocumentoGemp cli_doc : cli.getDocumento()) {
               total_ventas_anio = total_ventas_anio + cli_doc.getTotal_soles();
            }

            cli.setTotal_ventas_anio(total_ventas_anio);
            if (maplstmp.size() == 0) {
               maplstmp.put(cli.getId_cliente(), cli);
            } else {
               for (Entry<Integer, _Clientes> mapx : maplstmp.entrySet()) {
                  if (mapx.getKey() == cli.getId_cliente()) {
                     cli.setTotal_ventas_anio(mapx.getValue().getTotal_ventas_anio() + cli.getTotal_ventas_anio());
                  }
               }

               maplstmp.put(cli.getId_cliente(), cli);
            }
         }

         for (_Clientes cli : this.dashboardMapper.retornaVentaClientexDocumentoCC3(cod_cliente)) {
            Double total_ventas_anio = 0.0;

            for (__DocumentoGemp cli_doc : cli.getDocumento()) {
               total_ventas_anio = total_ventas_anio + cli_doc.getTotal_soles();
            }

            cli.setTotal_ventas_anio(total_ventas_anio);
            if (maplstmp.size() == 0) {
               maplstmp.put(cli.getId_cliente(), cli);
            } else {
               for (Entry<Integer, _Clientes> mapxx : maplstmp.entrySet()) {
                  if (mapxx.getKey() == cli.getId_cliente()) {
                     cli.setTotal_ventas_anio(mapxx.getValue().getTotal_ventas_anio() + cli.getTotal_ventas_anio());
                  }
               }

               maplstmp.put(cli.getId_cliente(), cli);
            }
         }

         for (_Clientes cli : this.dashboardMapper.retornaVentaClientexDocumentoCC4(cod_cliente)) {
            Double total_ventas_anio = 0.0;

            for (__DocumentoGemp cli_doc : cli.getDocumento()) {
               total_ventas_anio = total_ventas_anio + cli_doc.getTotal_soles();
            }

            cli.setTotal_ventas_anio(total_ventas_anio);
            if (maplstmp.size() == 0) {
               maplstmp.put(cli.getId_cliente(), cli);
            } else {
               for (Entry<Integer, _Clientes> mapxxx : maplstmp.entrySet()) {
                  if (mapxxx.getKey() == cli.getId_cliente()) {
                     cli.setTotal_ventas_anio(mapxxx.getValue().getTotal_ventas_anio() + cli.getTotal_ventas_anio());
                  }
               }

               maplstmp.put(cli.getId_cliente(), cli);
            }
         }

         for (Entry<Integer, _Clientes> cta : maplstmp.entrySet()) {
            listaLimpia.add(cta.getValue());
            contTotalClientes = contTotalClientes + cta.getValue().getTotal_ventas_anio();
         }

         for (_Clientes cli : listaLimpia) {
            dash.getLsporcentaje_acumulado().add(cli.getTotal_ventas_anio() / contTotalClientes * 100.0);
            dash.getLsnombres_cc().add(cli.getRazon_social());
         }

         return this.setear_colores_rgba(dash);
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " retornaVentaClientexDocumento. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> retornaVentaDelAnio(_Company company) {
      _Centro_Costo ccostos = new _Centro_Costo();
      ccostos.setPeriodo_anno(company.getPeriodo_anno());
      ccostos.setId_empresa(company.getId_empresa());
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosCCT5(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.dashboardMapper.retornaVentaDelAnio(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.dashboardMapper.retornaVentaDelAnioCC2(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.dashboardMapper.retornaVentaDelAnioCC3(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.dashboardMapper.retornaVentaDelAnioCC4(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getTotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_gastos_mes(totMesaMes);
         }

         return lscentro_costo;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " retornaVentaDelAnio. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public DashBoard evolucionDeGastosOperativos(DashBoard dash) {
      _Centro_Costo ccostos = new _Centro_Costo();
      ccostos.setPeriodo_anno(dash.getPeriodo_anno());
      ccostos.setId_empresa(dash.getId_empresa());
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      DashBoard dashboard = new DashBoard();

      try {
         dashboard.setLsnombres_cc(new ArrayList<>());
         dashboard.setLsporcentaje_acumulado(new ArrayList<>());
         dashboard.setLs_colores_rgba(new ArrayList<>());
         dashboard.setLsTotal_gastos_mes(new ArrayList<>());
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);

         for (_Centro_Costo cc : this.centroCostoMapper.listarCentroCostosUtilidadOperativa(ccostos)) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosNIv1Gastos(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosNIv2Gastos(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosNIv3Gastos(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosNIv4Gastos(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getTotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_gastos_mes(totMesaMes);
            dashboard.getLsnombres_cc().add(cc.getNombre());
            dashboard.getLsTotal_gastos_mes().add(totMesaMes);
         }

         return this.setear_colores_rgba(dashboard);
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " evolucionDeGastosOperativos. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public DashBoard listarPorcentajeVentasNetas(DashBoard dashboard) {
      new ArrayList();
      new ArrayList();
      DashBoard dash = new DashBoard();

      try {
         dash.setLsnombres_cc(new ArrayList<>());
         dash.setLsporcentaje_acumulado(new ArrayList<>());
         dash.setLs_colores_rgba(new ArrayList<>());
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(dashboard.getId_empresa());
         cc.setPeriodo_anno(dashboard.getPeriodo_anno());
         List<_Centro_Costo> ls_cc_ventas_netas = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetasPorcentaje(cc);
         if (ls_cc_ventas_netas != null
            && ls_cc_ventas_netas.size() > 0
            && ((_Centro_Costo)ls_cc_ventas_netas.get(0)).getNombre() != null
            && ((_Centro_Costo)ls_cc_ventas_netas.get(0)).getNombre() != "") {
            Double[] total_meses = ((_Centro_Costo)ls_cc_ventas_netas.get(0)).getTotal_meses();
            Double tot = 0.0;

            for (int i = 0; i < total_meses.length; i++) {
               tot = tot + total_meses[i];
            }

            for (_Centro_Costo cc1 : ls_cc_ventas_netas) {
               new _Centro_Costo();
               Double resultado = 0.0;

               for (int i = 0; i < cc1.getTotal_mesames().length; i++) {
                  resultado = resultado + cc1.getTotal_mesames()[i];
               }

               Double acumulado = 0.0;
               if (tot > 0.0) {
                  acumulado = resultado / tot;
               }

               dash.getLsnombres_cc().add(cc1.getNombre());
               dash.getLsporcentaje_acumulado().add(acumulado);
            }

            dash = this.setear_colores_rgba(dash);
         }

         return dash;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarPorcentajeVentasNetas. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public DashBoard listarSaldosFinales(List<List> list, DashBoard dashboard) {
      new ArrayList();
      new ArrayList();
      DashBoard dash = new DashBoard();
      Valores_Iniciales vi = new Valores_Iniciales();

      try {
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<String> lsnombres_cc = new ArrayList<>();
         List<Double[]> lstotMes = new ArrayList<>();
         dash.setLs_colores_rgba(new ArrayList<>());
         List<_Centro_Costo> e = list.get(0);
         List<_Centro_Costo> ls_cc_egresos_operativos = list.get(1);
         List<_Cuenta> ls_cc_flujo_de_inversion = list.get(2);
         List<_Cuenta> ls_cc_ingresos_financieros = list.get(3);
         List<_Cuenta> ls_cc_egresos_financiero = list.get(4);
         vi.setAno(dashboard.getPeriodo_anno());
         vi.setId_empresa(dashboard.getId_empresa());
         vi = this.valores_inicialesMapper.listaValoresPorAño(vi);
         if (vi == null || vi.getValor_inicial() == null) {
            vi = new Valores_Iniciales();
            vi.setValor_inicial(0.0);
         }

         Double[] flujo_inversion_egresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
         Double[] flujo_inversion_ingresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
         Double[] ingresos_operativos_totales = ((_Centro_Costo)e.get(0)).getTotal_meses();
         Double[] egreso_operativos_totales = ((_Centro_Costo)ls_cc_egresos_operativos.get(0)).getTotal_meses();
         Double[] ingresos_financieros = ((_Cuenta)ls_cc_ingresos_financieros.get(0)).getTotal_meses();
         Double[] egresos_financieros = ((_Cuenta)ls_cc_egresos_financiero.get(0)).getTotal_meses();
         Double[] suma_ingresos_totales = new Double[12];
         Double[] suma_egresos_totales = new Double[12];
         Double[] flujo_caja_neto = new Double[12];
         Double[] saldo_final = new Double[12];

         for (int i = 0; i < 12; i++) {
            for (_Cuenta c : ls_cc_flujo_de_inversion) {
               if (c.getCod_tipo_cuenta().equals("EGRESO")) {
                  flujo_inversion_egresos[i] = flujo_inversion_egresos[i] + c.getTotal_mesames()[i];
               } else {
                  flujo_inversion_ingresos[i] = flujo_inversion_ingresos[i] + c.getTotal_mesames()[i];
               }
            }

            suma_ingresos_totales[i] = ingresos_operativos_totales[i] + flujo_inversion_ingresos[i] + ingresos_financieros[i];
            suma_egresos_totales[i] = egreso_operativos_totales[i] + flujo_inversion_egresos[i] + egresos_financieros[i];
            flujo_caja_neto[i] = suma_ingresos_totales[i] - suma_egresos_totales[i];
            saldo_final[i] = flujo_caja_neto[i] + vi.getValor_inicial();
            vi.setValor_inicial(saldo_final[i]);
         }

         lsnombres_cc.add("Saldo Final (Caja y Bancos)");
         lstotMes.add(saldo_final);
         dash.setLsnombres_cc(lsnombres_cc);
         dash.setLsTotal_gastos_mes(lstotMes);
         return this.setear_colores_rgba(dash);
      } catch (Exception var27) {
         LOG.error(this.getClass().getSimpleName() + " listarSaldosFinales. ERROR : " + var27.getMessage());
         throw var27;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<DashBoard> listarPorcentajeUtilidades(DashBoard dashboard) {
      List<DashBoard> lsporcentual_de_utilidades = new ArrayList<>();
      Double[] total_ventas_netas = new Double[12];
      Double[] total_costos_ventas = new Double[12];
      Double[] sub_total_costos_ventas = new Double[12];
      new HashMap();
      Double[] sub_total_utilidad_neta = new Double[12];
      Double[] total_utilidad_bruta = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] total_utilidad_operativa = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] total_utilidad_neta_impuestos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] total_utilidad_neta = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      DecimalFormat df2 = new DecimalFormat("#.##");
      DecimalFormatSymbols dfs = new DecimalFormatSymbols();
      dfs.setDecimalSeparator('.');
      df2.setDecimalFormatSymbols(dfs);

      try {
         for (int i = 0; i < 3; i++) {
            DashBoard porcentual_de_utilidades = new DashBoard();
            porcentual_de_utilidades.setLsporcentaje(new ArrayList<>());
            lsporcentual_de_utilidades.add(porcentual_de_utilidades);
         }

         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(dashboard.getId_empresa());
         cc.setPeriodo_anno(dashboard.getPeriodo_anno());
         total_ventas_netas = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetasPorcentajeUtilidades(cc);
         total_costos_ventas = this.centroCostosService.listarCentroCostosUtilidadBrutaCostosVentasPorcentajeUtilidades(cc);

         for (int i = 0; i < 12; i++) {
            total_utilidad_bruta[i] = total_ventas_netas[i] - total_costos_ventas[i];
         }

         sub_total_costos_ventas = this.centroCostosService.listarCentroCostosUtilidadOperativaPorcentajeUtilidades(cc);

         for (int i = 0; i < 12; i++) {
            total_utilidad_operativa[i] = total_utilidad_bruta[i] - sub_total_costos_ventas[i];
         }

         Map<String, Double[]> sub_utilidad_neta_impuestos = this.centroCostosService.listarCentroCostosUtilidadNetaIgvPorcentajeUtilidades(cc);
         Double[] ingresos_aux = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
         Double[] egresos_aux = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (Entry<String, Double[]> entry : sub_utilidad_neta_impuestos.entrySet()) {
            if (entry.getKey().equals("I")) {
               ingresos_aux = entry.getValue();
            } else {
               egresos_aux = entry.getValue();
            }
         }

         for (int i = 0; i < 12; i++) {
            total_utilidad_neta_impuestos[i] = total_utilidad_operativa[i] + ingresos_aux[i] - egresos_aux[i];
         }

         sub_total_utilidad_neta = this.centroCostosService.listarCentroCostoUtilidadNetaPorcentajeUtilidades(cc);

         for (int i = 0; i < 12; i++) {
            total_utilidad_neta[i] = total_utilidad_neta_impuestos[i] - sub_total_utilidad_neta[i];
         }

         List<Double> porcentaje_utilidad_bruta = Arrays.asList(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
         List<Double> porcentaje_utilidad_operativa = Arrays.asList(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
         List<Double> porcentaje_utilidad_neta = Arrays.asList(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0);

         for (int i = 0; i < 12; i++) {
            if (total_ventas_netas[i] != 0.0) {
               porcentaje_utilidad_bruta.set(i, Double.parseDouble(df2.format(total_utilidad_bruta[i] / total_ventas_netas[i] * 100.0)));
               porcentaje_utilidad_operativa.set(i, Double.parseDouble(df2.format(total_utilidad_operativa[i] / total_ventas_netas[i] * 100.0)));
               porcentaje_utilidad_neta.set(i, Double.parseDouble(df2.format(total_utilidad_neta[i] / total_ventas_netas[i] * 100.0)));
            }
         }

         lsporcentual_de_utilidades.get(0).setLsporcentaje(porcentaje_utilidad_bruta);
         lsporcentual_de_utilidades.get(0).setNombre("Utilidad Bruta");
         lsporcentual_de_utilidades.get(1).setLsporcentaje(porcentaje_utilidad_operativa);
         lsporcentual_de_utilidades.get(1).setNombre("Utilidad Operativa");
         lsporcentual_de_utilidades.get(2).setLsporcentaje(porcentaje_utilidad_neta);
         lsporcentual_de_utilidades.get(2).setNombre("Utilidad Neta");
         return lsporcentual_de_utilidades;
      } catch (Exception var21) {
         LOG.error(this.getClass().getSimpleName() + " listarPorcentajeUtilidades. ERROR : " + var21.getMessage());
         throw var21;
      }
   }

   public DashBoard setear_colores_rgba(DashBoard dash) {
      try {
         int i = 0;

         for (int j = 0; j < dash.getLsnombres_cc().size(); j++) {
            try {
               dash.getLs_colores_rgba().add(Constantes.codigoColoresRGBA[i]);
               i++;
            } catch (Exception var5) {
               i = 0;
               dash.getLs_colores_rgba().add(Constantes.codigoColoresRGBA[i]);
               i++;
            }
         }

         return dash;
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " setear_colores_rgba. ERROR : " + var6.getMessage());
         throw var6;
      }
   }
}
