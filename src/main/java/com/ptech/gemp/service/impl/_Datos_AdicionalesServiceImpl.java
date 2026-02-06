package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Datos_adicionales_Iniciales;
import com.ptech.gemp.mappers.DatosAdicionalesMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service._DatosAdicionalesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("datosAdicionalesService")
public class _Datos_AdicionalesServiceImpl implements _DatosAdicionalesService {
   @Autowired
   DatosAdicionalesMapper datosAdicionalesMapper;
   @Autowired
   PeriodoMesService periodomes;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public List<_Datos_adicionales> listarDatosAdicionales(_Datos_adicionales datosadicionales) {
      new ArrayList();

      try {
         return this.datosAdicionalesMapper.listarDatosAdicionales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarDatosAdicionales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Datos_adicionales> listarDatosAdicionalesxAñoyIdCuenta(_Datos_adicionales datosadicionales) {
      new ArrayList();
      _Datos_adicionales enero = new _Datos_adicionales();
      _Datos_adicionales febrero = new _Datos_adicionales();
      _Datos_adicionales marzo = new _Datos_adicionales();
      _Datos_adicionales abril = new _Datos_adicionales();
      _Datos_adicionales mayo = new _Datos_adicionales();
      _Datos_adicionales junio = new _Datos_adicionales();
      _Datos_adicionales julio = new _Datos_adicionales();
      _Datos_adicionales agosto = new _Datos_adicionales();
      _Datos_adicionales setiembre = new _Datos_adicionales();
      _Datos_adicionales octubre = new _Datos_adicionales();
      _Datos_adicionales noviembre = new _Datos_adicionales();
      _Datos_adicionales diciembre = new _Datos_adicionales();
      enero.setInventario_inicio(0.0);
      enero.setInventario_fin(0.0);
      enero.setCompra_mes(0.0);
      febrero.setInventario_inicio(0.0);
      febrero.setInventario_fin(0.0);
      febrero.setCompra_mes(0.0);
      marzo.setInventario_inicio(0.0);
      marzo.setInventario_fin(0.0);
      marzo.setCompra_mes(0.0);
      abril.setInventario_inicio(0.0);
      abril.setInventario_fin(0.0);
      abril.setCompra_mes(0.0);
      mayo.setInventario_inicio(0.0);
      mayo.setInventario_fin(0.0);
      mayo.setCompra_mes(0.0);
      junio.setInventario_inicio(0.0);
      junio.setInventario_fin(0.0);
      junio.setCompra_mes(0.0);
      julio.setInventario_inicio(0.0);
      julio.setInventario_fin(0.0);
      julio.setCompra_mes(0.0);
      agosto.setInventario_inicio(0.0);
      agosto.setInventario_fin(0.0);
      agosto.setCompra_mes(0.0);
      setiembre.setInventario_inicio(0.0);
      setiembre.setInventario_fin(0.0);
      setiembre.setCompra_mes(0.0);
      octubre.setInventario_inicio(0.0);
      octubre.setInventario_fin(0.0);
      octubre.setCompra_mes(0.0);
      noviembre.setInventario_inicio(0.0);
      noviembre.setInventario_fin(0.0);
      noviembre.setCompra_mes(0.0);
      diciembre.setInventario_inicio(0.0);
      diciembre.setInventario_fin(0.0);
      diciembre.setCompra_mes(0.0);
      List<_Datos_adicionales> listAno = new ArrayList<>();

      try {
         List<_Datos_adicionales> lsDatosAdicionales = this.datosAdicionalesMapper.listarDatosAdicionalesxAñoyIdCuenta(datosadicionales);
         if (lsDatosAdicionales.size() > 0) {
            for (int i = 0; i < lsDatosAdicionales.size(); i++) {
               String var17 = ((_Datos_adicionales)lsDatosAdicionales.get(i)).getMes();
               switch (var17) {
                  case "01":
                     enero = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     enero.setExiste(true);
                     break;
                  case "02":
                     febrero = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     febrero.setExiste(true);
                     break;
                  case "03":
                     marzo = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     marzo.setExiste(true);
                     break;
                  case "04":
                     abril = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     abril.setExiste(true);
                     break;
                  case "05":
                     mayo = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     mayo.setExiste(true);
                     break;
                  case "06":
                     junio = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     junio.setExiste(true);
                     break;
                  case "07":
                     julio = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     julio.setExiste(true);
                     break;
                  case "08":
                     agosto = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     agosto.setExiste(true);
                     break;
                  case "09":
                     setiembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     setiembre.setExiste(true);
                     break;
                  case "10":
                     octubre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     octubre.setExiste(true);
                     break;
                  case "11":
                     noviembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     noviembre.setExiste(true);
                     break;
                  case "12":
                     diciembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                     diciembre.setExiste(true);
               }
            }

            if (!enero.getExiste()) {
            }

            if (!febrero.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("01")) {
               febrero.setInventario_inicio(enero.getInventario_fin());
            }

            if (!marzo.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("02")) {
               marzo.setInventario_inicio(febrero.getInventario_fin());
            }

            if (!abril.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("03")) {
               abril.setInventario_inicio(marzo.getInventario_fin());
            }

            if (!mayo.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("04")) {
               mayo.setInventario_inicio(abril.getInventario_fin());
            }

            if (!junio.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("05")) {
               junio.setInventario_inicio(mayo.getInventario_fin());
            }

            if (!julio.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("06")) {
               julio.setInventario_inicio(junio.getInventario_fin());
            }

            if (!agosto.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("07")) {
               agosto.setInventario_inicio(julio.getInventario_fin());
            }

            if (!setiembre.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("08")) {
               setiembre.setInventario_inicio(agosto.getInventario_fin());
            }

            if (!octubre.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("09")) {
               octubre.setInventario_inicio(setiembre.getInventario_fin());
            }

            if (!noviembre.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("10")) {
               noviembre.setInventario_inicio(octubre.getInventario_fin());
            }

            if (!diciembre.getExiste() && ((_Datos_adicionales)lsDatosAdicionales.get(lsDatosAdicionales.size() - 1)).getMes().equals("11")) {
               diciembre.setInventario_inicio(noviembre.getInventario_fin());
            }

            listAno.add(enero);
            listAno.add(febrero);
            listAno.add(marzo);
            listAno.add(abril);
            listAno.add(mayo);
            listAno.add(junio);
            listAno.add(julio);
            listAno.add(agosto);
            listAno.add(setiembre);
            listAno.add(octubre);
            listAno.add(noviembre);
            listAno.add(diciembre);
         } else {
            listAno.add(enero);
            listAno.add(febrero);
            listAno.add(marzo);
            listAno.add(abril);
            listAno.add(mayo);
            listAno.add(junio);
            listAno.add(julio);
            listAno.add(agosto);
            listAno.add(setiembre);
            listAno.add(octubre);
            listAno.add(noviembre);
            listAno.add(diciembre);
         }

         return listAno;
      } catch (Exception var19) {
         LOG.error(this.getClass().getSimpleName() + " listAno. ERROR : " + var19.getMessage());
         throw var19;
      }
   }

   @Override
   public List<_Datos_adicionales> listarDepreciacionxAñoyIdCuenta(_Datos_adicionales datosadicionales) {
      new ArrayList();
      _Datos_adicionales enero = new _Datos_adicionales();
      _Datos_adicionales febrero = new _Datos_adicionales();
      _Datos_adicionales marzo = new _Datos_adicionales();
      _Datos_adicionales abril = new _Datos_adicionales();
      _Datos_adicionales mayo = new _Datos_adicionales();
      _Datos_adicionales junio = new _Datos_adicionales();
      _Datos_adicionales julio = new _Datos_adicionales();
      _Datos_adicionales agosto = new _Datos_adicionales();
      _Datos_adicionales setiembre = new _Datos_adicionales();
      _Datos_adicionales octubre = new _Datos_adicionales();
      _Datos_adicionales noviembre = new _Datos_adicionales();
      _Datos_adicionales diciembre = new _Datos_adicionales();
      enero.setDepreciacion(0.0);
      febrero.setDepreciacion(0.0);
      marzo.setDepreciacion(0.0);
      abril.setDepreciacion(0.0);
      mayo.setDepreciacion(0.0);
      junio.setDepreciacion(0.0);
      julio.setDepreciacion(0.0);
      agosto.setDepreciacion(0.0);
      setiembre.setDepreciacion(0.0);
      octubre.setDepreciacion(0.0);
      noviembre.setDepreciacion(0.0);
      diciembre.setDepreciacion(0.0);
      List<_Datos_adicionales> listAno = new ArrayList<>();

      try {
         List<_Datos_adicionales> lsDatosAdicionales = this.datosAdicionalesMapper.listarDepreciacionxAñoyIdCuenta(datosadicionales);

         for (int i = 0; i < lsDatosAdicionales.size(); i++) {
            String var17 = ((_Datos_adicionales)lsDatosAdicionales.get(i)).getMes();
            switch (var17) {
               case "01":
                  enero = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  enero.setExiste(true);
                  break;
               case "02":
                  febrero = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  febrero.setExiste(true);
                  break;
               case "03":
                  marzo = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  marzo.setExiste(true);
                  break;
               case "04":
                  abril = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  abril.setExiste(true);
                  break;
               case "05":
                  mayo = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  mayo.setExiste(true);
                  break;
               case "06":
                  junio = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  junio.setExiste(true);
                  break;
               case "07":
                  julio = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  julio.setExiste(true);
                  break;
               case "08":
                  agosto = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  agosto.setExiste(true);
                  break;
               case "09":
                  setiembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  setiembre.setExiste(true);
                  break;
               case "10":
                  octubre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  octubre.setExiste(true);
                  break;
               case "11":
                  noviembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  noviembre.setExiste(true);
                  break;
               case "12":
                  diciembre = (_Datos_adicionales)lsDatosAdicionales.get(i);
                  diciembre.setExiste(true);
            }
         }

         listAno.add(enero);
         listAno.add(febrero);
         listAno.add(marzo);
         listAno.add(abril);
         listAno.add(mayo);
         listAno.add(junio);
         listAno.add(julio);
         listAno.add(agosto);
         listAno.add(setiembre);
         listAno.add(octubre);
         listAno.add(noviembre);
         listAno.add(diciembre);
         return listAno;
      } catch (Exception var19) {
         LOG.error(this.getClass().getSimpleName() + " listarDepreciacionxAñoyIdCuenta. ERROR : " + var19.getMessage());
         throw var19;
      }
   }

   @Override
   public Integer insertarDatosAdicionales(_Datos_adicionales datosadicionales) {
      Integer insert = 0;

      try {
         return this.datosAdicionalesMapper.insertarDatosAdicionales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarDatosAdicionales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertarDatosAdicionalesDepreciacion(_Datos_adicionales datosadicionales) {
      Integer insert = 0;

      try {
         return this.datosAdicionalesMapper.insertarDatosAdicionalesDepreciacion(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarDatosAdicionalesDepreciacion. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarDatosAdicionalesPorMesPorAno(_Datos_adicionales datosadicionales) {
      Integer update = 0;
      Integer insertar = 0;
      new _Datos_adicionales();
      _Datos_adicionales da_post = new _Datos_adicionales();
      Integer update_mes_actual = 0;
      Integer update_mes_posterior = 0;
      Integer mes_post = 0;
      Double inventario_fin_update = 0.0;
      String mes = "";

      try {
         update_mes_actual = this.datosAdicionalesMapper.actualizarDatosAdicionalesPorMesPorAno(datosadicionales);
         mes_post = Integer.parseInt(datosadicionales.getMes()) + 1;
         inventario_fin_update = datosadicionales.getInventario_fin();
         da_post.setId_cuenta(datosadicionales.getId_cuenta());
         da_post.setId_centro_costo(datosadicionales.getId_centro_costo());
         da_post.setAno(datosadicionales.getAno());
         mes = Integer.toString(mes_post);
         da_post.setMes(String.format("%2s", mes).replace(" ", "0"));
         da_post.setInventario_inicio(inventario_fin_update);
         _Datos_adicionales retornardatos_adicionales = this.datosAdicionalesMapper.RetornarInventarioAdicional(da_post);
         if (retornardatos_adicionales != null) {
            update = this.datosAdicionalesMapper.actualizarInventatioInicialPorMesPorAno(da_post);
         }

         update_mes_posterior = this.datosAdicionalesMapper.actualizarInventatioInicialPorMesPorAno(da_post);
         return update_mes_actual;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " actualizarDatosAdicionalesPorMesPorAno. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public Integer actualizarDatosAdicionalesDepreciacionPorMesPorAno(_Datos_adicionales datosadicionales) {
      Integer update = 0;
      new _Datos_adicionales();
      Integer mes_post = 0;
      Double depreciacion_update = 0.0;
      String mes = "";

      try {
         return this.datosAdicionalesMapper.actualizarDepreciacionPorMesPorAno(datosadicionales);
      } catch (Exception var8) {
         LOG.error(this.getClass().getSimpleName() + " actualizarDatosAdicionalesDepreciacionPorMesPorAno. ERROR : " + var8.getMessage());
         throw var8;
      }
   }

   @Override
   public Integer actualizarDatosAdiconales(_Datos_adicionales datosadicionales) {
      Integer update = 0;

      try {
         return this.datosAdicionalesMapper.actualizarDatosAdicionales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarDatosAdiconales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarDatosAdiconales(_Datos_adicionales datosadicionales) {
      Integer delete = 0;

      try {
         return this.datosAdicionalesMapper.eliminarDatosAdicionales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarDatosAdiconales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales ltDatosAdicionales(_Datos_adicionales datosadicionales) {
      new _Datos_adicionales();

      try {
         if (datosadicionales.getMes().equals("01")) {
            Integer año = Integer.parseInt(datosadicionales.getAno()) - 1;
            datosadicionales.setAno(año.toString());
            datosadicionales.setMes("12");
         } else {
            Integer mes = Integer.parseInt(datosadicionales.getMes()) - 1;
            String resultado = String.format("%2s", mes).replace(" ", "0");
            datosadicionales.setMes(resultado);
         }

         return this.datosAdicionalesMapper.ltDatosAdicionales(datosadicionales);
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " ltDatosAdicionales. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public _Datos_adicionales retornaDatoAdicional(_Datos_adicionales datosadicionales) {
      new _Datos_adicionales();

      try {
         return this.datosAdicionalesMapper.ltDatosAdicionales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDatoAdicional. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales retornaDatoAdicionalDepreciacion(_Datos_adicionales datosadicionales) {
      new _Datos_adicionales();

      try {
         return this.datosAdicionalesMapper.RetornarlsDepreciacion(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDatoAdicionalDepreciacion. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales datosadicionalesiniciales) {
      Integer insert = 0;

      try {
         return this.datosAdicionalesMapper.insertarDatosAdicionalesIniciales(datosadicionalesiniciales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarDatosAdicionalesIniciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales_Iniciales listaDatosAdicionalesIniciales(_Datos_adicionales_Iniciales datosadicionales) {
      new _Datos_adicionales_Iniciales();

      try {
         return this.datosAdicionalesMapper.listaDatosAdicionalesIniciales(datosadicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaDatosAdicionalesIniciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales RetornarInventarioAdicional(_Datos_adicionales datos) {
      new _Datos_adicionales();

      try {
         return this.datosAdicionalesMapper.RetornarInventarioAdicional(datos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " RetornarInventarioAdicional. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales_Iniciales RetornarInventarioInicial(_Datos_adicionales_Iniciales datosadicionalesiniciales) {
      new _Datos_adicionales_Iniciales();
      new _Datos_adicionales();

      try {
         _Datos_adicionales_Iniciales dato_inicial = this.datosAdicionalesMapper.RetornarInventarioInicial(datosadicionalesiniciales);
         if (dato_inicial == null) {
            Integer mes = Integer.parseInt(datosadicionalesiniciales.getMes()) - 1;
            String resultado = String.format("%2s", mes).replace(" ", "0");
            datosadicionalesiniciales.setMes(resultado);
            dato_inicial = this.datosAdicionalesMapper.RetornarInventarioInicial(datosadicionalesiniciales);
            if (dato_inicial == null) {
               datosadicionalesiniciales.setInventario_inicio(0.0);
            }

            _Datos_adicionales datos_adicionales = this.datosAdicionalesMapper.RetornarInventarioFinal(datosadicionalesiniciales);
            dato_inicial = new _Datos_adicionales_Iniciales();
            if (datos_adicionales == null) {
               dato_inicial.setInventario_inicio(0.0);
            } else {
               dato_inicial.setInventario_inicio(datos_adicionales.getInventario_fin());
            }
         }

         return dato_inicial;
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " RetornarInventarioInicial. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public _Datos_adicionales RetornaDepreciacion(_Datos_adicionales datos) {
      new _Datos_adicionales();

      try {
         return this.datosAdicionalesMapper.RetornaDepreciacion(datos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " RetornaDepreciacion. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales RetornarDepreciacion(_Datos_adicionales datosadicionales) {
      new _Datos_adicionales();
      new _Datos_adicionales();

      try {
         _Datos_adicionales dato_deprec = this.datosAdicionalesMapper.RetornarDepreciacion(datosadicionales);
         if (dato_deprec == null) {
            dato_deprec = datosadicionales;
            datosadicionales.setDepreciacion(0.0);
         }

         return dato_deprec;
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " RetornarDepreciacion. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Integer actualizarDatosAdicionalesIniciales(_Datos_adicionales_Iniciales datos) {
      Integer update = 0;

      try {
         return this.datosAdicionalesMapper.actualizarDatosAdicionalesIniciales(datos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarDatosAdicionalesIniciales. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales_Iniciales listaDatosAdicionalesInicialesPorAño(_Datos_adicionales_Iniciales datos) {
      new _Datos_adicionales_Iniciales();

      try {
         return this.datosAdicionalesMapper.listaDatosAdicionalesInicialesPorAño(datos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listaDatosAdicionalesInicialesPorAño. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Double[] retornaDatosAdicionalesPorCuentaYCentroCosto(_Datos_adicionales datos_adicionales) {
      List<_Datos_adicionales> ls_dato_add = new ArrayList<>();
      Double[] tota_mesasmes = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      new ArrayList();

      try {
         switch (datos_adicionales.getCentro_costo_nivel()) {
            case 1:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoNivel1(datos_adicionales);
               break;
            case 2:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoNivel2(datos_adicionales);
               break;
            case 3:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoNivel3(datos_adicionales);
               break;
            case 4:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoNivel4(datos_adicionales);
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (int i = 0; i < lsmeses.size(); i++) {
            for (_Datos_adicionales dato : ls_dato_add) {
               Double tot_mes = 0.0;
               if (dato.getInventario_inicio() != null) {
                  tot_mes = dato.getInventario_inicio();
               }

               if (dato.getCompra_mes() != null) {
                  tot_mes = tot_mes + dato.getCompra_mes();
               }

               if (dato.getInventario_fin() != null) {
                  tot_mes = tot_mes - dato.getInventario_fin();
               }

               if (dato.getMes().equals(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                  tota_mesasmes[i] = tot_mes;
               }
            }
         }

         return tota_mesasmes;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " retornaDatosAdicionalesPorCuentaYCentroCosto. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Override
   public Double[] retornaDatosAdicionalesPorCuentaYCentroCostoPadre(_Datos_adicionales datos_adicionales) {
      List<_Datos_adicionales> ls_dato_add = new ArrayList<>();
      Double[] tota_mesasmes = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      new ArrayList();

      try {
         switch (datos_adicionales.getCentro_costo_nivel()) {
            case 1:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoPadreNivel1(datos_adicionales);
               break;
            case 2:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoPadreNivel2(datos_adicionales);
               break;
            case 3:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoPadreNivel3(datos_adicionales);
               break;
            case 4:
               ls_dato_add = this.datosAdicionalesMapper.retornaDAPorCuentaYCentroCostoPadreNivel4(datos_adicionales);
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (int i = 0; i < lsmeses.size(); i++) {
            for (_Datos_adicionales dato : ls_dato_add) {
               Double tot_mes = 0.0;
               if (dato.getInventario_inicio() != null) {
                  tot_mes = dato.getInventario_inicio();
               }

               if (dato.getCompra_mes() != null) {
                  tot_mes = tot_mes + dato.getCompra_mes();
               }

               if (dato.getInventario_fin() != null) {
                  tot_mes = tot_mes - dato.getInventario_fin();
               }

               if (dato.getMes().equals(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes())) {
                  tota_mesasmes[i] = tot_mes;
               }
            }
         }

         return tota_mesasmes;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " retornaDatosAdicionalesPorCuentaYCentroCostoPadre. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Override
   public List<_Datos_adicionales> retornaDatosAdicionalesPorCuenta(_Datos_adicionales datos_adicionales) {
      new ArrayList();

      try {
         return this.datosAdicionalesMapper.retornaDAPorCuenta(datos_adicionales);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaDatosAdicionalesPorCuenta. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public _Datos_adicionales_Iniciales RetornarInventarioInicialxAnio(_Datos_adicionales_Iniciales datosadicionales) {
      new _Datos_adicionales_Iniciales();

      try {
         _Datos_adicionales_Iniciales lista = this.datosAdicionalesMapper.RetornarInventarioInicialxAnio(datosadicionales);
         if (lista == null) {
            _Datos_adicionales_Iniciales dat_adi_ini = new _Datos_adicionales_Iniciales();
            dat_adi_ini.setInventario_inicio(0.0);
            dat_adi_ini.setMes("01");
            dat_adi_ini.setAno(datosadicionales.getAno());
            dat_adi_ini.setId_cuenta(datosadicionales.getId_cuenta());
            dat_adi_ini.setId_centro_costo(datosadicionales.getId_centro_costo());
            lista = dat_adi_ini;
         }

         return lista;
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " RetornarInventarioInicialxAnio. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
