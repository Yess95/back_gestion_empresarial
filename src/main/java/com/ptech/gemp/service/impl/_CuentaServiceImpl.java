package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Centro_Costo_Cuenta;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.mappers.CentroCostoMapper;
import com.ptech.gemp.mappers.CuentaMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service._CuentaService;
import com.ptech.gemp.service._DatosAdicionalesService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import com.ptech.gemp.utils.Constantes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service("cuentaService")
public class _CuentaServiceImpl implements _CuentaService {
   @Resource(
      name = "cuentaMapper"
   )
   CuentaMapper cuentaMapper;
   @Autowired
   PeriodoMesService periodomes;
   @Autowired
   __DocumentoServiceGemp documentoServiceGemp;
   @Autowired
   CentroCostoMapper centroCostoMapper;
   @Autowired
   _DatosAdicionalesService datosAdicionalesService;
   Double total_enero = 0.0;
   Double total_febrero = 0.0;
   Double total_marzo = 0.0;
   Double total_abril = 0.0;
   Double total_mayo = 0.0;
   Double total_junio = 0.0;
   Double total_julio = 0.0;
   Double total_agosto = 0.0;
   Double total_setiembre = 0.0;
   Double total_octubre = 0.0;
   Double total_noviembre = 0.0;
   Double total_diciembre = 0.0;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarCuenta(_Cuenta cuenta) {
      Integer auxiliar = 0;

      try {
         return this.cuentaMapper.insertarCuenta(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> listarCuenta(_Cuenta id_cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.listarCuentaPorEmpresa(id_cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaPorEmpresa(_Cuenta id_cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.listarCuenta(id_cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaPorEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarCuenta(_Cuenta id_cuenta) {
      Integer update = 0;

      try {
         return this.cuentaMapper.actualizarCuenta(id_cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarCuenta(_Cuenta id_cuenta) {
      Integer delete = 0;

      try {
         return this.cuentaMapper.eliminarCuenta(id_cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaxConsumo(_Cuenta cuenta) {
      new ArrayList();

      try {
         cuenta.setCod_tipo_cuenta("CONSUMO");
         return this.cuentaMapper.listarCuentaxConsumo(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaxConsumo. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaDepreciacion(_Cuenta cuenta) {
      new ArrayList();
      new ArrayList();
      List<_Cuenta> lscuentadepreciofinal = new ArrayList<>();

      try {
         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         List<_Cuenta> lscuentadeprecioop = this.cuentaMapper.listarCuentaxConsumo(cuenta);
         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         List<_Cuenta> lscuentadeprecioadm = this.cuentaMapper.listarCuentaxConsumo(cuenta);
         lscuentadepreciofinal.addAll(lscuentadeprecioop);
         lscuentadepreciofinal.addAll(lscuentadeprecioadm);
         return lscuentadepreciofinal;
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaDepreciacion. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaxIngreso(_Cuenta cuenta) {
      new ArrayList();

      try {
         cuenta.setCod_tipo_cuenta("INGRESO");
         return this.cuentaMapper.listarCuentaxIngreso(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaxIngreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaxEgreso(_Cuenta cuenta) {
      new ArrayList();

      try {
         cuenta.setCod_tipo_cuenta("EGRESO");
         return this.cuentaMapper.listarCuentaxEgreso(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaxEgreso. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Cuenta listaCuenta(_Datos_adicionales datos) {
      new _Cuenta();

      try {
         return this.cuentaMapper.listaCuenta(datos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Cuenta> listarCuentasFlujodeInversion(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuenta(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               documentoGemp.setId_centro_costo(ccc.getId_centro_costo());
               documentoGemp.setCentro_costo_nivel(ccc.getNiveles());
               Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
               Double[] total_mesames_aux;
               if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                  total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoInversionIngresos(documentoGemp);
               } else {
                  total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoInversionEgresos(documentoGemp);
               }

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = total_mesames[i] + total_mesames_aux[i];
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Cuenta cta : lsCuenta) {
            for (int i = 0; i < cta.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + cta.getTotal_mesames()[i];
            }
         }

         if (lsCuenta != null && lsCuenta.size() > 0) {
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(total_meses);
         } else {
            lsCuenta.add(new _Cuenta());
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lsCuenta;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasFlujodeInversion. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Override
   public List<_Cuenta> listarCuentasCentroCostoCuenta(_Cuenta cuenta) {
      new ArrayList();
      new ArrayList();
      List<_Cuenta> lscuenta2 = new ArrayList<>();

      try {
         for (_Cuenta c : this.cuentaMapper.listarCuentasCentroCostoCuenta(cuenta)) {
            _Cuenta cta_aux = new _Cuenta();
            cta_aux.setLsCentro_costo_cuenta(new ArrayList<>());

            for (_Centro_Costo_Cuenta ccc : c.getLsCentro_costo_cuenta()) {
               _Centro_Costo cc = new _Centro_Costo();
               cc.setId_empresa(c.getId_empresa());
               cc.setFiltro_tipo_centro_de_costo2(Constantes.codigoFiltroTipoCentroCostoDos);
               cc.setNiveles(ccc.getNiveles());
               cc.setId_centro_costo(ccc.getId_centro_costo());
               cc.setCodigo_flujo("FLJINVER");
               switch (ccc.getNiveles()) {
                  case 2:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel2(cc);
                     break;
                  case 3:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel3(cc);
                     break;
                  case 4:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel4(cc);
                     break;
                  default:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel1(cc);
               }

               if (cc != null && cc.getId_centro_costo() != null) {
                  _Centro_Costo_Cuenta ccc_aux = new _Centro_Costo_Cuenta();
                  ccc_aux.setId_cuenta(c.getId_cuenta());
                  ccc_aux.setId_centro_costo(cc.getId_centro_costo());
                  ccc_aux.setNiveles(cc.getNiveles());
                  cta_aux.getLsCentro_costo_cuenta().add(ccc_aux);
               }
            }

            if (cta_aux.getLsCentro_costo_cuenta() != null && cta_aux.getLsCentro_costo_cuenta().size() > 0) {
               cta_aux.setId_cuenta(c.getId_cuenta());
               cta_aux.setCod_tipo_cuenta(c.getCod_tipo_cuenta());
               cta_aux.setId_empresa(c.getId_empresa());
               cta_aux.setDescripcion_cuenta(c.getDescripcion_cuenta());
               lscuenta2.add(cta_aux);
            }
         }

         return lscuenta2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasCentroCostoCuenta. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   public void acumularTotalesMeses(Double total_por_mes, PeriodoMes mes) {
      try {
         String e = mes.getCod_pdo_mes();
         switch (e) {
            case "01":
               this.total_enero = this.total_enero + total_por_mes;
               break;
            case "02":
               this.total_febrero = this.total_febrero + total_por_mes;
               break;
            case "03":
               this.total_marzo = this.total_marzo + total_por_mes;
               break;
            case "04":
               this.total_abril = this.total_abril + total_por_mes;
               break;
            case "05":
               this.total_mayo = this.total_mayo + total_por_mes;
               break;
            case "06":
               this.total_junio = this.total_junio + total_por_mes;
               break;
            case "07":
               this.total_julio = this.total_julio + total_por_mes;
               break;
            case "08":
               this.total_agosto = this.total_agosto + total_por_mes;
               break;
            case "09":
               this.total_setiembre = this.total_setiembre + total_por_mes;
               break;
            case "10":
               this.total_octubre = this.total_octubre + total_por_mes;
               break;
            case "11":
               this.total_noviembre = this.total_noviembre + total_por_mes;
               break;
            case "12":
               this.total_diciembre = this.total_diciembre + total_por_mes;
         }
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " acumularTotalesMeses. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Cuenta> listarCuentasIngresosFinancieros(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCod_tipo_cuenta("INGRESO");
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuentaFlujoFinanciero(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               documentoGemp.setId_centro_costo(ccc.getId_centro_costo());
               Double[] total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresos(documentoGemp);

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = total_mesames[i] + total_mesames_aux[i];
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Cuenta cta : lsCuenta) {
            for (int i = 0; i < cta.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + cta.getTotal_mesames()[i];
            }
         }

         if (lsCuenta != null && lsCuenta.size() > 0) {
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(total_meses);
         } else {
            lsCuenta.add(new _Cuenta());
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lsCuenta;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasIngresosFinancieros. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   public List<_Cuenta> listarCuentasCentroCostoCuentaFlujoFinanciero(_Cuenta cuenta) {
      new ArrayList();
      new ArrayList();
      List<_Cuenta> lscuenta2 = new ArrayList<>();

      try {
         for (_Cuenta c : this.cuentaMapper.listarCuentasCentroCostoCuenta(cuenta)) {
            _Cuenta cta_aux = new _Cuenta();
            cta_aux.setLsCentro_costo_cuenta(new ArrayList<>());

            for (_Centro_Costo_Cuenta ccc : c.getLsCentro_costo_cuenta()) {
               _Centro_Costo cc = new _Centro_Costo();
               cc.setId_empresa(c.getId_empresa());
               cc.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
               cc.setNiveles(ccc.getNiveles());
               cc.setId_centro_costo(ccc.getId_centro_costo());
               cc.setCodigo_flujo("FLJFINAN");
               switch (ccc.getNiveles()) {
                  case 2:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel2(cc);
                     break;
                  case 3:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel3(cc);
                     break;
                  case 4:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel4(cc);
                     break;
                  default:
                     cc = this.centroCostoMapper.retornaCCporIdCentroCostoNivel1(cc);
               }

               if (cc != null && cc.getId_centro_costo() != null) {
                  _Centro_Costo_Cuenta ccc_aux = new _Centro_Costo_Cuenta();
                  ccc_aux.setId_cuenta(c.getId_cuenta());
                  ccc_aux.setId_centro_costo(cc.getId_centro_costo());
                  ccc_aux.setNiveles(cc.getNiveles());
                  cta_aux.getLsCentro_costo_cuenta().add(ccc_aux);
               }
            }

            if (cta_aux.getLsCentro_costo_cuenta() != null && cta_aux.getLsCentro_costo_cuenta().size() > 0) {
               cta_aux.setId_cuenta(c.getId_cuenta());
               cta_aux.setCod_tipo_cuenta(c.getCod_tipo_cuenta());
               cta_aux.setId_empresa(c.getId_empresa());
               cta_aux.setDescripcion_cuenta(c.getDescripcion_cuenta());
               lscuenta2.add(cta_aux);
            }
         }

         return lscuenta2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasCentroCostoCuentaFlujoFinanciero. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Cuenta> listarCuentaPorEmpresaTipoCuenta(_Cuenta id_cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.listarCuentaPorEmpresaTipoCuenta(id_cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaPorEmpresaTipoCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Cuenta> listarCuentaEgresosFinancieros(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCod_tipo_cuenta("EGRESO");
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("2");
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuentaFlujoFinanciero(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               documentoGemp.setId_centro_costo(ccc.getId_centro_costo());
               Double[] total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgreso(documentoGemp);

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = total_mesames[i] + total_mesames_aux[i];
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Cuenta cta : lsCuenta) {
            for (int i = 0; i < cta.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + cta.getTotal_mesames()[i];
            }
         }

         if (lsCuenta != null && lsCuenta.size() > 0) {
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(total_meses);
         } else {
            lsCuenta.add(new _Cuenta());
            ((_Cuenta)lsCuenta.get(0)).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lsCuenta;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentaEgresosFinancieros. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Override
   public List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuenta(_Cuenta cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.retornaCuentasPorCentroCostoYTipoCuenta(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasPorCentroCostoYTipoCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(_Cuenta cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Cuenta> retornaCuentasPorCentroCostoCostoVenta(_Cuenta cuenta) {
      new ArrayList();

      try {
         return this.cuentaMapper.retornaCuentasPorCentroCostoCostoVenta(cuenta);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasPorCentroCostoCostoVenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Cuenta retornaCuentaDAODAA(_Cuenta cuenta) {
      new _Cuenta();
      Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      new ArrayList();
      new ArrayList();

      try {
         _Cuenta cta = this.cuentaMapper.retornaCuentaPorTipoDeCuenta(cuenta);
         if (cta != null) {
            _Datos_adicionales daa = new _Datos_adicionales();
            daa.setId_cuenta(cta.getId_cuenta());
            daa.setAno(cuenta.getPeriodo_anno());
            List<_Datos_adicionales> ls_da = this.datosAdicionalesService.retornaDatosAdicionalesPorCuenta(daa);
            if (ls_da != null && ls_da.size() > 0) {
               List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

               for (_Datos_adicionales da : ls_da) {
                  for (int i = 0; i < lsmeses.size(); i++) {
                     if (da.getMes().equals(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                        total_mesames[i] = total_mesames[i] + da.getDepreciacion();
                     }
                  }
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         return cta;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentaDAODAA. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public Map<String, Double[]> retornaTotalFlujodeInversionFlujoCaja(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();
      Double[] ing = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] egr = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Map<String, Double[]> ls_total_hash = new HashMap<>();

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         ls_total_hash.put("I", ing);
         ls_total_hash.put("E", egr);
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuenta(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
               if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                  Double[] var19 = this.documentoServiceGemp.retornaDocumentoFlujoInversionIngresos(documentoGemp);
                  if (ls_total_hash.containsKey("I")) {
                     Double[] total_mesames_aux = ls_total_hash.get("I");

                     for (int i = 0; i < 12; i++) {
                        total_mesames_aux[i] = total_mesames_aux[i] + var19[i];
                     }

                     ls_total_hash.put("I", total_mesames_aux);
                  }
               } else {
                  Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoFlujoInversionEgresos(documentoGemp);
                  if (ls_total_hash.containsKey("E")) {
                     Double[] total_mesames_aux = ls_total_hash.get("E");

                     for (int i = 0; i < 12; i++) {
                        total_mesames_aux[i] = total_mesames_aux[i] + total_mesames[i];
                     }

                     ls_total_hash.put("E", total_mesames_aux);
                  }
               }
            }
         }

         return ls_total_hash;
      } catch (Exception var18) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalFlujodeInversionFlujoCaja. ERROR : " + var18.getMessage());
         throw var18;
      }
   }

   @Override
   public Double[] retornaTotalIngresosFinancierosFlujoCaja(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();
      Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCod_tipo_cuenta("INGRESO");
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuentaFlujoFinanciero(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               documentoGemp.setId_centro_costo(ccc.getId_centro_costo());
               Double[] total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresos(documentoGemp);

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = total_mesames[i] + total_mesames_aux[i];
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         for (_Cuenta cta : lsCuenta) {
            for (int i = 0; i < cta.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + cta.getTotal_mesames()[i];
            }
         }

         return total_meses;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalIngresosFinancierosFlujoCaja. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   @Override
   public Double[] retornaTotalEgresosFinancierosFlujoCaja(_Cuenta ctaa) {
      new ArrayList();
      new ArrayList();
      Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCod_tipo_cuenta("EGRESO");
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("2");
         List<_Cuenta> lsCuenta = this.listarCuentasCentroCostoCuentaFlujoFinanciero(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Cuenta cta : lsCuenta) {
            Double[] total_mesames = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo_Cuenta ccc : cta.getLsCentro_costo_cuenta()) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(cta.getId_empresa());
               documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
               documentoGemp.setId_cuenta(cta.getId_cuenta());
               documentoGemp.setId_centro_costo(ccc.getId_centro_costo());
               Double[] total_mesames_aux = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgreso(documentoGemp);

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = total_mesames[i] + total_mesames_aux[i];
               }
            }

            cta.setTotal_mesames(total_mesames);
         }

         for (_Cuenta cta : lsCuenta) {
            for (int i = 0; i < cta.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + cta.getTotal_mesames()[i];
            }
         }

         return total_meses;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalEgresosFinancierosFlujoCaja. ERROR : " + var15.getMessage());
         throw var15;
      }
   }
}
