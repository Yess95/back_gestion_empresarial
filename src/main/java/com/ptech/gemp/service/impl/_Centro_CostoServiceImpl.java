package com.ptech.gemp.service.impl;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Periodo;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Centro_Costo_Cuenta;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Porcentaje_Venta;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.mappers.CentroCostoMapper;
import com.ptech.gemp.mappers.CentroCostosCuentasMapper;
import com.ptech.gemp.mappers.CuentaMapper;
import com.ptech.gemp.mappers.DocumentoGempMapper;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service.ReporteService;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.service._CuentaService;
import com.ptech.gemp.service._DatosAdicionalesService;
import com.ptech.gemp.service._PagosDocumentoService;
import com.ptech.gemp.service._Porcentaje_VentaService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import com.ptech.gemp.utils.Constantes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service("centroCostosService")
public class _Centro_CostoServiceImpl implements _Centro_CostoService {
   @Resource(
      name = "centroCostoMapper"
   )
   CentroCostoMapper centroCostoMapper;
   @Autowired
   _CuentaService cuentaService;
   @Autowired
   DocumentoGempMapper documentoGempMapper;
   @Resource(
      name = "centroCostosCuentasMapper"
   )
   CentroCostosCuentasMapper centroCostosCuentasMapper;
   @Resource(
      name = "cuentaMapper"
   )
   CuentaMapper cuentaMapper;
   @Resource(
      name = "reporteService"
   )
   ReporteService reporteService;
   @Autowired
   _Porcentaje_VentaService porcentaje_VentaService;
   @Autowired
   PeriodoMesService periodomes;
   @Autowired
   __DocumentoServiceGemp documentoServiceGemp;
   @Autowired
   _DatosAdicionalesService datosAdicionalesService;
   @Autowired
   _PagosDocumentoService pagosDocumentoService;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);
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

   @Override
   public Integer insertarCentro_Costo(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer valccc = 0;

      try {
         valcc = this.centroCostoMapper.insertarCentro_Costo(centro_costo);
         if (centro_costo.getLsCuentaIngreso() != null) {
            for (int i = 0; i < centro_costo.getLsCuentaIngreso().size(); i++) {
               centro_costo.getLsCuentaIngreso().get(i).setId_centro_costo(centro_costo.getId_centro_costo());
               if (centro_costo.getLsCuentaIngreso().get(i).getReporte1() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte1().equals("true")) {
                  centro_costo.getLsCuentaIngreso().get(i).setReporte1("ER");
                  centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte1("1");
               } else {
                  centro_costo.getLsCuentaIngreso().get(i).setReporte1("--");
               }

               if (centro_costo.getLsCuentaIngreso().get(i).getReporte2() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte2().equals("true")) {
                  centro_costo.getLsCuentaIngreso().get(i).setReporte2("Flujo");
                  centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte2("1");
               } else {
                  centro_costo.getLsCuentaIngreso().get(i).setReporte2("--");
               }
            }

            for (int e = 0; e < centro_costo.getLsCuentaIngreso().size(); e++) {
               centro_costo.getLsCuentaIngreso().get(e).setNiveles(centro_costo.getNiveles());
               valccc = this.centroCostoMapper.insertarCentro_Costo_Cuenta(centro_costo.getLsCuentaIngreso().get(e));
            }
         }

         if (centro_costo.getLsCuentaEgreso() != null) {
            for (int i = 0; i < centro_costo.getLsCuentaEgreso().size(); i++) {
               centro_costo.getLsCuentaEgreso().get(i).setId_centro_costo(centro_costo.getId_centro_costo());
               if (centro_costo.getLsCuentaEgreso().get(i).getReporte1() != null && centro_costo.getLsCuentaEgreso().get(i).getReporte1().equals("true")) {
                  centro_costo.getLsCuentaEgreso().get(i).setReporte1("ER");
                  centro_costo.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
               } else {
                  centro_costo.getLsCuentaEgreso().get(i).setReporte1("--");
               }

               if (centro_costo.getLsCuentaEgreso().get(i).getReporte2() != null && centro_costo.getLsCuentaEgreso().get(i).getReporte2().equals("true")) {
                  centro_costo.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                  if (centro_costo.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                     centro_costo.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                  }
               } else {
                  centro_costo.getLsCuentaEgreso().get(i).setReporte2("--");
                  centro_costo.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2(null);
               }
            }

            for (int e = 0; e < centro_costo.getLsCuentaEgreso().size(); e++) {
               centro_costo.getLsCuentaEgreso().get(e).setNiveles(centro_costo.getNiveles());
               valccc = this.centroCostoMapper.insertarCentro_Costo_Cuenta(centro_costo.getLsCuentaEgreso().get(e));
            }
         }

         return valcc;
      } catch (Exception var5) {
         LOG.error(this.getClass().getSimpleName() + " insertarCentro_Costo. ERROR : " + var5.getMessage());
         throw var5;
      }
   }

   @Override
   public Integer eliminarCentroCosto(_Centro_Costo centro_costo) {
      Integer eliminarcc1 = 0;
      Integer eliminarcta = 0;

      try {
         switch (centro_costo.getNiveles()) {
            case 1:
               eliminarcta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(centro_costo);
               break;
            case 2:
               centro_costo.setLscentro_costo2(this.centroCostoMapper.retornaCentroCosto2(centro_costo));
               if (centro_costo.getLscentro_costo2() != null) {
                  for (_Centro_Costo cc2xx : centro_costo.getLscentro_costo2()) {
                     cc2xx.setNiveles(2);
                     cc2xx.setId_centro_costo(cc2xx.getId_centro_costo_2());
                     eliminarcta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc2xx);
                  }
               }
               break;
            case 3:
               centro_costo.setLscentro_costo2(this.centroCostoMapper.retornaCentroCosto2(centro_costo));
               if (centro_costo.getLscentro_costo2() != null) {
                  for (_Centro_Costo cc2x : centro_costo.getLscentro_costo2()) {
                     cc2x.setLscentro_costo3(this.centroCostoMapper.retornaCentroCosto3(cc2x));
                     if (cc2x.getLscentro_costo3() != null) {
                        for (_Centro_Costo cc3x : cc2x.getLscentro_costo3()) {
                           cc3x.setNiveles(3);
                           cc3x.setId_centro_costo(cc3x.getId_centro_costo_3());
                           eliminarcta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc3x);
                        }
                     }
                  }
               }
               break;
            case 4:
               centro_costo.setLscentro_costo2(this.centroCostoMapper.retornaCentroCosto2(centro_costo));
               if (centro_costo.getLscentro_costo2() != null) {
                  for (_Centro_Costo cc2 : centro_costo.getLscentro_costo2()) {
                     cc2.setLscentro_costo3(this.centroCostoMapper.retornaCentroCosto3(cc2));
                     if (cc2.getLscentro_costo3() != null) {
                        for (_Centro_Costo cc3 : cc2.getLscentro_costo3()) {
                           cc3.setLscentro_costo4(this.centroCostoMapper.retornaCentroCosto4(cc3));
                           if (cc3.getLscentro_costo4() != null) {
                              for (_Centro_Costo cc4 : cc3.getLscentro_costo4()) {
                                 cc4.setNiveles(4);
                                 cc4.setId_centro_costo(cc4.getId_centro_costo_4());
                                 eliminarcta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc4);
                              }
                           }
                        }
                     }
                  }
               }
         }

         return this.centroCostoMapper.deleteCentro_Costo(centro_costo);
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " eliminarCentroCosto. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public Integer actualizarCentro_Costo(_Centro_Costo centro_costo) {
      Integer eliminarcc2_old = 0;
      Integer eliminarcc3_old = 0;
      Integer eliminarcc4_old = 0;
      Integer valcc = 0;
      Integer delete = 0;
      Integer valccc = 0;

      try {
         new ArrayList();
         new ArrayList();
         new ArrayList();
         valcc = this.centroCostoMapper.actualizarCentro_Costo(centro_costo);
         delete = this.centroCostoMapper.deleteCentro_Costo_Cuenta(centro_costo);
         if (centro_costo.getLscentro_costo2() != null) {
            List<_Centro_Costo> e = this.centroCostoMapper.retornaCentroCosto2(centro_costo);

            for (_Centro_Costo LsC2 : e) {
               if (centro_costo.getLscentro_costo3() != null) {
                  List<_Centro_Costo> lscentrocosto3 = this.centroCostoMapper.retornaCentroCosto3(LsC2);

                  for (_Centro_Costo LsC3 : lscentrocosto3) {
                     if (centro_costo.getLscentro_costo4() != null) {
                        List<_Centro_Costo> lscentrocosto4 = this.centroCostoMapper.retornaCentroCosto4(LsC3);
                        eliminarcc4_old = this.eliminarCentroCostos4(lscentrocosto4, centro_costo.getLscentro_costo4(), centro_costo.getNiveles());
                     }
                  }

                  eliminarcc3_old = this.eliminarCentroCostos3(lscentrocosto3, centro_costo.getLscentro_costo3(), centro_costo.getNiveles());
               }
            }

            eliminarcc2_old = this.eliminarCentroCostos2(e, centro_costo.getLscentro_costo2(), centro_costo.getNiveles());
         }

         if (centro_costo.getLsCuentaIngreso() != null) {
            for (int i = 0; i < centro_costo.getLsCuentaIngreso().size(); i++) {
               centro_costo.getLsCuentaIngreso().get(i).setId_centro_costo(centro_costo.getId_centro_costo());
               if (centro_costo.getLsCuentaIngreso().get(i).getId_centro_costo_cuentas() == null) {
                  if (centro_costo.getLsCuentaIngreso().get(i).getReporte1() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte1().equals("true")) {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte1("ER");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte1("1");
                  } else {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte1("--");
                  }

                  if (centro_costo.getLsCuentaIngreso().get(i).getReporte2() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte2().equals("true")) {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte2("Flujo");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte2("1");
                  } else {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte2("--");
                  }
               } else {
                  if (centro_costo.getLsCuentaIngreso().get(i).getReporte1() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte1().equals("ER")) {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte1("ER");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte1("1");
                  } else {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte1("--");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte1("");
                  }

                  if (centro_costo.getLsCuentaIngreso().get(i).getReporte2() != null && centro_costo.getLsCuentaIngreso().get(i).getReporte2().equals("Flujo")) {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte2("Flujo");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte2("1");
                  } else {
                     centro_costo.getLsCuentaIngreso().get(i).setReporte2("--");
                     centro_costo.getLsCuentaIngreso().get(i).setTipo_comportamiento_reporte2("");
                  }
               }
            }

            for (int e = 0; e < centro_costo.getLsCuentaIngreso().size(); e++) {
               centro_costo.getLsCuentaIngreso().get(e).setNiveles(centro_costo.getNiveles());
               valccc = this.centroCostoMapper.insertarCentro_Costo_Cuenta(centro_costo.getLsCuentaIngreso().get(e));
            }
         }

         if (centro_costo.getLsCuentaEgreso() != null) {
            for (int ix = 0; ix < centro_costo.getLsCuentaEgreso().size(); ix++) {
               centro_costo.getLsCuentaEgreso().get(ix).setId_centro_costo(centro_costo.getId_centro_costo());
               if (centro_costo.getLsCuentaEgreso().get(ix).getId_centro_costo_cuentas() == null) {
                  if (centro_costo.getLsCuentaEgreso().get(ix).getReporte1() != null && centro_costo.getLsCuentaEgreso().get(ix).getReporte1().equals("true")) {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte1("ER");
                     centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte1("1");
                  } else {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte1("--");
                  }

                  if (centro_costo.getLsCuentaEgreso().get(ix).getReporte2() != null && centro_costo.getLsCuentaEgreso().get(ix).getReporte2().equals("true")) {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte2("Flujo");
                     if (centro_costo.getLsCuentaEgreso().get(ix).getTipo_comportamiento_reporte2() == null) {
                        centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte2("1");
                     }
                  } else {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte2("--");
                     centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte2(null);
                  }
               } else {
                  if (centro_costo.getLsCuentaEgreso().get(ix).getReporte1() != null && centro_costo.getLsCuentaEgreso().get(ix).getReporte1().equals("ER")) {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte1("ER");
                     centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte1("1");
                  } else {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte1("--");
                     centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte1("");
                  }

                  if (centro_costo.getLsCuentaEgreso().get(ix).getReporte2() != null && centro_costo.getLsCuentaEgreso().get(ix).getReporte2().equals("Flujo")) {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte2("Flujo");
                     if (centro_costo.getLsCuentaEgreso().get(ix).getTipo_comportamiento_reporte2() == null) {
                        centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte2("1");
                     }
                  } else {
                     centro_costo.getLsCuentaEgreso().get(ix).setReporte2("--");
                     centro_costo.getLsCuentaEgreso().get(ix).setTipo_comportamiento_reporte2("");
                  }
               }
            }

            for (int e = 0; e < centro_costo.getLsCuentaEgreso().size(); e++) {
               centro_costo.getLsCuentaEgreso().get(e).setNiveles(centro_costo.getNiveles());
               valccc = this.centroCostoMapper.insertarCentro_Costo_Cuenta(centro_costo.getLsCuentaEgreso().get(e));
            }
         }

         return valcc;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCentro_Costo. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentro_Costo2() {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentro_Costo2();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listarCentro_Costo2. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public Integer insertarCentro_Costo2(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer valcc2 = 0;
      Integer valI = 0;
      Integer valE = 0;

      try {
         valcc = this.centroCostoMapper.insertarCentro_Costo(centro_costo);
         if (centro_costo.getLscentro_costo2() != null) {
            for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
               LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
               valcc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
               if (LsC2.getLsCuentaIngreso() != null) {
                  for (_Centro_Costo_Cuenta ObjI : LsC2.getLsCuentaIngreso()) {
                     ObjI.setId_centro_costo(LsC2.getId_centro_costo_2());
                     if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                        ObjI.setReporte1("ER");
                        ObjI.setTipo_comportamiento_reporte1("1");
                     } else {
                        ObjI.setReporte1("--");
                     }

                     if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                        ObjI.setReporte2("Flujo");
                        ObjI.setTipo_comportamiento_reporte2("1");
                     } else {
                        ObjI.setReporte2("--");
                     }

                     ObjI.setNiveles(centro_costo.getNiveles());
                     valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                  }
               }

               if (LsC2.getLsCuentaEgreso() != null) {
                  for (_Centro_Costo_Cuenta ObjE : LsC2.getLsCuentaEgreso()) {
                     ObjE.setId_centro_costo(LsC2.getId_centro_costo_2());
                     if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                        ObjE.setReporte1("ER");
                        ObjE.setTipo_comportamiento_reporte1("1");
                     } else {
                        ObjE.setReporte1("--");
                     }

                     if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                        ObjE.setReporte2("Flujo");
                        if (ObjE.getTipo_comportamiento_reporte2() == null) {
                           ObjE.setTipo_comportamiento_reporte2("1");
                        }
                     } else {
                        ObjE.setReporte2("--");
                        ObjE.setTipo_comportamiento_reporte2(null);
                     }

                     ObjE.setNiveles(centro_costo.getNiveles());
                     valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                  }
               }
            }
         }

         return valcc;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " insertarCentro_Costo2. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public Integer actualizarCentro_Costo2(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer actualizar = 0;
      Integer delete = 0;
      Integer registro_centro_cts = 0;
      Integer eliminarcc2_old = 0;
      Integer valcc2 = 0;
      Integer valI = 0;
      Integer valE = 0;
      new ArrayList();

      try {
         valcc = this.centroCostoMapper.actualizarCentro_Costo(centro_costo);
         if (centro_costo.getLscentro_costo2() != null) {
            List<_Centro_Costo> lscentrocosto2 = this.centroCostoMapper.retornaCentroCosto2(centro_costo);
            eliminarcc2_old = this.eliminarCentroCostos2(lscentrocosto2, centro_costo.getLscentro_costo2(), centro_costo.getNiveles());

            for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
               if (LsC2.getId_centro_costo_2() != null) {
                  actualizar = this.centroCostoMapper.actualizarCentro_Costo2(LsC2);
                  LsC2.setId_centro_costo(LsC2.getId_centro_costo_2());
                  LsC2.setNiveles(centro_costo.getNiveles());
                  delete = this.centroCostoMapper.deleteCentro_Costo_Cuenta(LsC2);
                  if (LsC2.getLsCuentaIngreso() != null) {
                     for (_Centro_Costo_Cuenta ObjI : LsC2.getLsCuentaIngreso()) {
                        ObjI.setId_centro_costo(LsC2.getId_centro_costo_2());
                        if (ObjI.getId_centro_costo_cuentas() == null) {
                           if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                              ObjI.setReporte1("ER");
                              ObjI.setTipo_comportamiento_reporte1("1");
                           } else {
                              ObjI.setReporte1("--");
                           }

                           if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                              ObjI.setReporte2("Flujo");
                              ObjI.setTipo_comportamiento_reporte2("1");
                           } else {
                              ObjI.setReporte2("--");
                           }
                        } else {
                           if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("ER")) {
                              ObjI.setReporte1("ER");
                              ObjI.setTipo_comportamiento_reporte1("1");
                           } else {
                              ObjI.setReporte1("--");
                              ObjI.setTipo_comportamiento_reporte1("");
                           }

                           if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("Flujo")) {
                              ObjI.setReporte2("Flujo");
                              ObjI.setTipo_comportamiento_reporte2("1");
                           } else {
                              ObjI.setReporte2("--");
                              ObjI.setTipo_comportamiento_reporte2("");
                           }
                        }

                        ObjI.setNiveles(centro_costo.getNiveles());
                        registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                        if (registro_centro_cts <= 0) {
                           throw new RuntimeException();
                        }
                     }
                  }

                  if (LsC2.getLsCuentaEgreso() != null) {
                     for (int i = 0; i < LsC2.getLsCuentaEgreso().size(); i++) {
                        LsC2.getLsCuentaEgreso().get(i).setId_centro_costo(LsC2.getId_centro_costo_2());
                        if (LsC2.getLsCuentaEgreso().get(i).getId_centro_costo_cuentas() == null) {
                           if (LsC2.getLsCuentaEgreso().get(i).getReporte1() != null && LsC2.getLsCuentaEgreso().get(i).getReporte1().equals("true")) {
                              LsC2.getLsCuentaEgreso().get(i).setReporte1("ER");
                              LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                           } else {
                              LsC2.getLsCuentaEgreso().get(i).setReporte1("--");
                           }

                           if (LsC2.getLsCuentaEgreso().get(i).getReporte2() != null && LsC2.getLsCuentaEgreso().get(i).getReporte2().equals("true")) {
                              LsC2.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                              if (LsC2.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                 LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                              }
                           } else {
                              LsC2.getLsCuentaEgreso().get(i).setReporte2("--");
                              LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2(null);
                           }
                        } else {
                           if (LsC2.getLsCuentaEgreso().get(i).getReporte1() != null && LsC2.getLsCuentaEgreso().get(i).getReporte1().equals("ER")) {
                              LsC2.getLsCuentaEgreso().get(i).setReporte1("ER");
                              LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                           } else {
                              LsC2.getLsCuentaEgreso().get(i).setReporte1("--");
                              LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("");
                           }

                           if (LsC2.getLsCuentaEgreso().get(i).getReporte2() != null && LsC2.getLsCuentaEgreso().get(i).getReporte2().equals("Flujo")) {
                              LsC2.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                              if (LsC2.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                 LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                              }
                           } else {
                              LsC2.getLsCuentaEgreso().get(i).setReporte2("--");
                              LsC2.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("");
                           }
                        }

                        LsC2.getLsCuentaEgreso().get(i).setNiveles(centro_costo.getNiveles());
                        registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(LsC2.getLsCuentaEgreso().get(i));
                        if (registro_centro_cts <= 0) {
                           throw new RuntimeException();
                        }
                     }
                  }
               } else {
                  LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
                  valcc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
                  if (valcc2 <= 0) {
                     throw new RuntimeException();
                  }

                  if (LsC2.getLsCuentaIngreso() != null) {
                     for (_Centro_Costo_Cuenta ObjI : LsC2.getLsCuentaIngreso()) {
                        ObjI.setId_centro_costo(LsC2.getId_centro_costo_2());
                        if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                           ObjI.setReporte1("ER");
                           ObjI.setTipo_comportamiento_reporte1("1");
                        } else {
                           ObjI.setReporte1("--");
                        }

                        if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                           ObjI.setReporte2("Flujo");
                           ObjI.setTipo_comportamiento_reporte2("1");
                        } else {
                           ObjI.setReporte2("--");
                        }

                        ObjI.setNiveles(centro_costo.getNiveles());
                        valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                        if (valI <= 0) {
                           throw new RuntimeException();
                        }
                     }
                  }

                  if (LsC2.getLsCuentaEgreso() != null) {
                     for (_Centro_Costo_Cuenta ObjE : LsC2.getLsCuentaEgreso()) {
                        ObjE.setId_centro_costo(LsC2.getId_centro_costo_2());
                        if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                           ObjE.setReporte1("ER");
                           ObjE.setTipo_comportamiento_reporte1("1");
                        } else {
                           ObjE.setReporte1("--");
                        }

                        if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                           ObjE.setReporte2("Flujo");
                           if (ObjE.getTipo_comportamiento_reporte2() == null) {
                              ObjE.setTipo_comportamiento_reporte2("1");
                           }
                        } else {
                           ObjE.setReporte2("--");
                           ObjE.setTipo_comportamiento_reporte2(null);
                        }

                        ObjE.setNiveles(centro_costo.getNiveles());
                        valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                        if (valE <= 0) {
                           throw new RuntimeException();
                        }
                     }
                  }
               }
            }
         } else {
            eliminarcc2_old = this.centroCostoMapper.deleteCentro_Costo2PorCC1(centro_costo);
         }

         return valcc;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCentro_Costo2. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   private Integer eliminarCentroCostos2(List<_Centro_Costo> lscc2old, List<_Centro_Costo> lscc2new, Integer nivelPadre) {
      Integer eliminadocc2 = 0;
      Integer eliminadocta = 0;

      for (_Centro_Costo cc2_old : lscc2old) {
         for (_Centro_Costo cc2_new : lscc2new) {
            if (cc2_new.getId_centro_costo_2() != null && cc2_new.getId_centro_costo_2() == cc2_old.getId_centro_costo_2()) {
               cc2_old.setExiste(true);
               break;
            }
         }
      }

      for (_Centro_Costo cc2_old : lscc2old) {
         if (cc2_old.getExiste() == null || !cc2_old.getExiste()) {
            cc2_old.setId_centro_costo(cc2_old.getId_centro_costo_2());
            cc2_old.setNiveles(nivelPadre);
            if (cc2_old.getNiveles() == 1) {
               eliminadocta = this.centroCostoMapper.deleteCentro_Costo_CuentaNvl1(cc2_old);
            }

            eliminadocta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc2_old);
            eliminadocc2 = this.centroCostoMapper.deleteCentro_Costo2(cc2_old);
         }
      }

      return eliminadocc2;
   }

   @Override
   public List<_Centro_Costo> listarCentro_Costo3() {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentro_Costo3();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listarCentro_Costo3. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public Integer insertarCentro_Costo3(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer valcc2 = 0;
      Integer valcc3 = 0;
      Integer valI = 0;
      Integer valE = 0;

      try {
         valcc = this.centroCostoMapper.insertarCentro_Costo(centro_costo);
         if (valcc <= 0) {
            throw new RuntimeException();
         } else {
            if (centro_costo.getLscentro_costo2() != null) {
               for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
                  LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
                  valcc2 = 0;
                  valcc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
                  if (valcc2 <= 0) {
                     throw new RuntimeException();
                  }

                  if (LsC2.getLscentro_costo3() != null) {
                     for (_Centro_Costo LsC3 : LsC2.getLscentro_costo3()) {
                        LsC3.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                        valcc3 = 0;
                        valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3);
                        if (valcc3 <= 0) {
                           throw new RuntimeException();
                        }

                        if (LsC3.getLsCuentaIngreso() != null) {
                           for (_Centro_Costo_Cuenta ObjI : LsC3.getLsCuentaIngreso()) {
                              ObjI.setId_centro_costo(LsC3.getId_centro_costo_3());
                              if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                 ObjI.setReporte1("ER");
                                 ObjI.setTipo_comportamiento_reporte1("1");
                              } else {
                                 ObjI.setReporte1("--");
                              }

                              if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                 ObjI.setReporte2("Flujo");
                                 ObjI.setTipo_comportamiento_reporte2("1");
                              } else {
                                 ObjI.setReporte2("--");
                              }

                              valI = 0;
                              ObjI.setNiveles(centro_costo.getNiveles());
                              valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                              if (valI <= 0) {
                                 throw new RuntimeException();
                              }
                           }
                        }

                        if (LsC3.getLsCuentaEgreso() != null) {
                           for (_Centro_Costo_Cuenta ObjE : LsC3.getLsCuentaEgreso()) {
                              ObjE.setId_centro_costo(LsC3.getId_centro_costo_3());
                              if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                 ObjE.setReporte1("ER");
                                 ObjE.setTipo_comportamiento_reporte1("1");
                              } else {
                                 ObjE.setReporte1("--");
                              }

                              if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                 ObjE.setReporte2("Flujo");
                                 if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                    ObjE.setTipo_comportamiento_reporte2("1");
                                 }
                              } else {
                                 ObjE.setReporte2("--");
                                 ObjE.setTipo_comportamiento_reporte2(null);
                              }

                              valE = 0;
                              ObjE.setNiveles(centro_costo.getNiveles());
                              valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                              if (valE <= 0) {
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }

            return valcc;
         }
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " insertarCentro_Costo3. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public Integer actualizarCentro_Costo3(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer actualizar = 0;
      Integer delete = 0;
      Integer registro_centro_cts = 0;
      Integer registro_cc2 = 0;
      Integer valcc2 = 0;
      Integer eliminarcc2_old = 0;
      Integer eliminarcc3_old = 0;
      Integer valcc3 = 0;
      Integer valI = 0;
      Integer valE = 0;
      new ArrayList();
      new ArrayList();

      try {
         valcc = this.centroCostoMapper.actualizarCentro_Costo(centro_costo);
         if (centro_costo.getLscentro_costo2() != null) {
            List<_Centro_Costo> lscentrocosto2 = this.centroCostoMapper.retornaCentroCosto2(centro_costo);
            eliminarcc2_old = this.eliminarCentroCostos2(lscentrocosto2, centro_costo.getLscentro_costo2(), centro_costo.getNiveles());

            for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
               if (LsC2.getId_centro_costo_2() != null) {
                  actualizar = this.centroCostoMapper.actualizarCentro_Costo2(LsC2);
                  if (LsC2.getLscentro_costo3() != null) {
                     List<_Centro_Costo> lscentrocosto3 = this.centroCostoMapper.retornaCentroCosto3(LsC2);
                     eliminarcc3_old = this.eliminarCentroCostos3(lscentrocosto3, LsC2.getLscentro_costo3(), centro_costo.getNiveles());

                     for (_Centro_Costo LsC3 : LsC2.getLscentro_costo3()) {
                        if (LsC3.getId_centro_costo_3() == null) {
                           LsC3.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                           valcc3 = 0;
                           valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3);
                           if (valcc3 <= 0) {
                              throw new RuntimeException();
                           }

                           if (LsC3.getLsCuentaIngreso() != null) {
                              for (_Centro_Costo_Cuenta ObjI : LsC3.getLsCuentaIngreso()) {
                                 ObjI.setId_centro_costo(LsC3.getId_centro_costo_3());
                                 if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                    ObjI.setReporte1("ER");
                                    ObjI.setTipo_comportamiento_reporte1("1");
                                 } else {
                                    ObjI.setReporte1("--");
                                 }

                                 if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                    ObjI.setReporte2("Flujo");
                                    ObjI.setTipo_comportamiento_reporte2("1");
                                 } else {
                                    ObjI.setReporte2("--");
                                 }

                                 valI = 0;
                                 ObjI.setNiveles(centro_costo.getNiveles());
                                 valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                 if (valI <= 0) {
                                    throw new RuntimeException();
                                 }
                              }
                           }

                           if (LsC3.getLsCuentaEgreso() != null) {
                              for (_Centro_Costo_Cuenta ObjE : LsC3.getLsCuentaEgreso()) {
                                 ObjE.setId_centro_costo(LsC3.getId_centro_costo_3());
                                 if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                    ObjE.setReporte1("ER");
                                    ObjE.setTipo_comportamiento_reporte1("1");
                                 } else {
                                    ObjE.setReporte1("--");
                                 }

                                 if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                    ObjE.setReporte2("Flujo");
                                    if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                       ObjE.setTipo_comportamiento_reporte2("1");
                                    }
                                 } else {
                                    ObjE.setReporte2("--");
                                    ObjE.setTipo_comportamiento_reporte2(null);
                                 }

                                 valE = 0;
                                 ObjE.setNiveles(centro_costo.getNiveles());
                                 valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                                 if (valE <= 0) {
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        } else {
                           valcc3 = 0;
                           valcc3 = this.centroCostoMapper.actualizarCentro_Costo3(LsC3);
                           LsC3.setId_centro_costo(LsC3.getId_centro_costo_3());
                           LsC3.setNiveles(centro_costo.getNiveles());
                           delete = this.centroCostoMapper.deleteCentro_Costo_Cuenta(LsC3);
                           if (LsC3.getLsCuentaIngreso() != null) {
                              for (_Centro_Costo_Cuenta ObjI : LsC3.getLsCuentaIngreso()) {
                                 ObjI.setId_centro_costo(LsC3.getId_centro_costo_3());
                                 if (ObjI.getId_centro_costo_cuentas() == null) {
                                    if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                       ObjI.setReporte1("ER");
                                       ObjI.setTipo_comportamiento_reporte1("1");
                                    } else {
                                       ObjI.setReporte1("--");
                                    }

                                    if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                       ObjI.setReporte2("Flujo");
                                       ObjI.setTipo_comportamiento_reporte2("1");
                                    } else {
                                       ObjI.setReporte2("--");
                                    }
                                 } else {
                                    if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("ER")) {
                                       ObjI.setReporte1("ER");
                                       ObjI.setTipo_comportamiento_reporte1("1");
                                    } else {
                                       ObjI.setReporte1("--");
                                       ObjI.setTipo_comportamiento_reporte1("");
                                    }

                                    if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("Flujo")) {
                                       ObjI.setReporte2("Flujo");
                                       ObjI.setTipo_comportamiento_reporte2("1");
                                    } else {
                                       ObjI.setReporte2("--");
                                       ObjI.setTipo_comportamiento_reporte2("");
                                    }
                                 }

                                 ObjI.setNiveles(centro_costo.getNiveles());
                                 registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                 if (registro_centro_cts <= 0) {
                                    throw new RuntimeException();
                                 }
                              }
                           }

                           if (LsC3.getLsCuentaEgreso() != null) {
                              for (int i = 0; i < LsC3.getLsCuentaEgreso().size(); i++) {
                                 LsC3.setId_centro_costo(LsC3.getId_centro_costo_3());
                                 if (LsC3.getLsCuentaEgreso().get(i).getId_centro_costo_cuentas() == null) {
                                    LsC3.getLsCuentaEgreso().get(i).setId_centro_costo(LsC3.getId_centro_costo_3());
                                    if (LsC3.getLsCuentaEgreso().get(i).getReporte1() != null && LsC3.getLsCuentaEgreso().get(i).getReporte1().equals("true")) {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte1("ER");
                                       LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                                    } else {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte1("--");
                                    }

                                    if (LsC3.getLsCuentaEgreso().get(i).getReporte2() != null && LsC3.getLsCuentaEgreso().get(i).getReporte2().equals("true")) {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                                       if (LsC3.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                          LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                                       }
                                    } else {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte2("--");
                                       LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2(null);
                                    }
                                 } else {
                                    if (LsC3.getLsCuentaEgreso().get(i).getReporte1() != null && LsC3.getLsCuentaEgreso().get(i).getReporte1().equals("ER")) {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte1("ER");
                                       LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                                    } else {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte1("--");
                                       LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("");
                                    }

                                    if (LsC3.getLsCuentaEgreso().get(i).getReporte2() != null && LsC3.getLsCuentaEgreso().get(i).getReporte2().equals("Flujo")) {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                                       if (LsC3.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                          LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                                       }
                                    } else {
                                       LsC3.getLsCuentaEgreso().get(i).setReporte2("--");
                                       LsC3.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("");
                                    }
                                 }

                                 LsC3.getLsCuentaEgreso().get(i).setNiveles(centro_costo.getNiveles());
                                 registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(LsC3.getLsCuentaEgreso().get(i));
                                 if (registro_centro_cts <= 0) {
                                    throw new RuntimeException();
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     eliminarcc3_old = this.centroCostoMapper.deleteCentro_Costo3PorCC2(LsC2);
                  }
               } else {
                  LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
                  registro_cc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
                  if (registro_cc2 <= 0) {
                     throw new RuntimeException();
                  }

                  if (LsC2.getLscentro_costo3() != null) {
                     for (_Centro_Costo LsC3x : LsC2.getLscentro_costo3()) {
                        LsC3x.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                        valcc3 = 0;
                        valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3x);
                        if (valcc3 <= 0) {
                           throw new RuntimeException();
                        }

                        if (LsC3x.getLsCuentaIngreso() != null) {
                           for (_Centro_Costo_Cuenta ObjI : LsC3x.getLsCuentaIngreso()) {
                              ObjI.setId_centro_costo(LsC3x.getId_centro_costo_3());
                              if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                 ObjI.setReporte1("ER");
                                 ObjI.setTipo_comportamiento_reporte1("1");
                              } else {
                                 ObjI.setReporte1("--");
                              }

                              if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                 ObjI.setReporte2("Flujo");
                                 ObjI.setTipo_comportamiento_reporte2("1");
                              } else {
                                 ObjI.setReporte2("--");
                              }

                              valI = 0;
                              ObjI.setNiveles(centro_costo.getNiveles());
                              valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                              if (valI <= 0) {
                                 throw new RuntimeException();
                              }
                           }
                        }

                        if (LsC3x.getLsCuentaEgreso() != null) {
                           for (_Centro_Costo_Cuenta ObjE : LsC3x.getLsCuentaEgreso()) {
                              ObjE.setId_centro_costo(LsC3x.getId_centro_costo_3());
                              if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                 ObjE.setReporte1("ER");
                                 ObjE.setTipo_comportamiento_reporte1("1");
                              } else {
                                 ObjE.setReporte1("--");
                              }

                              if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                 ObjE.setReporte2("Flujo");
                                 ObjE.setTipo_comportamiento_reporte2("1");
                                 if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                    ObjE.setTipo_comportamiento_reporte2("1");
                                 }
                              } else {
                                 ObjE.setReporte2("--");
                                 ObjE.setTipo_comportamiento_reporte2(null);
                              }

                              valE = 0;
                              ObjE.setNiveles(centro_costo.getNiveles());
                              valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                              if (valE <= 0) {
                                 throw new RuntimeException();
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            eliminarcc2_old = this.centroCostoMapper.deleteCentro_Costo2PorCC1(centro_costo);
         }

         return valcc;
      } catch (Exception var21) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCentro_Costo3. ERROR : " + var21.getMessage());
         throw var21;
      }
   }

   private Integer eliminarCentroCostos3(List<_Centro_Costo> lscc3old, List<_Centro_Costo> lscc3new, Integer nivelPadre) {
      Integer eliminadocc3 = 0;
      Integer eliminadocta = 0;

      for (_Centro_Costo cc3_old : lscc3old) {
         for (_Centro_Costo cc3_new : lscc3new) {
            if (cc3_new.getId_centro_costo_3() != null && cc3_new.getId_centro_costo_3() == cc3_old.getId_centro_costo_3()) {
               cc3_old.setExiste(true);
               break;
            }
         }
      }

      for (_Centro_Costo cc3_old : lscc3old) {
         if (cc3_old.getExiste() == null || !cc3_old.getExiste()) {
            cc3_old.setId_centro_costo(cc3_old.getId_centro_costo_3());
            cc3_old.setNiveles(nivelPadre);
            if (cc3_old.getNiveles() == 1) {
               eliminadocta = this.centroCostoMapper.deleteCentro_Costo_CuentaNvl1(cc3_old);
            }

            eliminadocta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc3_old);
            eliminadocc3 = this.centroCostoMapper.deleteCentro_Costo3(cc3_old);
         }
      }

      return eliminadocc3;
   }

   @Override
   public Integer insertarCentro_Costo4(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer valcc2 = 0;
      Integer valcc3 = 0;
      Integer valcc4 = 0;
      Integer valI = 0;
      Integer valE = 0;

      try {
         valcc = this.centroCostoMapper.insertarCentro_Costo(centro_costo);
         if (valcc <= 0) {
            throw new RuntimeException();
         } else {
            if (centro_costo.getLscentro_costo2() != null) {
               for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
                  LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
                  valcc2 = 0;
                  valcc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
                  if (valcc2 <= 0) {
                     throw new RuntimeException();
                  }

                  if (LsC2.getLscentro_costo3() != null) {
                     for (_Centro_Costo LsC3 : LsC2.getLscentro_costo3()) {
                        LsC3.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                        valcc3 = 0;
                        valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3);
                        if (valcc3 <= 0) {
                           throw new RuntimeException();
                        }

                        if (LsC3.getLscentro_costo4() != null) {
                           for (_Centro_Costo LsC4 : LsC3.getLscentro_costo4()) {
                              LsC4.setId_centro_costo_3(LsC3.getId_centro_costo_3());
                              valcc4 = 0;
                              valcc4 = this.centroCostoMapper.insertarCentro_Costo4(LsC4);
                              if (LsC4.getLsCuentaIngreso() != null) {
                                 for (_Centro_Costo_Cuenta ObjI : LsC4.getLsCuentaIngreso()) {
                                    ObjI.setId_centro_costo(LsC4.getId_centro_costo_4());
                                    if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                       ObjI.setReporte1("ER");
                                       ObjI.setTipo_comportamiento_reporte1("1");
                                    } else {
                                       ObjI.setReporte1("--");
                                    }

                                    if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                       ObjI.setReporte2("Flujo");
                                       ObjI.setTipo_comportamiento_reporte2("1");
                                    } else {
                                       ObjI.setReporte2("--");
                                    }

                                    valI = 0;
                                    ObjI.setNiveles(centro_costo.getNiveles());
                                    valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                    if (valI <= 0) {
                                       throw new RuntimeException();
                                    }
                                 }
                              }

                              if (LsC4.getLsCuentaEgreso() != null) {
                                 for (_Centro_Costo_Cuenta ObjE : LsC4.getLsCuentaEgreso()) {
                                    ObjE.setId_centro_costo(LsC4.getId_centro_costo_4());
                                    if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                       ObjE.setReporte1("ER");
                                       ObjE.setTipo_comportamiento_reporte1("1");
                                    } else {
                                       ObjE.setReporte1("--");
                                    }

                                    if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                       ObjE.setReporte2("Flujo");
                                       if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                          ObjE.setTipo_comportamiento_reporte2("1");
                                       }
                                    } else {
                                       ObjE.setReporte2("--");
                                       ObjE.setTipo_comportamiento_reporte2(null);
                                    }

                                    valE = 0;
                                    ObjE.setNiveles(centro_costo.getNiveles());
                                    valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                                    if (valE <= 0) {
                                       throw new RuntimeException();
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return valcc;
         }
      } catch (Exception var16) {
         LOG.error(this.getClass().getSimpleName() + " insertarCentro_Costo4. ERROR : " + var16.getMessage());
         throw var16;
      }
   }

   @Override
   public Integer actualizarCentro_Costo4(_Centro_Costo centro_costo) {
      Integer valcc = 0;
      Integer actualizar = 0;
      Integer delete = 0;
      Integer registro_centro_cts = 0;
      Integer registro_cc2 = 0;
      Integer valcc2 = 0;
      Integer valcc3 = 0;
      Integer valcc4 = 0;
      Integer valI = 0;
      Integer eliminarcc2_old = 0;
      Integer eliminarcc3_old = 0;
      Integer eliminarcc4_old = 0;
      Integer valE = 0;
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         valcc = this.centroCostoMapper.actualizarCentro_Costo(centro_costo);
         if (centro_costo.getLscentro_costo2() != null) {
            List<_Centro_Costo> lscentrocosto2 = this.centroCostoMapper.retornaCentroCosto2(centro_costo);

            for (_Centro_Costo LsC2 : centro_costo.getLscentro_costo2()) {
               eliminarcc2_old = this.eliminarCentroCostos2(lscentrocosto2, centro_costo.getLscentro_costo2(), centro_costo.getNiveles());
               if (LsC2.getId_centro_costo_2() == null) {
                  LsC2.setId_centro_costo(centro_costo.getId_centro_costo());
                  registro_cc2 = this.centroCostoMapper.insertarCentro_Costo2(LsC2);
                  if (registro_cc2 <= 0) {
                     throw new RuntimeException();
                  }

                  if (LsC2.getLscentro_costo3() != null) {
                     for (_Centro_Costo LsC3 : LsC2.getLscentro_costo3()) {
                        if (LsC3.getId_centro_costo_3() == null) {
                           LsC3.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                           valcc3 = 0;
                           valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3);
                           if (valcc3 <= 0) {
                              throw new RuntimeException();
                           }

                           if (LsC3.getLscentro_costo4() != null) {
                              for (_Centro_Costo LsC4 : LsC3.getLscentro_costo4()) {
                                 if (LsC4.getId_centro_costo_4() == null) {
                                    LsC4.setId_centro_costo_3(LsC3.getId_centro_costo_3());
                                    valcc4 = this.centroCostoMapper.insertarCentro_Costo4(LsC4);
                                    if (valcc4 <= 0) {
                                       throw new RuntimeException();
                                    }

                                    if (LsC4.getLsCuentaIngreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjI : LsC4.getLsCuentaIngreso()) {
                                          ObjI.setId_centro_costo(LsC4.getId_centro_costo_4());
                                          if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                             ObjI.setReporte1("ER");
                                             ObjI.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjI.setReporte1("--");
                                          }

                                          if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                             ObjI.setReporte2("Flujo");
                                             ObjI.setTipo_comportamiento_reporte2("1");
                                          } else {
                                             ObjI.setReporte2("--");
                                          }

                                          valI = 0;
                                          ObjI.setNiveles(centro_costo.getNiveles());
                                          valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                          if (valI <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }

                                    if (LsC4.getLsCuentaEgreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjE : LsC4.getLsCuentaEgreso()) {
                                          ObjE.setId_centro_costo(LsC4.getId_centro_costo_4());
                                          if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                             ObjE.setReporte1("ER");
                                             ObjE.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjE.setReporte1("--");
                                          }

                                          if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                             ObjE.setReporte2("Flujo");
                                             if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                                ObjE.setTipo_comportamiento_reporte2("1");
                                             }
                                          } else {
                                             ObjE.setReporte2("--");
                                             ObjE.setTipo_comportamiento_reporte2(null);
                                          }

                                          valE = 0;
                                          ObjE.setNiveles(centro_costo.getNiveles());
                                          valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                                          if (valE <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  valcc2 = 0;
                  valcc2 = this.centroCostoMapper.actualizarCentro_Costo2(LsC2);
                  if (LsC2.getLscentro_costo3() == null) {
                     eliminarcc3_old = this.centroCostoMapper.deleteCentro_Costo3PorCC2(LsC2);
                  } else {
                     List<_Centro_Costo> lscentrocosto3 = this.centroCostoMapper.retornaCentroCosto3(LsC2);
                     eliminarcc3_old = this.eliminarCentroCostos3(lscentrocosto3, LsC2.getLscentro_costo3(), centro_costo.getNiveles());

                     for (_Centro_Costo LsC3x : LsC2.getLscentro_costo3()) {
                        if (LsC3x.getId_centro_costo_3() == null) {
                           LsC3x.setId_centro_costo_2(LsC2.getId_centro_costo_2());
                           valcc3 = 0;
                           valcc3 = this.centroCostoMapper.insertarCentro_Costo3(LsC3x);
                           if (valcc3 <= 0) {
                              throw new RuntimeException();
                           }

                           if (LsC3x.getLscentro_costo4() != null) {
                              for (_Centro_Costo LsC4x : LsC3x.getLscentro_costo4()) {
                                 if (LsC4x.getId_centro_costo_4() == null) {
                                    LsC4x.setId_centro_costo_3(LsC3x.getId_centro_costo_3());
                                    valcc4 = 0;
                                    valcc4 = this.centroCostoMapper.insertarCentro_Costo4(LsC4x);
                                    if (valcc4 <= 0) {
                                       throw new RuntimeException();
                                    }

                                    if (LsC4x.getLsCuentaIngreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjI : LsC4x.getLsCuentaIngreso()) {
                                          ObjI.setId_centro_costo(LsC4x.getId_centro_costo_4());
                                          if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                             ObjI.setReporte1("ER");
                                             ObjI.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjI.setReporte1("--");
                                          }

                                          if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                             ObjI.setReporte2("Flujo");
                                             ObjI.setTipo_comportamiento_reporte2("1");
                                          } else {
                                             ObjI.setReporte2("--");
                                          }

                                          valI = 0;
                                          ObjI.setNiveles(centro_costo.getNiveles());
                                          valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                          if (valI <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }

                                    if (LsC4x.getLsCuentaEgreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjE : LsC4x.getLsCuentaEgreso()) {
                                          ObjE.setId_centro_costo(LsC4x.getId_centro_costo_4());
                                          if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                             ObjE.setReporte1("ER");
                                             ObjE.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjE.setReporte1("--");
                                          }

                                          if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                             ObjE.setReporte2("Flujo");
                                             if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                                ObjE.setTipo_comportamiento_reporte2("1");
                                             }
                                          } else {
                                             ObjE.setReporte2("--");
                                             ObjE.setTipo_comportamiento_reporte2(null);
                                          }

                                          valE = 0;
                                          ObjE.setNiveles(centro_costo.getNiveles());
                                          valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                                          if (valE <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           valcc3 = 0;
                           valcc3 = this.centroCostoMapper.actualizarCentro_Costo3(LsC3x);
                           if (LsC3x.getLscentro_costo4() == null) {
                              eliminarcc4_old = this.centroCostoMapper.deleteCentro_Costo4PorCC3(LsC3x);
                           } else {
                              List<_Centro_Costo> lscentrocosto4 = this.centroCostoMapper.retornaCentroCosto4(LsC3x);
                              eliminarcc4_old = this.eliminarCentroCostos4(lscentrocosto4, LsC3x.getLscentro_costo4(), centro_costo.getNiveles());

                              for (_Centro_Costo LsC4xx : LsC3x.getLscentro_costo4()) {
                                 if (LsC4xx.getId_centro_costo_4() == null) {
                                    LsC4xx.setId_centro_costo_3(LsC3x.getId_centro_costo_3());
                                    valcc4 = 0;
                                    valcc4 = this.centroCostoMapper.insertarCentro_Costo4(LsC4xx);
                                    if (valcc4 <= 0) {
                                       throw new RuntimeException();
                                    }

                                    if (LsC4xx.getLsCuentaIngreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjI : LsC4xx.getLsCuentaIngreso()) {
                                          ObjI.setId_centro_costo(LsC4xx.getId_centro_costo_4());
                                          if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                             ObjI.setReporte1("ER");
                                             ObjI.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjI.setReporte1("--");
                                          }

                                          if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                             ObjI.setReporte2("Flujo");
                                             ObjI.setTipo_comportamiento_reporte2("1");
                                          } else {
                                             ObjI.setReporte2("--");
                                          }

                                          valI = 0;
                                          ObjI.setNiveles(centro_costo.getNiveles());
                                          valI = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                          if (valI <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }

                                    if (LsC4xx.getLsCuentaEgreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjE : LsC4xx.getLsCuentaEgreso()) {
                                          ObjE.setId_centro_costo(LsC4xx.getId_centro_costo_4());
                                          if (ObjE.getReporte1() != null && ObjE.getReporte1().equals("true")) {
                                             ObjE.setReporte1("ER");
                                             ObjE.setTipo_comportamiento_reporte1("1");
                                          } else {
                                             ObjE.setReporte1("--");
                                          }

                                          if (ObjE.getReporte2() != null && ObjE.getReporte2().equals("true")) {
                                             ObjE.setReporte2("Flujo");
                                             if (ObjE.getTipo_comportamiento_reporte2() == null) {
                                                ObjE.setTipo_comportamiento_reporte2("1");
                                             }
                                          } else {
                                             ObjE.setReporte2("--");
                                             ObjE.setTipo_comportamiento_reporte2(null);
                                          }

                                          valE = 0;
                                          ObjE.setNiveles(centro_costo.getNiveles());
                                          valE = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjE);
                                          if (valE <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 } else {
                                    valcc4 = 0;
                                    valcc4 = this.centroCostoMapper.actualizarCentro_Costo4(LsC4xx);
                                    LsC4xx.setId_centro_costo(LsC4xx.getId_centro_costo_4());
                                    LsC4xx.setNiveles(centro_costo.getNiveles());
                                    delete = this.centroCostoMapper.deleteCentro_Costo_Cuenta(LsC4xx);
                                    if (LsC4xx.getLsCuentaIngreso() != null) {
                                       for (_Centro_Costo_Cuenta ObjI : LsC4xx.getLsCuentaIngreso()) {
                                          if (ObjI.getId_centro_costo_cuentas() == null) {
                                             ObjI.setId_centro_costo(LsC4xx.getId_centro_costo_4());
                                             if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("true")) {
                                                ObjI.setReporte1("ER");
                                                ObjI.setTipo_comportamiento_reporte1("1");
                                             } else {
                                                ObjI.setReporte1("--");
                                             }

                                             if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("true")) {
                                                ObjI.setReporte2("Flujo");
                                                ObjI.setTipo_comportamiento_reporte2("1");
                                             } else {
                                                ObjI.setReporte2("--");
                                             }
                                          } else {
                                             if (ObjI.getReporte1() != null && ObjI.getReporte1().equals("ER")) {
                                                ObjI.setReporte1("ER");
                                                ObjI.setTipo_comportamiento_reporte1("1");
                                             } else {
                                                ObjI.setReporte1("--");
                                                ObjI.setTipo_comportamiento_reporte1("");
                                             }

                                             if (ObjI.getReporte2() != null && ObjI.getReporte2().equals("Flujo")) {
                                                ObjI.setReporte2("Flujo");
                                                ObjI.setTipo_comportamiento_reporte2("1");
                                             } else {
                                                ObjI.setReporte2("--");
                                                ObjI.setTipo_comportamiento_reporte2("");
                                             }
                                          }

                                          ObjI.setNiveles(centro_costo.getNiveles());
                                          registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(ObjI);
                                          if (registro_centro_cts <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }

                                    if (LsC4xx.getLsCuentaEgreso() != null) {
                                       for (int i = 0; i < LsC4xx.getLsCuentaEgreso().size(); i++) {
                                          if (LsC4xx.getLsCuentaEgreso().get(i).getId_centro_costo_cuentas() == null) {
                                             LsC4xx.getLsCuentaEgreso().get(i).setId_centro_costo(LsC4xx.getId_centro_costo_4());
                                             if (LsC4xx.getLsCuentaEgreso().get(i).getReporte1() != null
                                                && LsC4xx.getLsCuentaEgreso().get(i).getReporte1().equals("true")) {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte1("ER");
                                                LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                                             } else {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte1("--");
                                             }

                                             if (LsC4xx.getLsCuentaEgreso().get(i).getReporte2() != null
                                                && LsC4xx.getLsCuentaEgreso().get(i).getReporte2().equals("true")) {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                                                if (LsC4xx.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                                   LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                                                }
                                             } else {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte2("--");
                                                LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2(null);
                                             }
                                          } else {
                                             if (LsC4xx.getLsCuentaEgreso().get(i).getReporte1() != null
                                                && LsC4xx.getLsCuentaEgreso().get(i).getReporte1().equals("ER")) {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte1("ER");
                                                LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("1");
                                             } else {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte1("--");
                                                LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte1("");
                                             }

                                             if (LsC4xx.getLsCuentaEgreso().get(i).getReporte2() != null
                                                && LsC4xx.getLsCuentaEgreso().get(i).getReporte2().equals("Flujo")) {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte2("Flujo");
                                                if (LsC4xx.getLsCuentaEgreso().get(i).getTipo_comportamiento_reporte2() == null) {
                                                   LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("1");
                                                }
                                             } else {
                                                LsC4xx.getLsCuentaEgreso().get(i).setReporte2("--");
                                                LsC4xx.getLsCuentaEgreso().get(i).setTipo_comportamiento_reporte2("");
                                             }
                                          }

                                          LsC4xx.getLsCuentaEgreso().get(i).setNiveles(centro_costo.getNiveles());
                                          registro_centro_cts = this.centroCostoMapper.insertarCentro_Costo_Cuenta(LsC4xx.getLsCuentaEgreso().get(i));
                                          if (registro_centro_cts <= 0) {
                                             throw new RuntimeException();
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            eliminarcc2_old = this.centroCostoMapper.deleteCentro_Costo2PorCC1(centro_costo);
         }

         return valcc;
      } catch (Exception var26) {
         LOG.error(this.getClass().getSimpleName() + " actualizarCentro_Costo4. ERROR : " + var26.getMessage());
         throw var26;
      }
   }

   private Integer eliminarCentroCostos4(List<_Centro_Costo> lscc4old, List<_Centro_Costo> lscc4new, Integer nivelPadre) {
      Integer eliminadocc4 = 0;
      Integer eliminadocta = 0;

      for (_Centro_Costo cc4_old : lscc4old) {
         for (_Centro_Costo cc4_new : lscc4new) {
            if (cc4_new.getId_centro_costo_4() != null && cc4_new.getId_centro_costo_4() == cc4_old.getId_centro_costo_4()) {
               cc4_old.setExiste(true);
               break;
            }
         }
      }

      for (_Centro_Costo cc4_old : lscc4old) {
         if (cc4_old.getExiste() == null || !cc4_old.getExiste()) {
            cc4_old.setId_centro_costo(cc4_old.getId_centro_costo_4());
            cc4_old.setNiveles(nivelPadre);
            if (cc4_old.getNiveles() == 1) {
               eliminadocta = this.centroCostoMapper.deleteCentro_Costo_CuentaNvl1(cc4_old);
            }

            eliminadocta = this.centroCostoMapper.deleteCentro_Costo_Cuenta(cc4_old);
            eliminadocc4 = this.centroCostoMapper.deleteCentro_Costo4(cc4_old);
         }
      }

      return eliminadocc4;
   }

   @Override
   public List<_Centro_Costo> lsCentroCostoxIdEmpres(_Centro_Costo _centro_costo) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listaCentroCostoxIdEmpres(_centro_costo);
      } catch (Exception var4) {
         System.out.println(this.getClass().getSimpleName() + " listaCentroCostoxIdEmpres. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listaCentroCostoxIdEmpresDA(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setCodigo_tipo_cc("5");
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listaCentroCostoxIdEmpresDA(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                              lsCuentaIngreso.add(cenCosCuen);
                           } else {
                              lsCuentaEgreso.add(cenCosCuen);
                           }
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listaCentroCostoxIdEmpresDA. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public Integer elminarCeCostoxIdCeCostoNivel(_Centro_Costo centro_costo) {
      Integer delete = 0;

      try {
         return this.centroCostoMapper.elminarCeCostoxIdCeCostoNivel(centro_costo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " elminarCeCostoxIdCeCostoNivel. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostos(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listarCentroCostos(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                              lsCuentaIngreso.add(cenCosCuen);
                           } else {
                              lsCuentaEgreso.add(cenCosCuen);
                           }
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostos. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosIngreso(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listarCentroCostosIngreso(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                              lsCuentaIngreso.add(cenCosCuen);
                           } else {
                              lsCuentaEgreso.add(cenCosCuen);
                           }
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosIngreso. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosEgresoProductora(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listarCentroCostosEgresoProductora(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                              lsCuentaIngreso.add(cenCosCuen);
                           } else {
                              lsCuentaEgreso.add(cenCosCuen);
                           }
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosEgresoProductora. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosEgresoServicios(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listarCentroCostosEgresoServicios(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                              lsCuentaIngreso.add(cenCosCuen);
                           } else {
                              lsCuentaEgreso.add(cenCosCuen);
                           }
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosEgresoServicios. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostosIngresosOperativos(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosIngresosOperativos(ccostos);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Centro_Costo centro_costo : lscentro_costo) {
            __DocumentoGemp documentoGemp = new __DocumentoGemp();
            new ArrayList();
            documentoGemp.setId_empresa(ccostos.getId_empresa());
            documentoGemp.setId_centro_costo(centro_costo.getId_centro_costo());
            documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
            documentoGemp.setCentro_costo_nivel(centro_costo.getNiveles());
            documentoGemp.setId_tipo_centro_costo(centro_costo.getId_tipo_centro_costo());
            Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoIngreso(documentoGemp);
            centro_costo.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Centro_Costo centro_costo : lscentro_costo) {
            for (int i = 0; i < centro_costo.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + centro_costo.getTotal_mesames()[i];
            }
         }

         if (lscentro_costo != null && lscentro_costo.size() > 0) {
            ((_Centro_Costo)lscentro_costo.get(0)).setTotal_meses(total_meses);
         } else {
            lscentro_costo.add(new _Centro_Costo());
            ((_Centro_Costo)lscentro_costo.get(0)).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lscentro_costo;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosIngresosOperativos. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostosEgresosOperativos(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);
         ccostos.setFiltro_tipo_centro_de_costo6(Constantes.codigoFiltroTipoCentroCostoSeis);
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosEgresosOperativos(ccostos);
         Integer[] lsorder = new Integer[]{6, 4, 3, 7};
         List<_Centro_Costo> lscentro_costo_aux = new ArrayList<>();

         for (Integer orden : lsorder) {
            for (_Centro_Costo cc_orden : lscentro_costo) {
               if (cc_orden.getId_tipo_centro_costo() == orden) {
                  lscentro_costo_aux.add(cc_orden);
               }
            }
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Centro_Costo centro_costo : lscentro_costo_aux) {
            __DocumentoGemp documentoGemp = new __DocumentoGemp();
            new ArrayList();
            documentoGemp.setId_empresa(centro_costo.getId_empresa());
            documentoGemp.setId_centro_costo(centro_costo.getId_centro_costo());
            documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
            documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
            documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
            documentoGemp.setCentro_costo_nivel(centro_costo.getNiveles());
            Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoEgreso(documentoGemp);
            centro_costo.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Centro_Costo centro_costo : lscentro_costo_aux) {
            for (int i = 0; i < centro_costo.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + centro_costo.getTotal_mesames()[i];
            }
         }

         if (lscentro_costo_aux != null && lscentro_costo_aux.size() > 0) {
            lscentro_costo_aux.get(0).setTotal_meses(total_meses);
         } else {
            lscentro_costo_aux.add(new _Centro_Costo());
            lscentro_costo_aux.get(0).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lscentro_costo_aux;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosEgresosOperativos. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosEgresosOperativosServicios(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosEgresosOperativosServicios(ccostos);
         Integer[] lsorder = new Integer[]{5, 4, 7};
         List<_Centro_Costo> lscentro_costo_aux = new ArrayList<>();

         for (Integer orden : lsorder) {
            for (_Centro_Costo cc_orden : lscentro_costo) {
               if (cc_orden.getId_tipo_centro_costo() == orden) {
                  lscentro_costo_aux.add(cc_orden);
               }
            }
         }

         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

         for (_Centro_Costo centro_costo : lscentro_costo_aux) {
            __DocumentoGemp documentoGemp = new __DocumentoGemp();
            new ArrayList();
            documentoGemp.setId_empresa(centro_costo.getId_empresa());
            documentoGemp.setId_centro_costo(centro_costo.getId_centro_costo());
            documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
            documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
            documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
            documentoGemp.setCentro_costo_nivel(centro_costo.getNiveles());
            Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoEgreso(documentoGemp);
            centro_costo.setTotal_mesames(total_mesames);
         }

         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Centro_Costo centro_costo : lscentro_costo_aux) {
            for (int i = 0; i < centro_costo.getTotal_mesames().length; i++) {
               total_meses[i] = total_meses[i] + centro_costo.getTotal_mesames()[i];
            }
         }

         if (lscentro_costo_aux != null && lscentro_costo_aux.size() > 0) {
            lscentro_costo_aux.get(0).setTotal_meses(total_meses);
         } else {
            lscentro_costo_aux.add(new _Centro_Costo());
            lscentro_costo_aux.get(0).setTotal_meses(new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0});
         }

         return lscentro_costo_aux;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosEgresosOperativosServicios. ERROR : " + var12.getMessage());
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

   @Override
   public List<_Centro_Costo> listarCentroCostosTipoVentaNivel1(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setCodigo_tipo_cc("5");
         List<_Centro_Costo> lsCcostos = this.centroCostoMapper.listaCentroCostoxIdEmpresDA(ccostos);
         if (lsCcostos.size() > 0) {
            for (_Centro_Costo cc : lsCcostos) {
               if (cc.getNiveles() == 1) {
                  new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                  List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                  cc.setUltimoNivel(true);
                  _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                  ccc.setId_centro_costo(cc.getId_centro_costo());
                  ccc.setCod_tipo_cuenta("CONSUMO");
                  List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostosCuentasConsumo(ccc);
                  if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                     for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                        _Cuenta c = new _Cuenta();
                        c.setId_cuenta(cenCosCuen.getId_cuenta());
                        c = this.cuentaMapper.listarCuentaPorId(c);
                        if (c != null) {
                           cenCosCuen.setCuenta(c);
                           cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                           if (cenCosCuen.getReporte1().equals("--")) {
                              cenCosCuen.setReporte1(null);
                           }

                           if (cenCosCuen.getReporte2().equals("--")) {
                              cenCosCuen.setReporte2(null);
                           }

                           lsCuentaEgreso.add(cenCosCuen);
                        }
                     }
                  }

                  cc.setLsCuentaIngreso(lsCuentaIngreso);
                  cc.setLsCuentaEgreso(lsCuentaEgreso);
                  cc.setUltimoNivel(true);
               } else {
                  cc.setUltimoNivel(false);
               }
            }
         }

         return lsCcostos;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel1. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosTipoVentaNivel2(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel2 = this.centroCostoMapper.listarCentroCostosNivel2(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel2) {
            new ArrayList();
            new ArrayList();
            cc.setNivelesPadre(ccostos.getNiveles());
            if (ccostos.getNiveles() == 2) {
               cc.setUltimoNivel(true);
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_2());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               ccc.setCod_tipo_cuenta("CONSUMO");
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostosCuentasConsumo(ccc);
               if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     lsCuentaEgreso.add(cenCosCuen);
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel2. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosTipoVentaNivel3(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel2 = this.centroCostoMapper.listarCentroCostosNivel3(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel2) {
            new ArrayList();
            new ArrayList();
            cc.setNivelesPadre(ccostos.getNivelesPadre());
            if (ccostos.getNivelesPadre() == 3) {
               cc.setUltimoNivel(true);
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_3());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               ccc.setCod_tipo_cuenta("CONSUMO");
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostosCuentasConsumo(ccc);
               if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     lsCuentaEgreso.add(cenCosCuen);
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel3. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosTipoVentaNivel4(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel4 = this.centroCostoMapper.listarCentroCostosNivel4(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel4) {
            new ArrayList();
            new ArrayList();
            if (ccostos.getNivelesPadre() == 4) {
               cc.setUltimoNivel(true);
               cc.setNivelesPadre(ccostos.getNivelesPadre());
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_4());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               ccc.setCod_tipo_cuenta("CONSUMO");
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostosCuentasConsumo(ccc);
               if (lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     lsCuentaEgreso.add(cenCosCuen);
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel4;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel4. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosNivel2(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel2 = this.centroCostoMapper.listarCentroCostosNivel2(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel2) {
            new ArrayList();
            new ArrayList();
            cc.setNivelesPadre(ccostos.getNiveles());
            if (ccostos.getNiveles() == 2) {
               cc.setUltimoNivel(true);
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_2());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
               if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                        lsCuentaIngreso.add(cenCosCuen);
                     } else {
                        lsCuentaEgreso.add(cenCosCuen);
                     }
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosNivel2. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosNivel3(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel2 = this.centroCostoMapper.listarCentroCostosNivel3(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel2) {
            new ArrayList();
            new ArrayList();
            cc.setNivelesPadre(ccostos.getNivelesPadre());
            if (ccostos.getNivelesPadre() == 3) {
               cc.setUltimoNivel(true);
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_3());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
               if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                        lsCuentaIngreso.add(cenCosCuen);
                     } else {
                        lsCuentaEgreso.add(cenCosCuen);
                     }
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel2;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosNivel3. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosNivel4(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCcostosNivel4 = this.centroCostoMapper.listarCentroCostosNivel4(ccostos);

         for (_Centro_Costo cc : lsCcostosNivel4) {
            new ArrayList();
            new ArrayList();
            if (ccostos.getNivelesPadre() == 4) {
               cc.setUltimoNivel(true);
               cc.setNivelesPadre(ccostos.getNivelesPadre());
               _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
               ccc.setId_centro_costo(cc.getId_centro_costo_4());
               new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
               List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
               if (lsCcostosCuentas.size() > 0) {
                  for (_Centro_Costo_Cuenta cenCosCuen : lsCcostosCuentas) {
                     _Cuenta c = new _Cuenta();
                     c.setId_cuenta(cenCosCuen.getId_cuenta());
                     c = this.cuentaMapper.listarCuentaPorId(c);
                     cenCosCuen.setCuenta(c);
                     cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                     if (cenCosCuen.getReporte1().equals("--")) {
                        cenCosCuen.setReporte1(null);
                     }

                     if (cenCosCuen.getReporte2().equals("--")) {
                        cenCosCuen.setReporte2(null);
                     }

                     if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                        lsCuentaIngreso.add(cenCosCuen);
                     } else {
                        lsCuentaEgreso.add(cenCosCuen);
                     }
                  }
               }

               cc.setLsCuentaIngreso(lsCuentaIngreso);
               cc.setLsCuentaEgreso(lsCuentaEgreso);
            } else {
               cc.setUltimoNivel(false);
            }
         }

         return lsCcostosNivel4;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosNivel4. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   @Override
   public List<_Centro_Costo> retornaListaCosto(_Centro_Costo costos) {
      new ArrayList();
      new ArrayList();

      try {
         costos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         costos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lsCCporTipo = this.centroCostoMapper.retornaListaCosto(costos);

         for (_Centro_Costo cc : lsCCporTipo) {
            switch (cc.getNiveles()) {
               case 2:
                  List<_Centro_Costo> var8 = this.listarCentroCostos2(cc);
                  break;
               case 3:
                  List<_Centro_Costo> var7 = this.listarCentroCostos3(cc);
                  break;
               case 4:
                  List<_Centro_Costo> lsCCHijos = this.listarCentroCostos4(cc);
            }
         }

         return lsCCporTipo;
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " retornaListaCosto. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostos1(_Centro_Costo costos) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentroCostos1(costos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostos1. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostos2(_Centro_Costo costos) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentroCostos2(costos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostos2. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostos3(_Centro_Costo costos) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentroCostos3(costos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostos3. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostos4(_Centro_Costo costos) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listarCentroCostos4(costos);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostos4. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<_Centro_Costo> listaCentroCostoxTipo(_Centro_Costo centrocosto) {
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<_Centro_Costo> lsCentroCosto = this.centroCostoMapper.listaCentroCostoxTipo(centrocosto);
         if (lsCentroCosto.size() > 0) {
            for (_Centro_Costo cc : lsCentroCosto) {
               switch (cc.getNiveles()) {
                  case 1:
                     new ArrayList();
                     List<_Centro_Costo_Cuenta> var25 = new ArrayList();
                     List<_Centro_Costo_Cuenta> var22 = new ArrayList();
                     cc.setUltimoNivel(true);
                     _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                     ccc.setId_centro_costo(cc.getId_centro_costo());
                     List<_Centro_Costo_Cuenta> var28 = this.centroCostosCuentasMapper.listarCentroCostos(ccc);
                     if (var28 != null && var28.size() > 0) {
                        for (_Centro_Costo_Cuenta cenCosCuenxx : var28) {
                           _Cuenta c = new _Cuenta();
                           c.setId_cuenta(cenCosCuenxx.getId_cuenta());
                           c = this.cuentaMapper.listarCuentaPorId(c);
                           if (c != null) {
                              cenCosCuenxx.setCuenta(c);
                              cenCosCuenxx.setDescripcion_cuenta(c.getDescripcion_cuenta());
                              if (cenCosCuenxx.getReporte1().equals("--")) {
                                 cenCosCuenxx.setReporte1(null);
                              }

                              if (cenCosCuenxx.getReporte2().equals("--")) {
                                 cenCosCuenxx.setReporte2(null);
                              }

                              if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                                 var22.add(cenCosCuenxx);
                              } else {
                                 var25.add(cenCosCuenxx);
                              }
                           }
                        }
                     }

                     cc.setLsCuentaIngreso(var22);
                     cc.setLsCuentaEgreso(var25);
                     cc.setUltimoNivel(true);
                     break;
                  case 2:
                     for (_Centro_Costo cc2 : cc.getLscentro_costo2()) {
                        new ArrayList();
                        List<_Centro_Costo_Cuenta> var24 = new ArrayList();
                        List<_Centro_Costo_Cuenta> var21 = new ArrayList();
                        cc2.setUltimoNivel(true);
                        _Centro_Costo_Cuenta ccc2 = new _Centro_Costo_Cuenta();
                        ccc2.setId_centro_costo(cc2.getId_centro_costo_2());
                        List<_Centro_Costo_Cuenta> var27 = this.centroCostosCuentasMapper.listarCentroCostos(ccc2);
                        if (var27 != null && var27.size() > 0) {
                           for (_Centro_Costo_Cuenta cenCosCuenx : var27) {
                              _Cuenta c = new _Cuenta();
                              c.setId_cuenta(cenCosCuenx.getId_cuenta());
                              c = this.cuentaMapper.listarCuentaPorId(c);
                              if (c != null) {
                                 cenCosCuenx.setCuenta(c);
                                 cenCosCuenx.setDescripcion_cuenta(c.getDescripcion_cuenta());
                                 if (cenCosCuenx.getReporte1().equals("--")) {
                                    cenCosCuenx.setReporte1(null);
                                 }

                                 if (cenCosCuenx.getReporte2().equals("--")) {
                                    cenCosCuenx.setReporte2(null);
                                 }

                                 if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                                    var21.add(cenCosCuenx);
                                 } else {
                                    var24.add(cenCosCuenx);
                                 }
                              }
                           }
                        }

                        cc2.setLsCuentaIngreso(var21);
                        cc2.setLsCuentaEgreso(var24);
                        cc2.setUltimoNivel(true);
                     }
                     break;
                  case 3:
                     for (_Centro_Costo cc2 : cc.getLscentro_costo2()) {
                        for (_Centro_Costo cc3 : cc2.getLscentro_costo3()) {
                           new ArrayList();
                           List<_Centro_Costo_Cuenta> var23 = new ArrayList();
                           List<_Centro_Costo_Cuenta> var20 = new ArrayList();
                           cc3.setUltimoNivel(true);
                           _Centro_Costo_Cuenta ccc3 = new _Centro_Costo_Cuenta();
                           ccc3.setId_centro_costo(cc3.getId_centro_costo_3());
                           List<_Centro_Costo_Cuenta> var26 = this.centroCostosCuentasMapper.listarCentroCostos(ccc3);
                           if (var26 != null && var26.size() > 0) {
                              for (_Centro_Costo_Cuenta cenCosCuen : var26) {
                                 _Cuenta c = new _Cuenta();
                                 c.setId_cuenta(cenCosCuen.getId_cuenta());
                                 c = this.cuentaMapper.listarCuentaPorId(c);
                                 if (c != null) {
                                    cenCosCuen.setCuenta(c);
                                    cenCosCuen.setDescripcion_cuenta(c.getDescripcion_cuenta());
                                    if (cenCosCuen.getReporte1().equals("--")) {
                                       cenCosCuen.setReporte1(null);
                                    }

                                    if (cenCosCuen.getReporte2().equals("--")) {
                                       cenCosCuen.setReporte2(null);
                                    }

                                    if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                                       var20.add(cenCosCuen);
                                    } else {
                                       var23.add(cenCosCuen);
                                    }
                                 }
                              }
                           }

                           cc3.setLsCuentaIngreso(var20);
                           cc3.setLsCuentaEgreso(var23);
                           cc3.setUltimoNivel(true);
                        }
                     }
                     break;
                  case 4:
                     for (_Centro_Costo cc2 : cc.getLscentro_costo2()) {
                        for (_Centro_Costo cc3 : cc2.getLscentro_costo3()) {
                           for (_Centro_Costo cc4 : cc3.getLscentro_costo4()) {
                              new ArrayList();
                              List<_Centro_Costo_Cuenta> lsCuentaEgreso = new ArrayList();
                              List<_Centro_Costo_Cuenta> lsCuentaIngreso = new ArrayList();
                              cc4.setUltimoNivel(true);
                              _Centro_Costo_Cuenta ccc4 = new _Centro_Costo_Cuenta();
                              ccc4.setId_centro_costo(cc4.getId_centro_costo_4());
                              List<_Centro_Costo_Cuenta> lsCcostosCuentas = this.centroCostosCuentasMapper.listarCentroCostos(ccc4);
                              if (lsCcostosCuentas != null && lsCcostosCuentas.size() > 0) {
                                 for (_Centro_Costo_Cuenta cenCosCuenxxx : lsCcostosCuentas) {
                                    _Cuenta c = new _Cuenta();
                                    c.setId_cuenta(cenCosCuenxxx.getId_cuenta());
                                    c = this.cuentaMapper.listarCuentaPorId(c);
                                    if (c != null) {
                                       cenCosCuenxxx.setCuenta(c);
                                       cenCosCuenxxx.setDescripcion_cuenta(c.getDescripcion_cuenta());
                                       if (cenCosCuenxxx.getReporte1().equals("--")) {
                                          cenCosCuenxxx.setReporte1(null);
                                       }

                                       if (cenCosCuenxxx.getReporte2().equals("--")) {
                                          cenCosCuenxxx.setReporte2(null);
                                       }

                                       if (c.getCod_tipo_cuenta().equals("INGRESO")) {
                                          lsCuentaIngreso.add(cenCosCuenxxx);
                                       } else {
                                          lsCuentaEgreso.add(cenCosCuenxxx);
                                       }
                                    }
                                 }
                              }

                              cc4.setLsCuentaIngreso(lsCuentaIngreso);
                              cc4.setLsCuentaEgreso(lsCuentaEgreso);
                              cc4.setUltimoNivel(true);
                           }
                        }
                     }
               }
            }
         }

         return lsCentroCosto;
      } catch (Exception var19) {
         LOG.error(this.getClass().getSimpleName() + " listaCentroCostoxTipo. ERROR : " + var19.getMessage());
         throw var19;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCuentasFlujodeInversion(_Cuenta ctaa) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO INVERSION  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      new ArrayList();

      try {
         new SimpleDateFormat("yyyy-MM-dd");
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentas(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         new ArrayList();
         List<Periodo> objtList = this.reporteService.LunesPorMes(ctaa.getPeriodo_anno());
         SimpleDateFormat dateFormat_aux = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat_aux.parse(((Periodo)objtList.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat_aux.parse(ctaa.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO INVERSION  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("INICIO 2da PARTE => ========  FLUJO INVERSION  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cta : centroCosto.getLsCuentas()) {
                     List<Periodo> lsTotalesSemana = new ArrayList<>();
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     new ArrayList();
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                     documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                     documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                     documentoGemp.setId_cuenta(cta.getId_cuenta());
                     documentoGemp.setId_centro_costo(centroCosto.getId_centro_costo());
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                     documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                     documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                     List var57;
                     if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                        var57 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionIngresosxCuenta(documentoGemp);
                     } else {
                        var57 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionEgresosxCuenta(documentoGemp);
                     }

                     for (int i = 0; i < lsmeses.size(); i++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                        __DocumentoGemp doc = new __DocumentoGemp();
                        doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Periodo p = new Periodo();
                        p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                        p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        p.setTipo_operacion(cta.getCod_tipo_cuenta());
                        List<String> ls_lunes_proxmes = null;
                        if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                           ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                        }

                        totalxSem = this.documentoServiceGemp
                           .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                              var57, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                           );
                        lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                     }

                     cta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cta : cenCos2.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();
                        __DocumentoGemp documentoGemp = new __DocumentoGemp();
                        new ArrayList();
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                        documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                        documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                        documentoGemp.setId_cuenta(cta.getId_cuenta());
                        documentoGemp.setId_centro_costo(cenCos2.getId_centro_costo());
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                        List var62;
                        if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                           var62 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionIngresosxCuenta(documentoGemp);
                        } else {
                           var62 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionEgresosxCuenta(documentoGemp);
                        }

                        for (int i = 0; i < lsmeses.size(); i++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                           __DocumentoGemp doc = new __DocumentoGemp();
                           doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Periodo p = new Periodo();
                           p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                           p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           p.setTipo_operacion(cta.getCod_tipo_cuenta());
                           List<String> ls_lunes_proxmes = null;
                           if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                              ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                           }

                           totalxSem = this.documentoServiceGemp
                              .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                 var62, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                              );
                           lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                        }

                        cta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cta : cenCos3.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();
                           __DocumentoGemp documentoGemp = new __DocumentoGemp();
                           new ArrayList();
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                           documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                           documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                           documentoGemp.setId_cuenta(cta.getId_cuenta());
                           documentoGemp.setId_centro_costo(cenCos3.getId_centro_costo());
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                           List var68;
                           if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                              var68 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionIngresosxCuenta(documentoGemp);
                           } else {
                              var68 = this.documentoServiceGemp.listarCentroCostosFlujodeInversionEgresosxCuenta(documentoGemp);
                           }

                           for (int i = 0; i < lsmeses.size(); i++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                              __DocumentoGemp doc = new __DocumentoGemp();
                              doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Periodo p = new Periodo();
                              p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                              p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              p.setTipo_operacion(cta.getCod_tipo_cuenta());
                              List<String> ls_lunes_proxmes = null;
                              if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                 ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                              }

                              totalxSem = this.documentoServiceGemp
                                 .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                    var68, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                 );
                              lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                           }

                           cta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo cenCos4 : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cta : cenCos4.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();
                              __DocumentoGemp documentoGemp = new __DocumentoGemp();
                              new ArrayList();
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                              documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                              documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                              documentoGemp.setId_cuenta(cta.getId_cuenta());
                              documentoGemp.setId_centro_costo(cenCos4.getId_centro_costo());
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                              List lsdocumentoGemp;
                              if (cta.getCod_tipo_cuenta().equals("INGRESO")) {
                                 lsdocumentoGemp = this.documentoServiceGemp.listarCentroCostosFlujodeInversionIngresosxCuenta(documentoGemp);
                              } else {
                                 lsdocumentoGemp = this.documentoServiceGemp.listarCentroCostosFlujodeInversionEgresosxCuenta(documentoGemp);
                              }

                              for (int i = 0; i < lsmeses.size(); i++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                                 __DocumentoGemp doc = new __DocumentoGemp();
                                 doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Periodo p = new Periodo();
                                 p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                                 p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 p.setTipo_operacion(cta.getCod_tipo_cuenta());
                                 List<String> ls_lunes_proxmes = null;
                                 if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                    ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                                 }

                                 totalxSem = this.documentoServiceGemp
                                    .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                       lsdocumentoGemp, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                    );
                                 lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                              }

                              cta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO INVERSION  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var37) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasFlujodeInversion. ERROR : " + var37.getMessage());
         throw var37;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCuentasFlujoIngresosFinancierosSemanal(_Cuenta ctaa) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO FINANCIERO INGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      new ArrayList();

      try {
         new SimpleDateFormat("yyyy-MM-dd");
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("1");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentasFlujoFinan(cuenta);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         new ArrayList();
         List<Periodo> objtList = this.reporteService.LunesPorMes(ctaa.getPeriodo_anno());
         SimpleDateFormat dateFormat_aux = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat_aux.parse(((Periodo)objtList.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat_aux.parse(ctaa.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO FINANCIERO INGRESOS  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("INICIO 2da PARTE => ========  FLUJO FINANCIERO INGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cta : centroCosto.getLsCuentas()) {
                     List<Periodo> lsTotalesSemana = new ArrayList<>();
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     new ArrayList();
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                     documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                     documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                     documentoGemp.setId_cuenta(cta.getId_cuenta());
                     documentoGemp.setId_centro_costo(centroCosto.getId_centro_costo());
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                     documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                     documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                     List<__DocumentoGemp> var57 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresosSemanal(documentoGemp);

                     for (int i = 0; i < lsmeses.size(); i++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                        __DocumentoGemp doc = new __DocumentoGemp();
                        doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Periodo p = new Periodo();
                        p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                        p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        p.setTipo_operacion(cta.getCod_tipo_cuenta());
                        List<String> ls_lunes_proxmes = null;
                        if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                           ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                        }

                        totalxSem = this.documentoServiceGemp
                           .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                              var57, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                           );
                        lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                     }

                     cta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cta : cenCos2.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();
                        __DocumentoGemp documentoGemp = new __DocumentoGemp();
                        new ArrayList();
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                        documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                        documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                        documentoGemp.setId_cuenta(cta.getId_cuenta());
                        documentoGemp.setId_centro_costo(cenCos2.getId_centro_costo());
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                        List<__DocumentoGemp> var62 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresosSemanal(documentoGemp);

                        for (int i = 0; i < lsmeses.size(); i++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                           __DocumentoGemp doc = new __DocumentoGemp();
                           doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Periodo p = new Periodo();
                           p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                           p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           p.setTipo_operacion(cta.getCod_tipo_cuenta());
                           List<String> ls_lunes_proxmes = null;
                           if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                              ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                           }

                           totalxSem = this.documentoServiceGemp
                              .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                 var62, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                              );
                           lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                        }

                        cta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cta : cenCos3.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();
                           __DocumentoGemp documentoGemp = new __DocumentoGemp();
                           new ArrayList();
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                           documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                           documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                           documentoGemp.setId_cuenta(cta.getId_cuenta());
                           documentoGemp.setId_centro_costo(cenCos3.getId_centro_costo());
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                           List<__DocumentoGemp> var68 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresosSemanal(documentoGemp);

                           for (int i = 0; i < lsmeses.size(); i++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                              __DocumentoGemp doc = new __DocumentoGemp();
                              doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Periodo p = new Periodo();
                              p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                              p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              p.setTipo_operacion(cta.getCod_tipo_cuenta());
                              List<String> ls_lunes_proxmes = null;
                              if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                 ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                              }

                              totalxSem = this.documentoServiceGemp
                                 .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                    var68, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                 );
                              lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                           }

                           cta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo cenCos4 : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cta : cenCos4.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();
                              __DocumentoGemp documentoGemp = new __DocumentoGemp();
                              new ArrayList();
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                              documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                              documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                              documentoGemp.setId_cuenta(cta.getId_cuenta());
                              documentoGemp.setId_centro_costo(cenCos4.getId_centro_costo());
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                              List<__DocumentoGemp> lsdocumentoGemp = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroIngresosSemanal(documentoGemp);

                              for (int i = 0; i < lsmeses.size(); i++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                                 __DocumentoGemp doc = new __DocumentoGemp();
                                 doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Periodo p = new Periodo();
                                 p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                                 p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 p.setTipo_operacion(cta.getCod_tipo_cuenta());
                                 List<String> ls_lunes_proxmes = null;
                                 if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                    ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                                 }

                                 totalxSem = this.documentoServiceGemp
                                    .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                       lsdocumentoGemp, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                    );
                                 lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                              }

                              cta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO FINANCIERO INGRESOS  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var37) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasFlujoIngresosFinancierosSemanal. ERROR : " + var37.getMessage());
         throw var37;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCuentasFlujoEgresosFinancierosSemanal(_Cuenta ctaa) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO FINANCIERO EGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      new ArrayList();

      try {
         new SimpleDateFormat("yyyy-MM-dd");
         _Cuenta cuenta = new _Cuenta();
         cuenta.setId_empresa(ctaa.getId_empresa());
         cuenta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cuenta.getCentro_costo_cuenta().setTipo_comportamiento_reporte2("2");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentasFlujoFinan(cuenta);
         new ArrayList();
         List<Periodo> objtList = this.reporteService.LunesPorMes(ctaa.getPeriodo_anno());
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat_aux = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat_aux.parse(((Periodo)objtList.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat_aux.parse(ctaa.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO FINANCIERO EGRESOS  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("INICIO 2da PARTE => ========  FLUJO FINANCIERO EGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cta : centroCosto.getLsCuentas()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     List<Periodo> lsTotalesSemana = new ArrayList<>();
                     new ArrayList();
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                     documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                     documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
                     documentoGemp.setId_cuenta(cta.getId_cuenta());
                     documentoGemp.setId_centro_costo(centroCosto.getId_centro_costo());
                     documentoGemp.setId_empresa(ctaa.getId_empresa());
                     documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                     documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                     documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                     List<__DocumentoGemp> var57 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgresoSemanal(documentoGemp);

                     for (int i = 0; i < lsmeses.size(); i++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                        __DocumentoGemp doc = new __DocumentoGemp();
                        doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Periodo p = new Periodo();
                        p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                        p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        p.setTipo_operacion(cta.getCod_tipo_cuenta());
                        List<String> ls_lunes_proxmes = null;
                        if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                           ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                        }

                        totalxSem = this.documentoServiceGemp
                           .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                              var57, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                           );
                        lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                     }

                     cta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cta : cenCos2.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();
                        __DocumentoGemp documentoGemp = new __DocumentoGemp();
                        new ArrayList();
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                        documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                        documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
                        documentoGemp.setId_cuenta(cta.getId_cuenta());
                        documentoGemp.setId_centro_costo(cenCos2.getId_centro_costo());
                        documentoGemp.setId_empresa(ctaa.getId_empresa());
                        documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                        List<__DocumentoGemp> var62 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgresoSemanal(documentoGemp);

                        for (int i = 0; i < lsmeses.size(); i++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                           __DocumentoGemp doc = new __DocumentoGemp();
                           doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Periodo p = new Periodo();
                           p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                           p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           p.setTipo_operacion(cta.getCod_tipo_cuenta());
                           List<String> ls_lunes_proxmes = null;
                           if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                              ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                           }

                           totalxSem = this.documentoServiceGemp
                              .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                 var62, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                              );
                           lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                        }

                        cta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cta : cenCos3.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();
                           __DocumentoGemp documentoGemp = new __DocumentoGemp();
                           new ArrayList();
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                           documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                           documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
                           documentoGemp.setId_cuenta(cta.getId_cuenta());
                           documentoGemp.setId_centro_costo(cenCos3.getId_centro_costo());
                           documentoGemp.setId_empresa(ctaa.getId_empresa());
                           documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                           List<__DocumentoGemp> var68 = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgresoSemanal(documentoGemp);

                           for (int i = 0; i < lsmeses.size(); i++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                              __DocumentoGemp doc = new __DocumentoGemp();
                              doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Periodo p = new Periodo();
                              p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                              p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              p.setTipo_operacion(cta.getCod_tipo_cuenta());
                              List<String> ls_lunes_proxmes = null;
                              if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                 ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                              }

                              totalxSem = this.documentoServiceGemp
                                 .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                    var68, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                 );
                              lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                           }

                           cta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo cenCos4 : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cta : cenCos4.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();
                              __DocumentoGemp documentoGemp = new __DocumentoGemp();
                              new ArrayList();
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setPeriodo_anno(ctaa.getPeriodo_anno());
                              documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                              documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("2");
                              documentoGemp.setId_cuenta(cta.getId_cuenta());
                              documentoGemp.setId_centro_costo(cenCos4.getId_centro_costo());
                              documentoGemp.setId_empresa(ctaa.getId_empresa());
                              documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                              List<__DocumentoGemp> lsdocumentoGemp = this.documentoServiceGemp.retornaDocumentoFlujoFinancieroEgresoSemanal(documentoGemp);

                              for (int i = 0; i < lsmeses.size(); i++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                                 __DocumentoGemp doc = new __DocumentoGemp();
                                 doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Periodo p = new Periodo();
                                 p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                                 p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 p.setTipo_operacion(cta.getCod_tipo_cuenta());
                                 List<String> ls_lunes_proxmes = null;
                                 if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                    ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                                 }

                                 totalxSem = this.documentoServiceGemp
                                    .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                       lsdocumentoGemp, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, ctaa.getPeriodo_anno()
                                    );
                                 lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                              }

                              cta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO FINANCIERO EGRESOS  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var37) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasFlujoEgresosFinancierosSemanal. ERROR : " + var37.getMessage());
         throw var37;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> retornaListaFlujoOperativoSemanalEgresos(_Centro_Costo costos) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO OPERATIVO EGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      new ArrayList();
      new SimpleDateFormat("yyyy-MM-dd");

      try {
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(costos.getId_empresa());
         cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cta.setCod_tipo_cuenta("EGRESO");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentasFlujoFinan(cta);
         new ArrayList();
         List<Periodo> objtList = this.reporteService.LunesPorMes(costos.getPeriodo_anno());
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat.parse(((Periodo)objtList.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat.parse(costos.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cuenta : centroCosto.getLsCuentas()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     List<Periodo> lsTotalesSemana = new ArrayList<>();
                     new ArrayList();
                     documentoGemp.setId_empresa(costos.getId_empresa());
                     documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                     documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                     documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                     documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                     documentoGemp.setId_centro_costo(centroCosto.getId_centro_costo());
                     documentoGemp.setId_empresa(costos.getId_empresa());
                     documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                     documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                     documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                     List<__DocumentoGemp> var57 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                     for (int i = 0; i < lsmeses.size(); i++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                        __DocumentoGemp doc = new __DocumentoGemp();
                        doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Periodo p = new Periodo();
                        p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                        p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        p.setTipo_operacion(cta.getCod_tipo_cuenta());
                        List<String> ls_lunes_proxmes = null;
                        if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                           ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                        }

                        totalxSem = this.documentoServiceGemp
                           .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                              var57, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                           );
                        lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                     }

                     cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cuenta : cenCos2.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();
                        __DocumentoGemp documentoGemp = new __DocumentoGemp();
                        new ArrayList();
                        documentoGemp.setId_empresa(costos.getId_empresa());
                        documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                        documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                        documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                        documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                        documentoGemp.setId_centro_costo(cenCos2.getId_centro_costo());
                        documentoGemp.setId_empresa(costos.getId_empresa());
                        documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                        List<__DocumentoGemp> var62 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                        for (int i = 0; i < lsmeses.size(); i++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                           __DocumentoGemp doc = new __DocumentoGemp();
                           doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Periodo p = new Periodo();
                           p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                           p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           p.setTipo_operacion(cta.getCod_tipo_cuenta());
                           List<String> ls_lunes_proxmes = null;
                           if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                              ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                           }

                           totalxSem = this.documentoServiceGemp
                              .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                 var62, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                              );
                           lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                        }

                        cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cuenta : cenCos3.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();
                           __DocumentoGemp documentoGemp = new __DocumentoGemp();
                           new ArrayList();
                           documentoGemp.setId_empresa(costos.getId_empresa());
                           documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                           documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                           documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                           documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                           documentoGemp.setId_centro_costo(cenCos3.getId_centro_costo());
                           documentoGemp.setId_empresa(costos.getId_empresa());
                           documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                           List<__DocumentoGemp> var68 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                           for (int i = 0; i < lsmeses.size(); i++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                              __DocumentoGemp doc = new __DocumentoGemp();
                              doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Periodo p = new Periodo();
                              p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                              p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              p.setTipo_operacion(cta.getCod_tipo_cuenta());
                              List<String> ls_lunes_proxmes = null;
                              if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                 ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                              }

                              totalxSem = this.documentoServiceGemp
                                 .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                    var68, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                                 );
                              lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                           }

                           cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo cenCos4 : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cuenta : cenCos4.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();
                              __DocumentoGemp documentoGemp = new __DocumentoGemp();
                              new ArrayList();
                              documentoGemp.setId_empresa(costos.getId_empresa());
                              documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                              documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                              documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                              documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                              documentoGemp.setId_centro_costo(cenCos4.getId_centro_costo());
                              documentoGemp.setId_empresa(costos.getId_empresa());
                              documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                              List<__DocumentoGemp> lsdocumentoGemp = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                              for (int i = 0; i < lsmeses.size(); i++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                                 __DocumentoGemp doc = new __DocumentoGemp();
                                 doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Periodo p = new Periodo();
                                 p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                                 p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 p.setTipo_operacion(cta.getCod_tipo_cuenta());
                                 List<String> ls_lunes_proxmes = null;
                                 if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                    ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                                 }

                                 totalxSem = this.documentoServiceGemp
                                    .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                       lsdocumentoGemp, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                                    );
                                 lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                              }

                              cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVOS EGRESOS  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var37) {
         LOG.error(this.getClass().getSimpleName() + " retornaListaFlujoOperativoSemanalEgresos. ERROR : " + var37.getMessage());
         throw var37;
      }
   }

   @Override
   public List<_Centro_Costo> retornaListaFlujoOperativoSemanalEgresosServicios(_Centro_Costo costos) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO OPERATIVO EGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      new ArrayList();
      new SimpleDateFormat("yyyy-MM-dd");

      try {
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(costos.getId_empresa());
         cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cta.setCod_tipo_cuenta("EGRESO");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentasFlujoOperativoEgresosServicios(cta);
         new ArrayList();
         List<Periodo> objtList = this.reporteService.LunesPorMes(costos.getPeriodo_anno());
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat.parse(((Periodo)objtList.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat.parse(costos.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cuenta : centroCosto.getLsCuentas()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     List<Periodo> lsTotalesSemana = new ArrayList<>();
                     new ArrayList();
                     documentoGemp.setId_empresa(costos.getId_empresa());
                     documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                     documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                     documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                     documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                     documentoGemp.setId_centro_costo(centroCosto.getId_centro_costo());
                     documentoGemp.setId_empresa(costos.getId_empresa());
                     documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                     documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                     documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                     List<__DocumentoGemp> var57 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                     for (int i = 0; i < lsmeses.size(); i++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                        __DocumentoGemp doc = new __DocumentoGemp();
                        doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Periodo p = new Periodo();
                        p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                        p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        p.setTipo_operacion(cta.getCod_tipo_cuenta());
                        List<String> ls_lunes_proxmes = null;
                        if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                           ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                        }

                        totalxSem = this.documentoServiceGemp
                           .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                              var57, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                           );
                        lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                     }

                     cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cuenta : cenCos2.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();
                        __DocumentoGemp documentoGemp = new __DocumentoGemp();
                        new ArrayList();
                        documentoGemp.setId_empresa(costos.getId_empresa());
                        documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                        documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                        documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                        documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                        documentoGemp.setId_centro_costo(cenCos2.getId_centro_costo());
                        documentoGemp.setId_empresa(costos.getId_empresa());
                        documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                        List<__DocumentoGemp> var62 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                        for (int i = 0; i < lsmeses.size(); i++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                           __DocumentoGemp doc = new __DocumentoGemp();
                           doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Periodo p = new Periodo();
                           p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                           p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           p.setTipo_operacion(cta.getCod_tipo_cuenta());
                           List<String> ls_lunes_proxmes = null;
                           if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                              ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                           }

                           totalxSem = this.documentoServiceGemp
                              .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                 var62, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                              );
                           lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                        }

                        cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cuenta : cenCos3.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();
                           __DocumentoGemp documentoGemp = new __DocumentoGemp();
                           new ArrayList();
                           documentoGemp.setId_empresa(costos.getId_empresa());
                           documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                           documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                           documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                           documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                           documentoGemp.setId_centro_costo(cenCos3.getId_centro_costo());
                           documentoGemp.setId_empresa(costos.getId_empresa());
                           documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                           List<__DocumentoGemp> var68 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                           for (int i = 0; i < lsmeses.size(); i++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                              __DocumentoGemp doc = new __DocumentoGemp();
                              doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Periodo p = new Periodo();
                              p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                              p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              p.setTipo_operacion(cta.getCod_tipo_cuenta());
                              List<String> ls_lunes_proxmes = null;
                              if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                 ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                              }

                              totalxSem = this.documentoServiceGemp
                                 .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                    var68, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                                 );
                              lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                           }

                           cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo cenCos4 : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cuenta : cenCos4.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();
                              __DocumentoGemp documentoGemp = new __DocumentoGemp();
                              new ArrayList();
                              documentoGemp.setId_empresa(costos.getId_empresa());
                              documentoGemp.setPeriodo_anno(costos.getPeriodo_anno());
                              documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
                              documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
                              documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                              documentoGemp.setId_centro_costo(cenCos4.getId_centro_costo());
                              documentoGemp.setId_empresa(costos.getId_empresa());
                              documentoGemp.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoGemp.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              documentoGemp.setCentro_costo_nivel(centroCosto.getNiveles());
                              List<__DocumentoGemp> lsdocumentoGemp = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres2(documentoGemp);

                              for (int i = 0; i < lsmeses.size(); i++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)objtList.get(i)).getLsLista().size()];
                                 __DocumentoGemp doc = new __DocumentoGemp();
                                 doc.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 doc.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Periodo p = new Periodo();
                                 p.setMes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
                                 p.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 p.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 p.setTipo_operacion(cta.getCod_tipo_cuenta());
                                 List<String> ls_lunes_proxmes = null;
                                 if (!((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes().equals("12")) {
                                    ls_lunes_proxmes = ((Periodo)objtList.get(i + 1)).getLsLista();
                                 }

                                 totalxSem = this.documentoServiceGemp
                                    .retornaTotalPagosDocumentoSemanalFlujoInversionFinanciero(
                                       lsdocumentoGemp, ((Periodo)objtList.get(i)).getLsLista(), ls_lunes_proxmes, p, costos.getPeriodo_anno()
                                    );
                                 lsTotalesSemana.get(i).setTotalxSemana(totalxSem);
                              }

                              cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVOS EGRESOS  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var37) {
         LOG.error(this.getClass().getSimpleName() + " retornaListaFlujoOperativoSemanalEgresosServicios. ERROR : " + var37.getMessage());
         throw var37;
      }
   }

   @Override
   public List<_Centro_Costo> retornaListaCentroCostoEgrTipo3(_Centro_Costo costos) throws Exception {
      System.out.println("INICIO => =================================================");
      System.out.println("INICIO => ========  FLUJO OPERATIVO EGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

      try {
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(costos.getId_empresa());
         cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
         cta.setCod_tipo_cuenta("EGRESO");
         List<_Centro_Costo> lsCentroCostoCuentas = this.listarCuentasCentroCostoYCuentasFlujoFinan(cta);
         new ArrayList();
         List<Periodo> lsperiodoSem = this.reporteService.LunesPorMes(costos.getPeriodo_anno());
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat.parse(((Periodo)lsperiodoSem.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat.parse(costos.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         System.out.println("INICIO => =================================================");
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCentroCostoCuentas) {
            new ArrayList();
            Integer año = Integer.parseInt(costos.getPeriodo_anno());
            String ultFechaAño = Integer.toString(año) + "-12-31";
            switch (centroCosto.getNiveles()) {
               case 1:
                  for (_Cuenta cuenta : centroCosto.getLsCuentas()) {
                     List<Periodo> lsTotalesSemana = new ArrayList<>();

                     for (int j = 0; j < lsperiodoSem.size(); j++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana.add(obj);
                        Double[] totalxSem = new Double[((Periodo)lsperiodoSem.get(j)).getLsLista().size()];

                        for (int i = 0; i < ((Periodo)lsperiodoSem.get(j)).getLsLista().size(); i++) {
                           __DocumentoGemp documento = new __DocumentoGemp();
                           new Date();
                           Date var74 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i));
                           documento.setFechaSemanaIni(var74);
                           if (i == ((Periodo)lsperiodoSem.get(j)).getLsLista().size() - 1) {
                              if (j == lsperiodoSem.size() - 1) {
                                 var74 = formato.parse(ultFechaAño);
                                 documento.setFechaSemanaFin(var74);
                              } else {
                                 var74 = formato.parse(((Periodo)lsperiodoSem.get(j + 1)).getLsLista().get(0));
                                 documento.setFechaSemanaFin(var74);
                              }
                           } else {
                              var74 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i + 1));
                              documento.setFechaSemanaFin(var74);
                           }

                           documento.setCentro_costo_nivel(centroCosto.getNiveles());
                           documento.setId_empresa(centroCosto.getId_empresa());
                           if (centroCosto.getNiveles() == 1) {
                              documento.setId_centro_costo(centroCosto.getId_centro_costo());
                           } else {
                              documento.setId_centro_costo(centroCosto.getId_centro_costo());
                           }

                           _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                           documento.setId_cuenta(cuenta.getId_cuenta());
                           ccc.setTipo_comportamiento_reporte2("1");
                           documento.setCentro_costo_cuentas(ccc);
                           documento.setId_empresa(costos.getId_empresa());
                           List<__DocumentoGemp> var47 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres(documento);
                           documento.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documento.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var47, documento, "EGRESO");
                           totalxSem[i] = sumaTotSem;
                        }

                        lsTotalesSemana.get(j).setTotalxSemana(totalxSem);
                     }

                     cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                  }
                  break;
               case 2:
                  for (_Centro_Costo ccHijo : centroCosto.getLscentro_costo2()) {
                     for (_Cuenta cuenta : ccHijo.getLsCuentas()) {
                        List<Periodo> lsTotalesSemana = new ArrayList<>();

                        for (int j = 0; j < lsperiodoSem.size(); j++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana.add(obj);
                           Double[] totalxSem = new Double[((Periodo)lsperiodoSem.get(j)).getLsLista().size()];

                           for (int i = 0; i < ((Periodo)lsperiodoSem.get(j)).getLsLista().size(); i++) {
                              __DocumentoGemp documentoxx = new __DocumentoGemp();
                              new Date();
                              Date var82 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i));
                              documentoxx.setFechaSemanaIni(var82);
                              if (i == ((Periodo)lsperiodoSem.get(j)).getLsLista().size() - 1) {
                                 if (j == lsperiodoSem.size() - 1) {
                                    var82 = formato.parse(ultFechaAño);
                                    documentoxx.setFechaSemanaFin(var82);
                                 } else {
                                    var82 = formato.parse(((Periodo)lsperiodoSem.get(j + 1)).getLsLista().get(0));
                                    documentoxx.setFechaSemanaFin(var82);
                                 }
                              } else {
                                 var82 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i + 1));
                                 documentoxx.setFechaSemanaFin(var82);
                              }

                              documentoxx.setCentro_costo_nivel(centroCosto.getNiveles());
                              documentoxx.setId_empresa(costos.getId_empresa());
                              if (centroCosto.getNiveles() == 1) {
                                 documentoxx.setId_centro_costo(centroCosto.getId_centro_costo());
                              } else {
                                 documentoxx.setId_centro_costo(ccHijo.getId_centro_costo());
                              }

                              _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                              documentoxx.setId_cuenta(cuenta.getId_cuenta());
                              ccc.setTipo_comportamiento_reporte2("1");
                              documentoxx.setCentro_costo_cuentas(ccc);
                              List<__DocumentoGemp> var46 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres(documentoxx);
                              documentoxx.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documentoxx.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var46, documentoxx, "EGRESO");
                              totalxSem[i] = sumaTotSem;
                           }

                           lsTotalesSemana.get(j).setTotalxSemana(totalxSem);
                        }

                        cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                     }
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo ccHijo : cenCos2.getLscentro_costo3()) {
                        for (_Cuenta cuenta : ccHijo.getLsCuentas()) {
                           List<Periodo> lsTotalesSemana = new ArrayList<>();

                           for (int j = 0; j < lsperiodoSem.size(); j++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana.add(obj);
                              Double[] totalxSem = new Double[((Periodo)lsperiodoSem.get(j)).getLsLista().size()];

                              for (int i = 0; i < ((Periodo)lsperiodoSem.get(j)).getLsLista().size(); i++) {
                                 __DocumentoGemp documentox = new __DocumentoGemp();
                                 new Date();
                                 Date var89 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i));
                                 documentox.setFechaSemanaIni(var89);
                                 if (i == ((Periodo)lsperiodoSem.get(j)).getLsLista().size() - 1) {
                                    if (j == lsperiodoSem.size() - 1) {
                                       var89 = formato.parse(ultFechaAño);
                                       documentox.setFechaSemanaFin(var89);
                                    } else {
                                       var89 = formato.parse(((Periodo)lsperiodoSem.get(j + 1)).getLsLista().get(0));
                                       documentox.setFechaSemanaFin(var89);
                                    }
                                 } else {
                                    var89 = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i + 1));
                                    documentox.setFechaSemanaFin(var89);
                                 }

                                 documentox.setCentro_costo_nivel(centroCosto.getNiveles());
                                 documentox.setId_empresa(costos.getId_empresa());
                                 if (centroCosto.getNiveles() == 1) {
                                    documentox.setId_centro_costo(centroCosto.getId_centro_costo());
                                 } else {
                                    documentox.setId_centro_costo(ccHijo.getId_centro_costo());
                                 }

                                 _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                                 documentox.setId_cuenta(cuenta.getId_cuenta());
                                 ccc.setTipo_comportamiento_reporte2("1");
                                 documentox.setCentro_costo_cuentas(ccc);
                                 List<__DocumentoGemp> var45 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres(documentox);
                                 documentox.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 documentox.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var45, documentox, "EGRESO");
                                 totalxSem[i] = sumaTotSem;
                              }

                              lsTotalesSemana.get(j).setTotalxSemana(totalxSem);
                           }

                           cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                        }
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo ccHijo : cenCos3.getLscentro_costo4()) {
                           for (_Cuenta cuenta : ccHijo.getLsCuentas()) {
                              List<Periodo> lsTotalesSemana = new ArrayList<>();

                              for (int j = 0; j < lsperiodoSem.size(); j++) {
                                 Periodo obj = new Periodo();
                                 lsTotalesSemana.add(obj);
                                 Double[] totalxSem = new Double[((Periodo)lsperiodoSem.get(j)).getLsLista().size()];

                                 for (int i = 0; i < ((Periodo)lsperiodoSem.get(j)).getLsLista().size(); i++) {
                                    __DocumentoGemp documentoxxx = new __DocumentoGemp();
                                    new Date();
                                    Date fecha = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i));
                                    documentoxxx.setFechaSemanaIni(fecha);
                                    if (i == ((Periodo)lsperiodoSem.get(j)).getLsLista().size() - 1) {
                                       if (j == lsperiodoSem.size() - 1) {
                                          fecha = formato.parse(ultFechaAño);
                                          documentoxxx.setFechaSemanaFin(fecha);
                                       } else {
                                          fecha = formato.parse(((Periodo)lsperiodoSem.get(j + 1)).getLsLista().get(0));
                                          documentoxxx.setFechaSemanaFin(fecha);
                                       }
                                    } else {
                                       fecha = formato.parse(((Periodo)lsperiodoSem.get(j)).getLsLista().get(i + 1));
                                       documentoxxx.setFechaSemanaFin(fecha);
                                    }

                                    documentoxxx.setCentro_costo_nivel(centroCosto.getNiveles());
                                    documentoxxx.setId_empresa(costos.getId_empresa());
                                    if (centroCosto.getNiveles() == 1) {
                                       documentoxxx.setId_centro_costo(centroCosto.getId_centro_costo());
                                    } else {
                                       documentoxxx.setId_centro_costo(ccHijo.getId_centro_costo());
                                    }

                                    _Centro_Costo_Cuenta ccc = new _Centro_Costo_Cuenta();
                                    documentoxxx.setId_cuenta(cuenta.getId_cuenta());
                                    ccc.setTipo_comportamiento_reporte2("1");
                                    documentoxxx.setCentro_costo_cuentas(ccc);
                                    List<__DocumentoGemp> lsDocumentos = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanalEgres(documentoxxx);
                                    documentoxxx.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                    documentoxxx.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                    Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(lsDocumentos, documentoxxx, "EGRESO");
                                    totalxSem[i] = sumaTotSem;
                                 }

                                 lsTotalesSemana.get(j).setTotalxSemana(totalxSem);
                              }

                              cuenta.setLsTotalesPorSemana(lsTotalesSemana);
                           }
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVO EGRESOS  ===========");
         return lsCentroCostoCuentas;
      } catch (Exception var39) {
         LOG.error(this.getClass().getSimpleName() + " retornaListaCentroCostoEgrTipo3. ERROR : " + var39.getMessage());
         throw var39;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> retornaListaCentroCostoRepFlujoSemIngresosOper(_Centro_Costo costos) throws Exception {
      System.out.println("INICIO => ========  FLUJO OPERATIVO INGRESOS  ===========");
      long TInicio = System.currentTimeMillis();
      new ArrayList();
      SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

      try {
         costos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         costos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lsCCporTipo = this.listarCentroCostospoNivel(costos);
         new ArrayList();
         List<Periodo> e = this.reporteService.LunesPorMes(costos.getPeriodo_anno());
         SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
         Date fechafiltroPrimeraSemDate = dateFormat.parse(((Periodo)e.get(0)).getLsLista().get(0));
         Date fechafiltroUltimaSemDate = dateFormat.parse(costos.getPeriodo_anno() + "-12-31");
         Timestamp fechafiltroPrimeraSem = new Timestamp(fechafiltroPrimeraSemDate.getTime());
         Timestamp fechafiltroUltimaSem = new Timestamp(fechafiltroUltimaSemDate.getTime());
         long TFin = System.currentTimeMillis();
         long tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 1era PARTE => ========  FLUJO OPERATIVO INGRESOS  ===========");
         System.out.println("INICIO 2da PARTE => ========  FLUJO OPERATIVO INGRESOS  ===========");
         TInicio = System.currentTimeMillis();

         for (_Centro_Costo centroCosto : lsCCporTipo) {
            new ArrayList();
            Integer año = Integer.parseInt(costos.getPeriodo_anno());
            String ultFechaAño = Integer.toString(año) + "-12-31";
            switch (centroCosto.getNiveles()) {
               case 1:
                  List<Periodo> lsTotalesSemana = new ArrayList<>();

                  for (int j = 0; j < e.size(); j++) {
                     Periodo obj = new Periodo();
                     lsTotalesSemana.add(obj);
                     Double[] totalxSem = new Double[((Periodo)e.get(j)).getLsLista().size()];

                     for (int i = 0; i < ((Periodo)e.get(j)).getLsLista().size(); i++) {
                        __DocumentoGemp documento = new __DocumentoGemp();
                        new Date();
                        Date var64 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i));
                        documento.setFechaSemanaIni(var64);
                        if (i == ((Periodo)e.get(j)).getLsLista().size() - 1) {
                           if (j == e.size() - 1) {
                              var64 = formato.parse(ultFechaAño);
                              documento.setFechaSemanaFin(var64);
                           } else {
                              var64 = formato.parse(((Periodo)e.get(j + 1)).getLsLista().get(0));
                              documento.setFechaSemanaFin(var64);
                           }
                        } else {
                           var64 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i + 1));
                           documento.setFechaSemanaFin(var64);
                        }

                        documento.setCentro_costo_nivel(centroCosto.getNiveles());
                        documento.setId_empresa(costos.getId_empresa());
                        documento.setId_centro_costo(centroCosto.getId_centro_costo());
                        documento.setId_tipo_centro_costo(centroCosto.getId_tipo_centro_costo());
                        List<__DocumentoGemp> var43 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanal(documento);
                        documento.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                        documento.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                        Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var43, documento, "INGRESO");
                        totalxSem[i] = sumaTotSem;
                     }

                     lsTotalesSemana.get(j).setTotalxSemana(totalxSem);
                  }

                  centroCosto.setLsPeriodos(lsTotalesSemana);
                  break;
               case 2:
                  for (_Centro_Costo ccHijo : centroCosto.getLscentro_costo2()) {
                     List<Periodo> lsTotalesSemana2 = new ArrayList<>();

                     for (int j = 0; j < e.size(); j++) {
                        Periodo obj = new Periodo();
                        lsTotalesSemana2.add(obj);
                        Double[] totalxSem = new Double[((Periodo)e.get(j)).getLsLista().size()];

                        for (int i = 0; i < ((Periodo)e.get(j)).getLsLista().size(); i++) {
                           __DocumentoGemp documento = new __DocumentoGemp();
                           new Date();
                           Date var72 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i));
                           documento.setFechaSemanaIni(var72);
                           if (i == ((Periodo)e.get(j)).getLsLista().size() - 1) {
                              if (j == e.size() - 1) {
                                 var72 = formato.parse(ultFechaAño);
                                 documento.setFechaSemanaFin(var72);
                              } else {
                                 var72 = formato.parse(((Periodo)e.get(j + 1)).getLsLista().get(0));
                                 documento.setFechaSemanaFin(var72);
                              }
                           } else {
                              var72 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i + 1));
                              documento.setFechaSemanaFin(var72);
                           }

                           documento.setCentro_costo_nivel(centroCosto.getNiveles());
                           documento.setId_empresa(costos.getId_empresa());
                           documento.setId_centro_costo(ccHijo.getId_centro_costo());
                           documento.setId_tipo_centro_costo(centroCosto.getId_tipo_centro_costo());
                           List<__DocumentoGemp> var42 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanal(documento);
                           documento.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                           documento.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                           Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var42, documento, "INGRESO");
                           totalxSem[i] = sumaTotSem;
                        }

                        lsTotalesSemana2.get(j).setTotalxSemana(totalxSem);
                     }

                     ccHijo.setLsPeriodos(lsTotalesSemana2);
                  }
                  break;
               case 3:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo ccHijo : cenCos2.getLscentro_costo3()) {
                        List<Periodo> lsTotalesSemana3 = new ArrayList<>();

                        for (int j = 0; j < e.size(); j++) {
                           Periodo obj = new Periodo();
                           lsTotalesSemana3.add(obj);
                           Double[] totalxSem = new Double[((Periodo)e.get(j)).getLsLista().size()];

                           for (int i = 0; i < ((Periodo)e.get(j)).getLsLista().size(); i++) {
                              __DocumentoGemp documento = new __DocumentoGemp();
                              new Date();
                              Date var78 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i));
                              documento.setFechaSemanaIni(var78);
                              if (i == ((Periodo)e.get(j)).getLsLista().size() - 1) {
                                 if (j == e.size() - 1) {
                                    var78 = formato.parse(ultFechaAño);
                                    documento.setFechaSemanaFin(var78);
                                 } else {
                                    var78 = formato.parse(((Periodo)e.get(j + 1)).getLsLista().get(0));
                                    documento.setFechaSemanaFin(var78);
                                 }
                              } else {
                                 var78 = formato.parse(((Periodo)e.get(j)).getLsLista().get(i + 1));
                                 documento.setFechaSemanaFin(var78);
                              }

                              documento.setCentro_costo_nivel(centroCosto.getNiveles());
                              documento.setId_empresa(costos.getId_empresa());
                              documento.setId_centro_costo(ccHijo.getId_centro_costo());
                              documento.setId_tipo_centro_costo(centroCosto.getId_tipo_centro_costo());
                              List<__DocumentoGemp> var41 = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanal(documento);
                              documento.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                              documento.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                              Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(var41, documento, "INGRESO");
                              totalxSem[i] = sumaTotSem;
                           }

                           lsTotalesSemana3.get(j).setTotalxSemana(totalxSem);
                        }

                        ccHijo.setLsPeriodos(lsTotalesSemana3);
                     }
                  }
                  break;
               case 4:
                  for (_Centro_Costo cenCos2 : centroCosto.getLscentro_costo2()) {
                     for (_Centro_Costo cenCos3 : cenCos2.getLscentro_costo3()) {
                        for (_Centro_Costo ccHijo : cenCos3.getLscentro_costo4()) {
                           List<Periodo> lsTotalesSemana4 = new ArrayList<>();

                           for (int j = 0; j < e.size(); j++) {
                              Periodo obj = new Periodo();
                              lsTotalesSemana4.add(obj);
                              Double[] totalxSem = new Double[((Periodo)e.get(j)).getLsLista().size()];

                              for (int i = 0; i < ((Periodo)e.get(j)).getLsLista().size(); i++) {
                                 __DocumentoGemp documento = new __DocumentoGemp();
                                 new Date();
                                 Date fecha = formato.parse(((Periodo)e.get(j)).getLsLista().get(i));
                                 documento.setFechaSemanaIni(fecha);
                                 if (i == ((Periodo)e.get(j)).getLsLista().size() - 1) {
                                    if (j == e.size() - 1) {
                                       fecha = formato.parse(ultFechaAño);
                                       documento.setFechaSemanaFin(fecha);
                                    } else {
                                       fecha = formato.parse(((Periodo)e.get(j + 1)).getLsLista().get(0));
                                       documento.setFechaSemanaFin(fecha);
                                    }
                                 } else {
                                    fecha = formato.parse(((Periodo)e.get(j)).getLsLista().get(i + 1));
                                    documento.setFechaSemanaFin(fecha);
                                 }

                                 documento.setCentro_costo_nivel(centroCosto.getNiveles());
                                 documento.setId_empresa(costos.getId_empresa());
                                 documento.setId_centro_costo(ccHijo.getId_centro_costo());
                                 documento.setId_tipo_centro_costo(centroCosto.getId_tipo_centro_costo());
                                 List<__DocumentoGemp> lsDocumentos = this.documentoServiceGemp.retornaDocumentoFlujoOperativoSemanal(documento);
                                 documento.setFechaFiltroPrimeraSem(fechafiltroPrimeraSem);
                                 documento.setFechaFiltroUltimaSem(fechafiltroUltimaSem);
                                 Double sumaTotSem = this.documentoServiceGemp.retornaTotalPagosDocumentoSemanal(lsDocumentos, documento, "INGRESO");
                                 totalxSem[i] = sumaTotSem;
                              }

                              lsTotalesSemana4.get(j).setTotalxSemana(totalxSem);
                           }

                           ccHijo.setLsPeriodos(lsTotalesSemana4);
                        }
                     }
                  }
            }
         }

         TFin = System.currentTimeMillis();
         tiempo = TFin - TInicio;
         tiempo = TimeUnit.MILLISECONDS.toSeconds(tiempo);
         System.out.println("Tiempo de ejecución en milisegundos: " + tiempo);
         System.out.println("FIN 2da PARTE => ========  FLUJO OPERATIVO INGRESOS  ===========");
         return lsCCporTipo;
      } catch (Exception var35) {
         LOG.error(this.getClass().getSimpleName() + " retornaListaCentroCostoRepFlujoSemIngresosOper. ERROR : " + var35.getMessage());
         throw var35;
      }
   }

   @Override
   public List<_Centro_Costo> listarCuentasCentroCostoYCuentas(_Cuenta cuenta) {
      List<_Centro_Costo> lsCentroCostoGlobal = new ArrayList<>();
      new ArrayList();

      try {
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(cuenta.getId_empresa());
         cc.setFiltro_tipo_centro_de_costo2(Constantes.codigoFiltroTipoCentroCostoDos);
         cc.setCodigo_flujo("FLJINVER");
         List<_Centro_Costo> lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel1(cc);
         if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
            for (_Centro_Costo cenCos : lsCentroCosto) {
               lsCentroCostoGlobal.add(cenCos);
            }
         }

         lsCentroCosto = null;
         lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel2(cc);
         if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
            for (_Centro_Costo cenCos : lsCentroCosto) {
               lsCentroCostoGlobal.add(cenCos);
            }
         }

         lsCentroCosto = null;
         lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel3(cc);
         if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
            for (_Centro_Costo cenCos : lsCentroCosto) {
               lsCentroCostoGlobal.add(cenCos);
            }
         }

         lsCentroCosto = null;
         lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel4(cc);
         if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
            for (_Centro_Costo cenCos : lsCentroCosto) {
               lsCentroCostoGlobal.add(cenCos);
            }
         }

         return lsCentroCostoGlobal;
      } catch (Exception var7) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasCentroCostoYCuentas. ERROR : " + var7.getMessage());
         throw var7;
      }
   }

   @Override
   public List<_Centro_Costo> listarCuentasCentroCostoYCuentasFlujoFinan(_Cuenta cuenta) {
      List<_Centro_Costo> lsCentroCostoGlobal = new ArrayList<>();
      new ArrayList();

      try {
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(cuenta.getId_empresa());
         if (cuenta.getCod_tipo_cuenta() != null) {
            cc.setCodigo_flujo("FLJEGRESOPER");
         } else {
            cc.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
            cc.setCodigo_flujo("FLJFINAN");
            if (cuenta.getCentro_costo_cuenta().getTipo_comportamiento_reporte2() == "2") {
               cc.setCod_tipo_cuenta("EGRESOS");
            } else {
               cc.setCod_tipo_cuenta("INGRESOS");
            }
         }

         if (cc.getCodigo_flujo().equals("FLJEGRESOPER")) {
            for (Integer x : Arrays.asList(6, 4, 3, 7)) {
               cc.setId_tipo_centro_costo(x);
               List<_Centro_Costo> lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel1(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel2(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel3(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel4(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }
            }
         } else {
            List<_Centro_Costo> var17 = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel1(cc);
            if (var17 != null && var17.size() > 0) {
               for (_Centro_Costo cenCos : var17) {
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            var17 = null;
            var17 = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel2(cc);
            if (var17 != null && var17.size() > 0) {
               for (_Centro_Costo cenCos : var17) {
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            var17 = null;
            var17 = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel3(cc);
            if (var17 != null && var17.size() > 0) {
               for (_Centro_Costo cenCos : var17) {
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            var17 = null;
            var17 = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel4(cc);
            if (var17 != null && var17.size() > 0) {
               for (_Centro_Costo cenCos : var17) {
                  lsCentroCostoGlobal.add(cenCos);
               }
            }
         }

         return lsCentroCostoGlobal;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasCentroCostoYCuentasFlujoFinan. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public List<_Centro_Costo> listarCuentasCentroCostoYCuentasFlujoOperativoEgresosServicios(_Cuenta cuenta) {
      List<_Centro_Costo> lsCentroCostoGlobal = new ArrayList<>();
      new ArrayList();

      try {
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(cuenta.getId_empresa());
         cc.setCodigo_flujo("FLJEGRESOPER");
         if (cc.getCodigo_flujo().equals("FLJEGRESOPER")) {
            for (Integer x : Arrays.asList(5, 4, 7)) {
               cc.setId_tipo_centro_costo(x);
               List<_Centro_Costo> lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel1(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel2(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel3(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }

               lsCentroCosto = null;
               lsCentroCosto = this.centroCostoMapper.retornaCCporCodigoFlujoYnivel4(cc);
               if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
                  for (_Centro_Costo cenCos : lsCentroCosto) {
                     lsCentroCostoGlobal.add(cenCos);
                  }
               }
            }
         }

         return lsCentroCostoGlobal;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " listarCuentasCentroCostoYCuentasFlujoOperativoEgresosServicios. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostospoNivel(_Centro_Costo cc) {
      List<_Centro_Costo> lsCentroCostoGlobal = new ArrayList<>();
      new ArrayList();

      try {
         for (Integer x : Arrays.asList(5, 1)) {
            cc.setId_tipo_centro_costo(x);
            List<_Centro_Costo> lsCentroCosto = this.centroCostoMapper.retornaCCporNivel1(cc);
            if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
               for (_Centro_Costo cenCos : lsCentroCosto) {
                  cenCos.setId_empresa(cc.getId_empresa());
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            lsCentroCosto = null;
            lsCentroCosto = this.centroCostoMapper.retornaCCporNivel2(cc);
            if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
               for (_Centro_Costo cenCos : lsCentroCosto) {
                  cenCos.setId_empresa(cc.getId_empresa());
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            lsCentroCosto = null;
            lsCentroCosto = this.centroCostoMapper.retornaCCporNivel3(cc);
            if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
               for (_Centro_Costo cenCos : lsCentroCosto) {
                  cenCos.setId_empresa(cc.getId_empresa());
                  lsCentroCostoGlobal.add(cenCos);
               }
            }

            lsCentroCosto = null;
            lsCentroCosto = this.centroCostoMapper.retornaCCporNivel4(cc);
            if (lsCentroCosto != null && lsCentroCosto.size() > 0) {
               for (_Centro_Costo cenCos : lsCentroCosto) {
                  cenCos.setId_empresa(cc.getId_empresa());
                  lsCentroCostoGlobal.add(cenCos);
               }
            }
         }

         return lsCentroCostoGlobal;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostospoNivel. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetas(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  __DocumentoGemp documentoGemp = new __DocumentoGemp();
                  documentoGemp.setId_empresa(cc.getId_empresa());
                  documentoGemp.setId_centro_costo(cc.getId_centro_costo());
                  documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
                  documentoGemp.setCentro_costo_nivel(cc.getNiveles());
                  Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(documentoGemp);
                  cc.setTotal_mesames(total_mesames);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.calcularTotalesPorCentroCostoMenorNivel(null, ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var18 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var18 = this.calcularTotalesPorCentroCostoMenorNivel(ls_cc_nivel2, var18, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var18, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.calcularTotalesPorCentroCostoMenorNivel(ls_cc_nivel3, ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadBrutaVentasNetas. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetasPorcentaje(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);
         Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

         for (_Centro_Costo cc : lscentro_costo) {
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  __DocumentoGemp documentoGemp = new __DocumentoGemp();
                  documentoGemp.setId_empresa(cc.getId_empresa());
                  documentoGemp.setId_centro_costo(cc.getId_centro_costo());
                  documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
                  documentoGemp.setCentro_costo_nivel(cc.getNiveles());
                  Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVNPorcentaje(documentoGemp);
                  cc.setTotal_mesames(total_mesames);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.calcularTotalesPorCentroCostoMenorNivelPorcentaje(null, ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCostoPorcentaje(ls_cc_nivel2, null, null);
                  ls_cc_nivel2 = this.calcularTotalesPorcentaje(ls_cc_nivel2, cc.getNiveles());
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var25 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var25 = this.calcularTotalesPorCentroCostoMenorNivelPorcentaje(ls_cc_nivel2, var25, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCostoPorcentaje(ls_cc_nivel2, var25, null);
                  ls_cc_nivel2 = this.calcularTotalesPorcentaje(ls_cc_nivel2, cc.getNiveles());
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.calcularTotalesPorCentroCostoMenorNivelPorcentaje(ls_cc_nivel3, ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCostoPorcentaje(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
                  ls_cc_nivel2 = this.calcularTotalesPorcentaje(ls_cc_nivel2, cc.getNiveles());
            }

            if (cc.getNiveles() == 1) {
               for (int i = 0; i < cc.getTotal_mesames().length; i++) {
                  total_meses[i] = total_meses[i] + cc.getTotal_mesames()[i];
               }
            } else {
               cc.setLscentro_costo2(ls_cc_nivel2);
               Double[] total_mesames_cc = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

               for (int i = 0; i < ls_cc_nivel2.size(); i++) {
                  for (int j = 0; j < ls_cc_nivel2.get(i).getTotal_mesames().length; j++) {
                     total_mesames_cc[j] = total_mesames_cc[j] + ls_cc_nivel2.get(i).getTotal_mesames()[j];
                  }
               }

               cc.setTotal_mesames(total_mesames_cc);

               for (int i = 0; i < cc.getTotal_mesames().length; i++) {
                  total_meses[i] = total_meses[i] + cc.getTotal_mesames()[i];
               }
            }
         }

         if (lscentro_costo != null && lscentro_costo.size() > 0) {
            ((_Centro_Costo)lscentro_costo.get(0)).setTotal_meses(total_meses);
         } else {
            lscentro_costo = new ArrayList();
            lscentro_costo.add(new _Centro_Costo());
            ((_Centro_Costo)lscentro_costo.get(0)).setTotal_meses(total_meses);
         }

         return (List<_Centro_Costo>)lscentro_costo;
      } catch (Exception var17) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadBrutaVentasNetasPorcentaje. ERROR : " + var17.getMessage());
         throw var17;
      }
   }

   public List<_Centro_Costo> calcularTotalesPorcentaje(List<_Centro_Costo> ls_centro_costo, Integer nivel_cc) {
      try {
         switch (nivel_cc) {
            case 1:
            case 2:
            default:
               break;
            case 3:
               for (_Centro_Costo cc : ls_centro_costo) {
                  Double[] total_mesames_cc1 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

                  for (_Centro_Costo cc3 : cc.getLscentro_costo3()) {
                     for (int i = 0; i < cc3.getTotal_mesames().length; i++) {
                        total_mesames_cc1[i] = total_mesames_cc1[i] + cc3.getTotal_mesames()[i];
                     }
                  }

                  cc.setTotal_mesames(total_mesames_cc1);
               }
               break;
            case 4:
               for (_Centro_Costo cc : ls_centro_costo) {
                  Double[] total_mesames_cc1 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

                  for (_Centro_Costo cc3 : cc.getLscentro_costo3()) {
                     Double[] total_mesames_cc3 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

                     for (_Centro_Costo cc4 : cc3.getLscentro_costo4()) {
                        for (int i = 0; i < cc4.getTotal_mesames().length; i++) {
                           total_mesames_cc3[i] = total_mesames_cc3[i] + cc4.getTotal_mesames()[i];
                        }
                     }

                     cc3.setTotal_mesames(total_mesames_cc3);

                     for (int i = 0; i < cc3.getTotal_mesames().length; i++) {
                        total_mesames_cc1[i] = total_mesames_cc1[i] + cc3.getTotal_mesames()[i];
                     }
                  }

                  cc.setTotal_mesames(total_mesames_cc1);
               }
         }

         return ls_centro_costo;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesPorcentaje. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadBrutaVentasNetasResumen(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      Double[] total_ventas = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);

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
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosIngreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Ingreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Ingreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Ingreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
               total_ventas[i] = total_ventas[i] + sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         if (lscentro_costo != null && lscentro_costo.size() > 0) {
            List<Double[]> ls_porcentaje_cc = new ArrayList<>();

            for (_Centro_Costo cc : lscentro_costo) {
               Double[] porcentaje_cc = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

               for (int i = 0; i < cc.getTotal_mesames().length; i++) {
                  Double ventas_tot = 0.0;
                  if (total_ventas[i] != 0.0) {
                     ventas_tot = cc.getTotal_mesames()[i] / total_ventas[i] * 100.0;
                  }

                  porcentaje_cc[i] = ventas_tot;
               }

               ls_porcentaje_cc.add(porcentaje_cc);
            }

            ((_Centro_Costo)lscentro_costo.get(0)).setPorcentaje_cc(ls_porcentaje_cc);
         }

         return lscentro_costo;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadBrutaVentasNetasResumen. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentasResumenEServicios(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("null");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_meses(totMesaMes);
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadBrutaCostosVentasResumenEServicios. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentasResumen(_Centro_Costo ccostos, List<Double[]> ls_porcentaje_cc) {
      new ArrayList();
      List<_Centro_Costo> lscentro_costo_aux = new ArrayList<>();
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo6(Constantes.codigoFiltroTipoCentroCostoSeis);
         List<_Centro_Costo> lscentro_costo_docu = this.centroCostoMapper.listarCentroCostosUtilidadBrutaCostoVentasTip6(ccostos);

         for (_Centro_Costo cc : lscentro_costo_docu) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("null");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);
         int count = 0;

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] total = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
            Double[] porcentaje = new Double[12];
            if (ls_porcentaje_cc != null && ls_porcentaje_cc.size() > 0 && ls_porcentaje_cc.get(count) != null) {
               porcentaje = ls_porcentaje_cc.get(count);
            }

            _Porcentaje_Venta pv = new _Porcentaje_Venta();
            pv.setId_centro_costo(cc.getId_centro_costo());
            pv.setNiveles(cc.getNiveles());
            pv = this.porcentaje_VentaService.retornaPorcentajeVenta(pv);
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  lscentro_costo_aux.add(cc);
                  lscentro_costo_aux = this.retornaCuentasConsumoPorCentroCostoPadre(lscentro_costo_aux, ccostos.getPeriodo_anno());

                  for (_Centro_Costo centro : lscentro_costo_aux) {
                     if (centro.getId_centro_costo() == cc.getId_centro_costo()) {
                        for (int a = 0; a < 12; a++) {
                           if (pv != null) {
                              for (int c = 0; c < lscentro_costo_docu.size(); c++) {
                                 total[a] = total[a]
                                    + centro.getTotal_meses()[a]
                                    + ((_Centro_Costo)lscentro_costo_docu.get(c)).getTotal_mesames()[a] * pv.getPorcentaje() / 100.0;
                              }
                           } else {
                              for (int c = 0; c < lscentro_costo_docu.size(); c++) {
                                 if (porcentaje[a] != 0.0) {
                                    total[a] = total[a]
                                       + centro.getTotal_meses()[a]
                                       + ((_Centro_Costo)lscentro_costo_docu.get(c)).getTotal_mesames()[a] * (porcentaje[a] / 100.0);
                                 }
                              }
                           }
                        }

                        cc.setTotal_meses(total);
                     }
                  }
                  break;
               case 2:
                  List<_Centro_Costo> ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel2, ccostos.getPeriodo_anno());

                  for (int ax = 0; ax < 12; ax++) {
                     for (_Centro_Costo cencos : ls_cc_nivel2) {
                        total[ax] = total[ax] + cencos.getTotal_meses()[ax];
                     }

                     if (pv != null) {
                        for (int cxxx = 0; cxxx < lscentro_costo_docu.size(); cxxx++) {
                           total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cxxx)).getTotal_mesames()[ax] * pv.getPorcentaje() / 100.0;
                        }
                     } else if (porcentaje != null && porcentaje.length > 0) {
                        for (int cxxx = 0; cxxx < lscentro_costo_docu.size(); cxxx++) {
                           if (porcentaje[ax] != 0.0) {
                              total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cxxx)).getTotal_mesames()[ax] * (porcentaje[ax] / 100.0);
                           }
                        }
                     }
                  }

                  cc.setTotal_meses(total);
                  break;
               case 3:
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  ls_cc_nivel3 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel3, ccostos.getPeriodo_anno());

                  for (int ax = 0; ax < 12; ax++) {
                     for (_Centro_Costo cencos : ls_cc_nivel3) {
                        total[ax] = total[ax] + cencos.getTotal_meses()[ax];
                     }

                     if (pv != null) {
                        for (int cxx = 0; cxx < lscentro_costo_docu.size(); cxx++) {
                           total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cxx)).getTotal_mesames()[ax] * pv.getPorcentaje() / 100.0;
                        }
                     } else if (porcentaje != null && porcentaje.length > 0) {
                        for (int cxx = 0; cxx < lscentro_costo_docu.size(); cxx++) {
                           if (porcentaje[ax] != 0.0) {
                              total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cxx)).getTotal_mesames()[ax] * (porcentaje[ax] / 100.0);
                           }
                        }
                     }
                  }

                  cc.setTotal_meses(total);
                  break;
               case 4:
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel4, ccostos.getPeriodo_anno());

                  for (int ax = 0; ax < 12; ax++) {
                     for (_Centro_Costo cencos : ls_cc_nivel4) {
                        total[ax] = total[ax] + cencos.getTotal_meses()[ax];
                     }

                     if (pv != null) {
                        for (int cx = 0; cx < lscentro_costo_docu.size(); cx++) {
                           total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cx)).getTotal_mesames()[ax] * pv.getPorcentaje() / 100.0;
                        }
                     } else if (porcentaje != null && porcentaje.length > 0) {
                        for (int cx = 0; cx < lscentro_costo_docu.size(); cx++) {
                           if (porcentaje[ax] != 0.0) {
                              total[ax] = total[ax] + ((_Centro_Costo)lscentro_costo_docu.get(cx)).getTotal_mesames()[ax] * (porcentaje[ax] / 100.0);
                           }
                        }
                     }
                  }

                  cc.setTotal_meses(total);
            }

            count++;
         }

         return lscentro_costo;
      } catch (Exception var22) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadBrutaCostosVentasResumen. ERROR : " + var22.getMessage());
         throw var22;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadOperativaResumen(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadOperativa(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadOperativaResumen. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadNetaIgvResumen(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         ccostos.setFiltro_tipo_centro_de_costo2(Constantes.codigoFiltroTipoCentroCostoDos);
         ccostos.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadNetaIgv(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosIngreso(documentoGemp);
                     break;
                  case 2:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Ingreso(documentoGemp);
                     break;
                  case 3:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Ingreso(documentoGemp);
                     break;
                  case 4:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
                     } else {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Ingreso(documentoGemp);
                     }
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadNetaIgvResumen. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadNetaResumen(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostoUtilidadNeta(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadNetaResumen. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   public List<_Centro_Costo> calcularTotalesPorCentroCostoMenorNivel(List<_Centro_Costo> ls_cc_sup, List<_Centro_Costo> ls_cc_inf, String periodo_anno) {
      try {
         if (ls_cc_sup != null) {
            for (_Centro_Costo centro_c : ls_cc_sup) {
               for (_Centro_Costo centro_c_inf : ls_cc_inf) {
                  if (centro_c_inf.getId_centro_costo_nvlsuperior() == centro_c.getId_centro_costo()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     documentoGemp.setId_empresa(centro_c_inf.getId_empresa());
                     documentoGemp.setId_centro_costo(centro_c_inf.getId_centro_costo());
                     documentoGemp.setPeriodo_anno(periodo_anno);
                     documentoGemp.setCentro_costo_nivel(centro_c_inf.getNiveles());
                     Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(documentoGemp);
                     centro_c_inf.setTotal_mesames(total_mesames);
                  }
               }
            }
         } else {
            for (_Centro_Costo centro_c_infx : ls_cc_inf) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(centro_c_infx.getId_empresa());
               documentoGemp.setId_centro_costo(centro_c_infx.getId_centro_costo());
               documentoGemp.setPeriodo_anno(periodo_anno);
               documentoGemp.setCentro_costo_nivel(centro_c_infx.getNiveles());
               Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(documentoGemp);
               centro_c_infx.setTotal_mesames(total_mesames);
            }
         }

         return ls_cc_inf;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesPorCentroCostoMenorNivel. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   public List<_Centro_Costo> calcularTotalesPorCentroCostoMenorNivelPorcentaje(
      List<_Centro_Costo> ls_cc_sup, List<_Centro_Costo> ls_cc_inf, String periodo_anno
   ) {
      try {
         if (ls_cc_sup != null) {
            for (_Centro_Costo centro_c : ls_cc_sup) {
               Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

               for (_Centro_Costo centro_c_inf : ls_cc_inf) {
                  if (centro_c_inf.getId_centro_costo_nvlsuperior() == centro_c.getId_centro_costo()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     documentoGemp.setId_empresa(centro_c_inf.getId_empresa());
                     documentoGemp.setId_centro_costo(centro_c_inf.getId_centro_costo());
                     documentoGemp.setPeriodo_anno(periodo_anno);
                     documentoGemp.setCentro_costo_nivel(centro_c_inf.getNiveles());
                     Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(documentoGemp);
                     centro_c_inf.setTotal_mesames(total_mesames);
                  }
               }
            }
         } else {
            Double[] var15 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

            for (_Centro_Costo centro_c_infx : ls_cc_inf) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(centro_c_infx.getId_empresa());
               documentoGemp.setId_centro_costo(centro_c_infx.getId_centro_costo());
               documentoGemp.setPeriodo_anno(periodo_anno);
               documentoGemp.setCentro_costo_nivel(centro_c_infx.getNiveles());
               Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoUtilidadBrutaVN(documentoGemp);
               centro_c_infx.setTotal_mesames(total_mesames);
            }
         }

         return ls_cc_inf;
      } catch (Exception var11) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesPorCentroCostoMenorNivelPorcentaje. ERROR : " + var11.getMessage());
         throw var11;
      }
   }

   public List<_Centro_Costo> armarListarCentroCosto(List<_Centro_Costo> ls_cc_2, List<_Centro_Costo> ls_cc_3, List<_Centro_Costo> ls_cc_4) {
      try {
         if (ls_cc_2 != null && ls_cc_2.size() > 0) {
            for (_Centro_Costo cc2 : ls_cc_2) {
               Integer longi_entre_cc2 = 0;
               if (ls_cc_3 != null && ls_cc_3.size() > 0) {
                  for (_Centro_Costo cc3 : ls_cc_3) {
                     Integer longi_entre_cc3 = 0;
                     if (cc3.getId_centro_costo_nvlsuperior() == cc2.getId_centro_costo()) {
                        longi_entre_cc2 = longi_entre_cc2 + 1;
                        if (ls_cc_4 != null && ls_cc_4.size() > 0) {
                           for (_Centro_Costo cc4 : ls_cc_4) {
                              Integer longi_entre_cc4 = 0;
                              if (cc4.getId_centro_costo_nvlsuperior() == cc3.getId_centro_costo()) {
                                 longi_entre_cc2 = longi_entre_cc2 + 1;
                                 longi_entre_cc3 = longi_entre_cc3 + 1;
                                 if (cc3.getLscentro_costo4() != null) {
                                    cc3.getLscentro_costo4().add(cc4);
                                 } else {
                                    cc3.setLscentro_costo4(new ArrayList<>());
                                    cc3.getLscentro_costo4().add(cc4);
                                 }

                                 if (cc4.getLscuenta() != null && cc4.getLscuenta().size() > 0) {
                                    longi_entre_cc2 = longi_entre_cc2 + cc4.getLscuenta().size();
                                    longi_entre_cc3 = longi_entre_cc3 + cc4.getLscuenta().size();
                                    longi_entre_cc4 = longi_entre_cc4 + cc4.getLscuenta().size();
                                 }

                                 cc4.setLongi_entre_cc4(longi_entre_cc4);
                              }
                           }

                           if (cc2.getLscentro_costo3() != null) {
                              cc2.getLscentro_costo3().add(cc3);
                           } else {
                              cc2.setLscentro_costo3(new ArrayList<>());
                              cc2.getLscentro_costo3().add(cc3);
                           }
                        } else if (cc3.getId_centro_costo_nvlsuperior() == cc2.getId_centro_costo()) {
                           if (cc2.getLscentro_costo3() != null) {
                              cc2.getLscentro_costo3().add(cc3);
                           } else {
                              cc2.setLscentro_costo3(new ArrayList<>());
                              cc2.getLscentro_costo3().add(cc3);
                           }

                           if (cc3.getLscuenta() != null && cc3.getLscuenta().size() > 0) {
                              longi_entre_cc2 = longi_entre_cc2 + cc3.getLscuenta().size();
                              longi_entre_cc3 = longi_entre_cc3 + cc3.getLscuenta().size();
                           }
                        }

                        cc3.setLongi_entre_cc3(longi_entre_cc3);
                     }
                  }
               } else if (cc2.getLscuenta() != null && cc2.getLscuenta().size() > 0) {
                  longi_entre_cc2 = cc2.getLscuenta().size();
               }

               cc2.setLongi_entre_cc2(longi_entre_cc2);
            }
         }

         return ls_cc_2;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " armarListarCentroCosto. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   public List<_Centro_Costo> armarListarCentroCostoPorcentaje(List<_Centro_Costo> ls_cc_2, List<_Centro_Costo> ls_cc_3, List<_Centro_Costo> ls_cc_4) {
      try {
         if (ls_cc_2 != null && ls_cc_2.size() > 0) {
            for (_Centro_Costo cc2 : ls_cc_2) {
               Integer longi_entre_cc2 = 0;
               if (ls_cc_3 != null && ls_cc_3.size() > 0) {
                  for (_Centro_Costo cc3 : ls_cc_3) {
                     Integer longi_entre_cc3 = 0;
                     if (cc3.getId_centro_costo_nvlsuperior() == cc2.getId_centro_costo()) {
                        longi_entre_cc2 = longi_entre_cc2 + 1;
                        if (ls_cc_4 != null && ls_cc_4.size() > 0) {
                           for (_Centro_Costo cc4 : ls_cc_4) {
                              Integer longi_entre_cc4 = 0;
                              if (cc4.getId_centro_costo_nvlsuperior() == cc3.getId_centro_costo()) {
                                 longi_entre_cc2 = longi_entre_cc2 + 1;
                                 longi_entre_cc3 = longi_entre_cc3 + 1;
                                 if (cc3.getLscentro_costo4() != null) {
                                    cc3.getLscentro_costo4().add(cc4);
                                 } else {
                                    cc3.setLscentro_costo4(new ArrayList<>());
                                    cc3.getLscentro_costo4().add(cc4);
                                 }

                                 if (cc4.getLscuenta() != null && cc4.getLscuenta().size() > 0) {
                                    longi_entre_cc2 = longi_entre_cc2 + cc4.getLscuenta().size();
                                    longi_entre_cc3 = longi_entre_cc3 + cc4.getLscuenta().size();
                                    longi_entre_cc4 = longi_entre_cc4 + cc4.getLscuenta().size();
                                 }

                                 cc4.setLongi_entre_cc4(longi_entre_cc4);
                              }
                           }

                           if (cc2.getLscentro_costo3() != null) {
                              cc2.getLscentro_costo3().add(cc3);
                           } else {
                              cc2.setLscentro_costo3(new ArrayList<>());
                              cc2.getLscentro_costo3().add(cc3);
                           }
                        } else if (cc3.getId_centro_costo_nvlsuperior() == cc2.getId_centro_costo()) {
                           if (cc2.getLscentro_costo3() != null) {
                              cc2.getLscentro_costo3().add(cc3);
                           } else {
                              cc2.setLscentro_costo3(new ArrayList<>());
                              cc2.getLscentro_costo3().add(cc3);
                           }

                           if (cc3.getLscuenta() != null && cc3.getLscuenta().size() > 0) {
                              longi_entre_cc2 = longi_entre_cc2 + cc3.getLscuenta().size();
                              longi_entre_cc3 = longi_entre_cc3 + cc3.getLscuenta().size();
                           }
                        }

                        cc3.setLongi_entre_cc3(longi_entre_cc3);
                     }
                  }
               } else if (cc2.getLscuenta() != null && cc2.getLscuenta().size() > 0) {
                  longi_entre_cc2 = cc2.getLscuenta().size();
               }

               cc2.setLongi_entre_cc2(longi_entre_cc2);
            }
         }

         return ls_cc_2;
      } catch (Exception var15) {
         LOG.error(this.getClass().getSimpleName() + " armarListarCentroCostoPorcentaje. ERROR : " + var15.getMessage());
         throw var15;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadBrutaCostosVentas(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         ccostos.setFiltro_tipo_centro_de_costo6(Constantes.codigoFiltroTipoCentroCostoSeis);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaCostosVentas(ccostos);
         lscentro_costo = this.cambiarNombreCentroCosto(lscentro_costo);

         for (_Centro_Costo cc : lscentro_costo) {
            Boolean cc_incompleto = false;
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  List<_Centro_Costo> ls_aux = new ArrayList<>();
                  ls_aux.add(cc);
                  if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoSeis) {
                     ls_aux = this.retornaCuentasEgresoPorCentroCosto(ls_aux, ccostos.getPeriodo_anno());
                  } else {
                     ls_aux = this.retornaCuentasConsumoPorCentroCosto(ls_aux, ccostos.getPeriodo_anno());
                  }

                  cc = ls_aux.get(0);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoSeis) {
                     ls_cc_nivel2 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel2, ccostos.getPeriodo_anno());
                  } else {
                     ls_cc_nivel2 = this.retornaCuentasConsumoPorCentroCosto(ls_cc_nivel2, ccostos.getPeriodo_anno());
                  }

                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var18 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoSeis) {
                     var18 = this.retornaCuentasEgresoPorCentroCosto(var18, ccostos.getPeriodo_anno());
                  } else {
                     var18 = this.retornaCuentasConsumoPorCentroCosto(var18, ccostos.getPeriodo_anno());
                  }

                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var18, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoSeis) {
                     ls_cc_nivel4 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel4, ccostos.getPeriodo_anno());
                  } else {
                     ls_cc_nivel4 = this.retornaCuentasConsumoPorCentroCosto(ls_cc_nivel4, ccostos.getPeriodo_anno());
                  }

                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         _Cuenta c = new _Cuenta();
         c.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         c.setPeriodo_anno(ccostos.getPeriodo_anno());
         c.setId_empresa(ccostos.getId_empresa());
         c = this.cuentaService.retornaCuentaDAODAA(c);
         if (c != null && c.getId_cuenta() != null) {
            _Centro_Costo dao = new _Centro_Costo();
            dao.setNombre(c.getDescripcion_cuenta());
            dao.setTotal_mesames(c.getTotal_mesames());
            if (lscentro_costo != null && lscentro_costo.size() > 0) {
               lscentro_costo.add(dao);
            } else {
               lscentro_costo = new ArrayList();
               lscentro_costo.add(dao);
            }
         }

         return lscentro_costo;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadBrutaCostosVentas. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   public List<_Centro_Costo> cambiarNombreCentroCosto(List<_Centro_Costo> lscentro_costo) {
      try {
         for (_Centro_Costo cc : lscentro_costo) {
            if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoCinco) {
               if (cc.getNombre().contains("Ingresos por Venta")) {
                  if (cc.getNombre().contains("Ingresos por Venta de ")) {
                     Integer longi_filtro = "Ingresos por Venta de ".length();
                     Integer longi_nombre = cc.getNombre().length();
                     String nombre = cc.getNombre().substring(longi_filtro - 1, longi_nombre);
                     nombre = "Consumos " + nombre;
                     cc.setNombre(nombre);
                  } else {
                     Integer longi_filtro = "Ingresos por Venta ".length();
                     Integer longi_nombre = cc.getNombre().length();
                     String nombre = cc.getNombre().substring(longi_filtro - 1, longi_nombre);
                     nombre = "Consumos " + nombre;
                     cc.setNombre(nombre);
                  }
               } else {
                  Integer posicionUltimoEspacio = cc.getNombre().lastIndexOf(" ");
                  Integer longi_nombre = cc.getNombre().length();
                  String nombre = cc.getNombre().substring(posicionUltimoEspacio + 1, longi_nombre);
                  nombre = "Consumos " + nombre;
                  cc.setNombre(nombre);
               }
            }
         }

         return lscentro_costo;
      } catch (Exception var7) {
         LOG.error(this.getClass().getSimpleName() + " cambiarNombreCentroCosto. ERROR : " + var7.getMessage());
         throw var7;
      }
   }

   public List<_Centro_Costo> retornaCuentasEgresoPorCentroCosto(List<_Centro_Costo> ls_centro_costo, String periodo_anno) {
      try {
         for (_Centro_Costo cc : ls_centro_costo) {
            new ArrayList();
            _Cuenta cta = new _Cuenta();
            cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
            cta.getCentro_costo_cuenta().setTipo_comportamiento_reporte1("1");
            cta.setCod_tipo_cuenta("EGRESO");
            cta.getCentro_costo_cuenta().setId_centro_costo(cc.getId_centro_costo());
            cta.getCentro_costo_cuenta().setNiveles(cc.getNiveles());
            cta.setId_empresa(cc.getId_empresa());
            List<_Cuenta> lscuenta = this.cuentaService.retornaCuentasPorCentroCostoYTipoCuenta(cta);
            if (lscuenta != null && lscuenta.size() > 0) {
               for (_Cuenta cuenta : lscuenta) {
                  __DocumentoGemp documentoGemp = new __DocumentoGemp();
                  documentoGemp.setId_empresa(cuenta.getId_empresa());
                  documentoGemp.setId_centro_costo(cc.getId_centro_costo());
                  documentoGemp.setPeriodo_anno(periodo_anno);
                  documentoGemp.setCentro_costo_nivel(cc.getNiveles());
                  documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                  documentoGemp.setTipo_comportamiento("1");
                  Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorCuentaYCentroCostoEgreso(documentoGemp);
                  cuenta.setTotal_mesames(total_mesames);
               }

               cc.setLscuenta(lscuenta);
            } else {
               Double[] total_cc = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
               cc.setTotal_mesames(total_cc);
            }
         }

         return ls_centro_costo;
      } catch (Exception var11) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasEgresoPorCentroCosto. ERROR : " + var11.getMessage());
         throw var11;
      }
   }

   public List<_Centro_Costo> retornaCuentasConsumoPorCentroCosto(List<_Centro_Costo> ls_centro_costo, String periodo_anno) {
      try {
         for (_Centro_Costo cc : ls_centro_costo) {
            new ArrayList();
            _Cuenta cta = new _Cuenta();
            cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
            cta.setCod_tipo_cuenta("CONSUMO");
            cta.getCentro_costo_cuenta().setId_centro_costo(cc.getId_centro_costo());
            cta.getCentro_costo_cuenta().setNiveles(cc.getNiveles());
            cta.setId_empresa(cc.getId_empresa());
            List<_Cuenta> lscuenta = this.cuentaService.retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(cta);
            if (lscuenta != null && lscuenta.size() > 0) {
               for (_Cuenta cuenta : lscuenta) {
                  _Datos_adicionales datos_adicionales = new _Datos_adicionales();
                  datos_adicionales.setId_centro_costo(cc.getId_centro_costo());
                  datos_adicionales.setAno(periodo_anno);
                  datos_adicionales.setCentro_costo_nivel(cc.getNiveles());
                  datos_adicionales.setId_cuenta(cuenta.getId_cuenta());
                  Double[] total_mesames = this.datosAdicionalesService.retornaDatosAdicionalesPorCuentaYCentroCosto(datos_adicionales);
                  cuenta.setTotal_mesames(total_mesames);
               }

               cc.setLscuenta(lscuenta);
            } else {
               Double[] total_cc = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
               cc.setTotal_mesames(total_cc);
            }
         }

         return ls_centro_costo;
      } catch (Exception var11) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasConsumoPorCentroCosto. ERROR : " + var11.getMessage());
         throw var11;
      }
   }

   public List<_Centro_Costo> retornaCuentasConsumoPorCentroCostoPadre(List<_Centro_Costo> ls_centro_costo, String periodo_anno) {
      try {
         for (_Centro_Costo cc : ls_centro_costo) {
            new ArrayList();
            _Cuenta cta = new _Cuenta();
            cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
            List<_Cuenta> lscuenta;
            if (cc.getId_tipo_centro_costo() == 5) {
               cta.setCod_tipo_cuenta("CONSUMO");
               cta.getCentro_costo_cuenta().setId_centro_costo(cc.getId_centro_costo());
               cta.getCentro_costo_cuenta().setNiveles(cc.getNiveles());
               cta.setId_empresa(cc.getId_empresa());
               lscuenta = this.cuentaService.retornaCuentasPorCentroCostoYTipoCuentaDatosAdicionales(cta);
            } else {
               cta.getCentro_costo_cuenta().setId_centro_costo(cc.getId_centro_costo());
               cta.getCentro_costo_cuenta().setNiveles(cc.getNiveles());
               cta.setId_empresa(cc.getId_empresa());
               lscuenta = this.cuentaService.retornaCuentasPorCentroCostoCostoVenta(cta);
            }

            Double[] total = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
            if (lscuenta != null && lscuenta.size() > 0) {
               for (_Cuenta cuenta : lscuenta) {
                  _Datos_adicionales datos_adicionales = new _Datos_adicionales();
                  datos_adicionales.setId_centro_costo(cc.getId_centro_costo());
                  datos_adicionales.setAno(periodo_anno);
                  datos_adicionales.setCentro_costo_nivel(cc.getNiveles());
                  datos_adicionales.setId_cuenta(cuenta.getId_cuenta());
                  Double[] total_mesames = this.datosAdicionalesService.retornaDatosAdicionalesPorCuentaYCentroCosto(datos_adicionales);

                  for (int i = 0; i < 12; i++) {
                     total[i] = total[i] + total_mesames[i];
                  }
               }

               cc.setTotal_meses(total);
            } else {
               cc.setTotal_meses(total);
            }
         }

         return ls_centro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasConsumoPorCentroCostoPadre. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadOperativa(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadOperativa(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Boolean cc_incompleto = false;
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  List<_Centro_Costo> ls_aux = new ArrayList<>();
                  ls_aux.add(cc);
                  ls_aux = this.retornaCuentasEgresoPorCentroCosto(ls_aux, ccostos.getPeriodo_anno());
                  cc = ls_aux.get(0);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var18 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var18 = this.retornaCuentasEgresoPorCentroCosto(var18, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var18, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         _Cuenta c = new _Cuenta();
         c.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         c.setPeriodo_anno(ccostos.getPeriodo_anno());
         c.setId_empresa(ccostos.getId_empresa());
         c = this.cuentaService.retornaCuentaDAODAA(c);
         if (c != null && c.getId_cuenta() != null) {
            _Centro_Costo dao = new _Centro_Costo();
            dao.setNombre(c.getDescripcion_cuenta());
            dao.setTotal_mesames(c.getTotal_mesames());
            if (lscentro_costo != null && lscentro_costo.size() > 0) {
               lscentro_costo.add(dao);
            } else {
               lscentro_costo = new ArrayList();
               lscentro_costo.add(dao);
            }
         }

         return (List<_Centro_Costo>)lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadOperativa. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostosUtilidadNetaIgv(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         ccostos.setFiltro_tipo_centro_de_costo2(Constantes.codigoFiltroTipoCentroCostoDos);
         ccostos.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadNetaIgv(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  List<_Centro_Costo> ls_aux = new ArrayList<>();
                  ls_aux.add(cc);
                  ls_aux = this.retornaCuentasUtilidadNetaIgv(ls_aux, ccostos.getPeriodo_anno());
                  cc = ls_aux.get(0);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.retornaCuentasUtilidadNetaIgv(ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var17 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var17 = this.retornaCuentasUtilidadNetaIgv(var17, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var17, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.retornaCuentasUtilidadNetaIgv(ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         return lscentro_costo;
      } catch (Exception var12) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadNetaIgv. ERROR : " + var12.getMessage());
         throw var12;
      }
   }

   public List<_Centro_Costo> retornaCuentasUtilidadNetaIgv(List<_Centro_Costo> ls_centro_costo, String periodo_anno) {
      try {
         for (_Centro_Costo cc : ls_centro_costo) {
            new ArrayList();
            _Cuenta cta = new _Cuenta();
            cta.setCentro_costo_cuenta(new _Centro_Costo_Cuenta());
            cta.getCentro_costo_cuenta().setTipo_comportamiento_reporte1("1");
            if (cc.getId_tipo_centro_costo() == Constantes.codigoFiltroTipoCentroCostoTres) {
               cta.setCod_tipo_cuenta("EGRESO");
            } else {
               cta.setCod_tipo_cuenta("INGRESO");
            }

            cta.getCentro_costo_cuenta().setId_centro_costo(cc.getId_centro_costo());
            cta.getCentro_costo_cuenta().setNiveles(cc.getNiveles());
            cta.setId_empresa(cc.getId_empresa());
            List<_Cuenta> lscuenta = this.cuentaService.retornaCuentasPorCentroCostoYTipoCuenta(cta);
            if (lscuenta != null && lscuenta.size() > 0) {
               for (_Cuenta cuenta : lscuenta) {
                  __DocumentoGemp documentoGemp = new __DocumentoGemp();
                  documentoGemp.setId_empresa(cuenta.getId_empresa());
                  documentoGemp.setId_centro_costo(cc.getId_centro_costo());
                  documentoGemp.setPeriodo_anno(periodo_anno);
                  documentoGemp.setCentro_costo_nivel(cc.getNiveles());
                  documentoGemp.setId_cuenta(cuenta.getId_cuenta());
                  documentoGemp.setTipo_comportamiento("1");
                  Double[] total_mesames = null;
                  if (cuenta.getCod_tipo_cuenta().equals("INGRESO")) {
                     total_mesames = this.documentoServiceGemp.retornaDocumentoPorCuentaYCentroCostoIngreso(documentoGemp);
                  } else {
                     total_mesames = this.documentoServiceGemp.retornaDocumentoPorCuentaYCentroCostoEgreso(documentoGemp);
                  }

                  cuenta.setTotal_mesames(total_mesames);
               }

               cc.setLscuenta(lscuenta);
            } else {
               Double[] total_cc = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
               cc.setTotal_mesames(total_cc);
            }
         }

         return ls_centro_costo;
      } catch (Exception var11) {
         LOG.error(this.getClass().getSimpleName() + " retornaCuentasUtilidadNetaIgv. ERROR : " + var11.getMessage());
         throw var11;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadNeta(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostoUtilidadNeta(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            Boolean cc_incompleto = false;
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  List<_Centro_Costo> ls_aux = new ArrayList<>();
                  ls_aux.add(cc);
                  ls_aux = this.retornaCuentasEgresoPorCentroCosto(ls_aux, ccostos.getPeriodo_anno());
                  cc = ls_aux.get(0);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var18 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var18 = this.retornaCuentasEgresoPorCentroCosto(var18, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var18, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.retornaCuentasEgresoPorCentroCosto(ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadNeta. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   public Double[] calcularTotalesCCPadre(List<_Centro_Costo> ls_cc_inf, List<_Centro_Costo> ls_cc_sup) {
      Double[] total_mesames = new Double[12];

      try {
         if (ls_cc_sup != null) {
            for (_Centro_Costo ccSup : ls_cc_sup) {
               total_mesames = new Double[12];

               for (int i = 0; i < 12; i++) {
                  total_mesames[i] = 0.0;

                  for (_Centro_Costo ccInf : ls_cc_inf) {
                     if (ccInf.getId_centro_costo_nvlsuperior() == ccSup.getId_centro_costo()) {
                        total_mesames[i] = total_mesames[i] + ccInf.getTotal_mesames()[i];
                     }
                  }
               }

               ccSup.setTotal_mesames(total_mesames);
            }

            total_mesames = null;
         } else {
            for (int i = 0; i < 12; i++) {
               total_mesames[i] = 0.0;

               for (_Centro_Costo cc : ls_cc_inf) {
                  total_mesames[i] = total_mesames[i] + cc.getTotal_mesames()[i];
               }
            }
         }

         return total_mesames;
      } catch (Exception var9) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesCCPadre. ERROR : " + var9.getMessage());
         throw var9;
      }
   }

   @Override
   public List<_Centro_Costo> listCCporEmpresa(_Centro_Costo _centro_costo) {
      new ArrayList();

      try {
         return this.centroCostoMapper.listCCporEmpresa(_centro_costo);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listCCporEmpresa. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public List<_Centro_Costo> listarCentroCostoUtilidadBrutaCostoVentasServicios(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel2 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      new ArrayList();

      try {
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);

         for (_Centro_Costo cc : lscentro_costo) {
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  __DocumentoGemp documentoGemp = new __DocumentoGemp();
                  documentoGemp.setId_empresa(cc.getId_empresa());
                  documentoGemp.setId_centro_costo(cc.getId_centro_costo());
                  documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
                  documentoGemp.setCentro_costo_nivel(cc.getNiveles());
                  documentoGemp.setTipo_comportamiento("null");
                  Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoCostoVentasServicios(documentoGemp);
                  cc.setTotal_meses(total_mesames);
                  break;
               case 2:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.calcularTotalesPorCentroCostoMenorNivelServicios(null, ls_cc_nivel2, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, null, null);
                  break;
               case 3:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> var18 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  var18 = this.calcularTotalesPorCentroCostoMenorNivelServicios(ls_cc_nivel2, var18, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, var18, null);
                  break;
               case 4:
                  ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.calcularTotalesPorCentroCostoMenorNivelServicios(ls_cc_nivel3, ls_cc_nivel4, ccostos.getPeriodo_anno());
                  ls_cc_nivel2 = this.armarListarCentroCosto(ls_cc_nivel2, ls_cc_nivel3, ls_cc_nivel4);
            }

            if (cc.getNiveles() != 1) {
               cc.setLscentro_costo2(ls_cc_nivel2);
            }
         }

         return lscentro_costo;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadBrutaCostoVentasServicios. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   public List<_Centro_Costo> calcularTotalesPorCentroCostoMenorNivelServicios(
      List<_Centro_Costo> ls_cc_sup, List<_Centro_Costo> ls_cc_inf, String periodo_anno
   ) {
      try {
         if (ls_cc_sup != null) {
            for (_Centro_Costo centro_c : ls_cc_sup) {
               for (_Centro_Costo centro_c_inf : ls_cc_inf) {
                  if (centro_c_inf.getId_centro_costo_nvlsuperior() == centro_c.getId_centro_costo()) {
                     __DocumentoGemp documentoGemp = new __DocumentoGemp();
                     documentoGemp.setId_empresa(centro_c_inf.getId_empresa());
                     documentoGemp.setId_centro_costo(centro_c_inf.getId_centro_costo());
                     documentoGemp.setPeriodo_anno(periodo_anno);
                     documentoGemp.setCentro_costo_nivel(centro_c_inf.getNiveles());
                     Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoCostoVentasServicios(documentoGemp);
                     centro_c_inf.setTotal_meses(total_mesames);
                  }
               }
            }
         } else {
            for (_Centro_Costo centro_c_infx : ls_cc_inf) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(centro_c_infx.getId_empresa());
               documentoGemp.setId_centro_costo(centro_c_infx.getId_centro_costo());
               documentoGemp.setPeriodo_anno(periodo_anno);
               documentoGemp.setCentro_costo_nivel(centro_c_infx.getNiveles());
               Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoCostoVentasServicios(documentoGemp);
               centro_c_infx.setTotal_meses(total_mesames);
            }
         }

         return ls_cc_inf;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " calcularTotalesPorCentroCostoMenorNivelServicios. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public Double[] listarCentroCostoUtilidadBrutaVentasNetasPorcentajeUtilidades(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      Double[] total_ventas = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);

         for (_Centro_Costo cc : this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos)) {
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
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosIngreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Ingreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Ingreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Ingreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
               }

               totMesaMes[i] = sumTotalMes;
               total_ventas[i] = total_ventas[i] + sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         return total_ventas;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadBrutaVentasNetasPorcentajeUtilidades. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public Double[] listarCentroCostosUtilidadBrutaCostosVentasPorcentajeUtilidades(_Centro_Costo ccostos) {
      new ArrayList();
      List<_Centro_Costo> lscentro_costo_aux = new ArrayList<>();
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      List<_Centro_Costo> ls_cc_nivel3 = new ArrayList<>();
      new ArrayList();
      new ArrayList();
      Double[] total_ventas = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo6(Constantes.codigoFiltroTipoCentroCostoSeis);

         for (_Centro_Costo cc : this.centroCostoMapper.listarCentroCostosUtilidadBrutaCostoVentasTip6(ccostos)) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("null");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
                  total_ventas[i] = total_ventas[i] + sumTotalMes;
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo_tipo5 = this.centroCostoMapper.listarCentroCostosUtilidadBrutaVentasNetas(ccostos);
         int count = 0;

         for (_Centro_Costo cc : lscentro_costo_tipo5) {
            Double[] var10000 = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
            Double[] porcentaje = new Double[12];
            _Centro_Costo cc_aux = new _Centro_Costo();
            cc_aux.setId_centro_costo(cc.getId_centro_costo());
            switch (cc.getNiveles()) {
               case 1:
                  lscentro_costo_aux.add(cc);
                  lscentro_costo_aux = this.retornaCuentasConsumoPorCentroCostoPadre(lscentro_costo_aux, ccostos.getPeriodo_anno());

                  for (int a = 0; a < 12; a++) {
                     for (_Centro_Costo cencos : lscentro_costo_aux) {
                        total_ventas[a] = total_ventas[a] + cencos.getTotal_meses()[a];
                     }
                  }
                  break;
               case 2:
                  List<_Centro_Costo> ls_cc_nivel2 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel2(cc_aux);
                  ls_cc_nivel2 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel2, ccostos.getPeriodo_anno());

                  for (int a = 0; a < 12; a++) {
                     for (_Centro_Costo cencos : ls_cc_nivel2) {
                        total_ventas[a] = total_ventas[a] + cencos.getTotal_meses()[a];
                     }
                  }
                  break;
               case 3:
                  ls_cc_nivel3 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel3(cc_aux);
                  ls_cc_nivel3 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel3, ccostos.getPeriodo_anno());

                  for (int a = 0; a < 12; a++) {
                     for (_Centro_Costo cencos : ls_cc_nivel3) {
                        total_ventas[a] = total_ventas[a] + cencos.getTotal_meses()[a];
                     }
                  }
                  break;
               case 4:
                  List<_Centro_Costo> ls_cc_nivel4 = this.centroCostoMapper.listarCentroCostosPorIdPadreNivel4(cc_aux);
                  ls_cc_nivel4 = this.retornaCuentasConsumoPorCentroCostoPadre(ls_cc_nivel4, ccostos.getPeriodo_anno());

                  for (int a = 0; a < 12; a++) {
                     for (_Centro_Costo cencos : ls_cc_nivel3) {
                        total_ventas[a] = total_ventas[a] + cencos.getTotal_meses()[a];
                     }
                  }
            }

            count++;
         }

         _Cuenta c = new _Cuenta();
         c.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         c.setPeriodo_anno(ccostos.getPeriodo_anno());
         c.setId_empresa(ccostos.getId_empresa());
         c = this.cuentaService.retornaCuentaDAODAA(c);
         if (c != null && c.getId_cuenta() != null) {
            for (int i = 0; i < 12; i++) {
               total_ventas[i] = total_ventas[i] + c.getTotal_mesames()[i];
            }
         }

         return total_ventas;
      } catch (Exception var20) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadBrutaCostosVentasPorcentajeUtilidades. ERROR : " + var20.getMessage());
         throw var20;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public Double[] listarCentroCostosUtilidadOperativaPorcentajeUtilidades(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      Double[] total_utilidad = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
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
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
                  total_utilidad[i] = total_utilidad[i] + sumTotalMes;
               }

               totMesaMes[i] = sumTotalMes;
            }

            cc.setTotal_mesames(totMesaMes);
         }

         _Cuenta c = new _Cuenta();
         c.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         c.setPeriodo_anno(ccostos.getPeriodo_anno());
         c.setId_empresa(ccostos.getId_empresa());
         c = this.cuentaService.retornaCuentaDAODAA(c);
         if (c != null && c.getId_cuenta() != null) {
            for (int i = 0; i < 12; i++) {
               total_utilidad[i] = total_utilidad[i] + c.getTotal_mesames()[i];
            }
         }

         return total_utilidad;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadOperativaPorcentajeUtilidades. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public Map<String, Double[]> listarCentroCostosUtilidadNetaIgvPorcentajeUtilidades(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      Double[] total_utilidad_ingresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Double[] total_utilidad_egresos = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
      Map<String, Double[]> total_utilidad = new HashMap<>();

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         ccostos.setFiltro_tipo_centro_de_costo2(Constantes.codigoFiltroTipoCentroCostoDos);
         ccostos.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);

         for (_Centro_Costo cc : this.centroCostoMapper.listarCentroCostosUtilidadNetaIgv(ccostos)) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosIngreso(documentoGemp);
                     break;
                  case 2:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Ingreso(documentoGemp);
                     break;
                  case 3:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                        break;
                     }

                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Ingreso(documentoGemp);
                     break;
                  case 4:
                     if (cc.getId_tipo_centro_costo() != 1 && cc.getId_tipo_centro_costo() != 2) {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
                     } else {
                        lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Ingreso(documentoGemp);
                     }
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  if (doc.getIngreso() != null) {
                     total_utilidad_ingresos[i] = total_utilidad_ingresos[i] + doc.getSubtotal_soles();
                  } else {
                     total_utilidad_egresos[i] = total_utilidad_egresos[i] + doc.getSubtotal_soles();
                  }
               }
            }
         }

         total_utilidad.put("I", total_utilidad_ingresos);
         total_utilidad.put("E", total_utilidad_egresos);
         return total_utilidad;
      } catch (Exception var16) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostosUtilidadNetaIgvPorcentajeUtilidades. ERROR : " + var16.getMessage());
         throw var16;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @Override
   public Double[] listarCentroCostoUtilidadNetaPorcentajeUtilidades(_Centro_Costo ccostos) {
      new ArrayList();
      List<__DocumentoGemp> lsDocumentos = new ArrayList<>();
      new ArrayList();
      Double[] total_utilidad = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);

         for (_Centro_Costo cc : this.centroCostoMapper.listarCentroCostoUtilidadNeta(ccostos)) {
            Double[] totMesaMes = new Double[12];

            for (int i = 0; i < lsmeses.size(); i++) {
               Double sumTotalMes = 0.0;
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               documentoGemp.setId_empresa(cc.getId_empresa());
               documentoGemp.setId_centro_costo(cc.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setPeriodo_mes(((PeriodoMes)lsmeses.get(i)).getCod_pdo_mes());
               documentoGemp.setTipo_comportamiento("1");
               switch (cc.getNiveles()) {
                  case 1:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostosEgreso(documentoGemp);
                     break;
                  case 2:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos2Egreso(documentoGemp);
                     break;
                  case 3:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos3Egreso(documentoGemp);
                     break;
                  case 4:
                     lsDocumentos = this.documentoGempMapper.listarDocumentosporIdcentroCostos4Egreso(documentoGemp);
               }

               for (__DocumentoGemp doc : lsDocumentos) {
                  sumTotalMes = sumTotalMes + doc.getSubtotal_soles();
                  total_utilidad[i] = total_utilidad[i] + sumTotalMes;
               }
            }
         }

         return total_utilidad;
      } catch (Exception var14) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoUtilidadNetaPorcentajeUtilidades. ERROR : " + var14.getMessage());
         throw var14;
      }
   }

   @Override
   public Double[] retornaTotalIngresosOperativosFlujoCaja(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         ccostos.setFiltro_tipo_centro_de_costo1(Constantes.codigoFiltroTipoCentroCostoUno);
         ccostos.setFiltro_tipo_centro_de_costo5(Constantes.codigoFiltroTipoCentroCostoCinco);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosIngresosOperativos(ccostos);
         List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();
         if (lscentro_costo.size() > 0 && ((_Centro_Costo)lscentro_costo.get(0)).getId_centro_costo() != null) {
            for (_Centro_Costo centro_costo : lscentro_costo) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(ccostos.getId_empresa());
               documentoGemp.setId_centro_costo(centro_costo.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setCentro_costo_nivel(centro_costo.getNiveles());
               documentoGemp.setId_tipo_centro_costo(centro_costo.getId_tipo_centro_costo());
               Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoIngreso(documentoGemp);
               centro_costo.setTotal_mesames(total_mesames);
            }

            for (_Centro_Costo centro_costo : lscentro_costo) {
               for (int i = 0; i < centro_costo.getTotal_mesames().length; i++) {
                  total_meses[i] = total_meses[i] + centro_costo.getTotal_mesames()[i];
               }
            }
         }

         return total_meses;
      } catch (Exception var10) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalIngresosOperativosFlujoCaja. ERROR : " + var10.getMessage());
         throw var10;
      }
   }

   @Override
   public Double[] retornaTotalEgresosOperativosFlujoCaja(_Centro_Costo ccostos) {
      new ArrayList();
      new ArrayList();
      Double[] total_meses = new Double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

      try {
         ccostos.setFiltro_tipo_centro_de_costo3(Constantes.codigoFiltroTipoCentroCostoTres);
         ccostos.setFiltro_tipo_centro_de_costo4(Constantes.codigoFiltroTipoCentroCostoCuatro);
         ccostos.setFiltro_tipo_centro_de_costo6(Constantes.codigoFiltroTipoCentroCostoSeis);
         ccostos.setFiltro_tipo_centro_de_costo7(Constantes.codigoFiltroTipoCentroCostoSiete);
         List<_Centro_Costo> lscentro_costo = this.centroCostoMapper.listarCentroCostosEgresosOperativos(ccostos);
         if (lscentro_costo.size() > 0 && ((_Centro_Costo)lscentro_costo.get(0)).getId_centro_costo() != null) {
            Integer[] lsorder = new Integer[]{6, 4, 3, 7};
            List<_Centro_Costo> lscentro_costo_aux = new ArrayList<>();

            for (Integer orden : lsorder) {
               for (_Centro_Costo cc_orden : lscentro_costo) {
                  if (cc_orden.getId_tipo_centro_costo() == orden) {
                     lscentro_costo_aux.add(cc_orden);
                  }
               }
            }

            List<PeriodoMes> lsmeses = this.periodomes.listarPeriodoMes();

            for (_Centro_Costo centro_costo : lscentro_costo_aux) {
               __DocumentoGemp documentoGemp = new __DocumentoGemp();
               new ArrayList();
               documentoGemp.setId_empresa(centro_costo.getId_empresa());
               documentoGemp.setId_centro_costo(centro_costo.getId_centro_costo());
               documentoGemp.setPeriodo_anno(ccostos.getPeriodo_anno());
               documentoGemp.setCentro_costo_cuentas(new _Centro_Costo_Cuenta());
               documentoGemp.getCentro_costo_cuentas().setTipo_comportamiento_reporte2("1");
               documentoGemp.setCentro_costo_nivel(centro_costo.getNiveles());
               Double[] total_mesames = this.documentoServiceGemp.retornaDocumentoPorIdCentroCostoEgreso(documentoGemp);
               centro_costo.setTotal_mesames(total_mesames);
            }

            for (_Centro_Costo centro_costo : lscentro_costo_aux) {
               for (int i = 0; i < centro_costo.getTotal_mesames().length; i++) {
                  total_meses[i] = total_meses[i] + centro_costo.getTotal_mesames()[i];
               }
            }
         }

         return total_meses;
      } catch (Exception var13) {
         LOG.error(this.getClass().getSimpleName() + " retornaTotalEgresosOperativosFlujoCaja. ERROR : " + var13.getMessage());
         throw var13;
      }
   }

   @Override
   public _Centro_Costo listarCentroCostoPorTipoDesc(_Centro_Costo centrocosto) {
      new _Centro_Costo();

      try {
         return this.centroCostoMapper.listarCentroCostoPorTipoDesc(centrocosto);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarCentroCostoPorTipoDesc. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
