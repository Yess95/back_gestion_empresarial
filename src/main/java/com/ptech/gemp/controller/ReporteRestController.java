package com.ptech.gemp.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.ptech.gemp.domain.PeriodoMes;
import com.ptech.gemp.domain.Reporte;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Valores_Iniciales;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._Log;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.mappers.Valores_inicialesMapper;
import com.ptech.gemp.service.ExcelService;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service.PeriodoMesService;
import com.ptech.gemp.service.ReporteService;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._CuentaService;
import com.ptech.gemp.service._DatosAdicionalesService;
import com.ptech.gemp.service._DocumentoService;
import com.ptech.gemp.service._EgresoService;
import com.ptech.gemp.service._IngresoService;
import com.ptech.gemp.service._LogService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/reporte"})
public class ReporteRestController {
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   @Resource(
      name = "reporteService"
   )
   ReporteService reporteService;
   @Autowired
   _DocumentoService documentoService;
   @Autowired
   _LogService logService;
   @Autowired
   __DocumentoServiceGemp documentoServiceGemp;
   @Resource(
      name = "centroCostosService"
   )
   _Centro_CostoService centroCostosService;
   @Resource(
      name = "datosAdicionalesService"
   )
   _DatosAdicionalesService datosAdicionalesService;
   @Autowired
   PeriodoMesService periodomes;
   @Autowired
   _CuentaService cuentaService;
   @Autowired
   ExcelService excelService;
   @Autowired
   _EgresoService egresoService;
   @Autowired
   _IngresoService ingresoService;
   @Autowired
   _CompanyService companyService;
   @Autowired
   Valores_inicialesMapper valoresInicialesMapper;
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

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/excelFlujoMensual"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelFlujoMensual(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String src = "";
         String main = "";
         String resource = "";
         String rutabase = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";
         String excel_flujo_mensual = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var35 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(reporte.getId_empresa());
         cta.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Centro_Costo> ls_cc_ingresos_operativos = this.centroCostosService.listarCentroCostosIngresosOperativos(cc);
         List<_Centro_Costo> ls_cc_egresos_operativos = this.centroCostosService.listarCentroCostosEgresosOperativos(cc);
         List<_Cuenta> ls_cc_flujo_de_inversion = this.cuentaService.listarCuentasFlujodeInversion(cta);
         List<_Cuenta> ls_cc_ingresos_financieros = this.cuentaService.listarCuentasIngresosFinancieros(cta);
         List<_Cuenta> ls_cc_egresos_financiero = this.cuentaService.listarCuentaEgresosFinancieros(cta);
         List<List> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(ls_cc_ingresos_operativos);
         agrupa_lista.add(ls_cc_egresos_operativos);
         agrupa_lista.add(ls_cc_flujo_de_inversion);
         agrupa_lista.add(ls_cc_ingresos_financieros);
         agrupa_lista.add(ls_cc_egresos_financiero);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         _Parametros parr = new _Parametros();
         parr.setCodigo("FLJMEN");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_flujo_mensual = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_flujo_mensual;
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService.armarExcelFlujoMensual(fsIP, agrupa_lista, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "FLUJO DE CAJA MENSUAL" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var33) {
         System.out.println("" + var33.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelPruebaLinea nro : " + var33.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelFlujoMensual",
            var33.getStackTrace()[0].getFileName()
               + " => "
               + var33.getStackTrace()[0].getMethodName()
               + " => "
               + var33.getClass()
               + " => message: "
               + var33.getMessage()
               + "=> linea nro: "
               + var33.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelFlujoSemanal"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelFlujoSemanal(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         new Valores_Iniciales();
         new Valores_Iniciales();
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";
         String excel_flujo_semanal = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var46 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(reporte.getId_empresa());
         cta.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         _Log log1 = new _Log();
         log1.setMensage("270");
         this.logService.insertaMsgLog(log1);
         List<_Centro_Costo> ls_cc_egresos_operativos = this.centroCostosService.retornaListaFlujoOperativoSemanalEgresos(cc);
         List<_Centro_Costo> ls_cc_ingresos_operativos = this.centroCostosService.retornaListaCentroCostoRepFlujoSemIngresosOper(cc);
         List<_Centro_Costo> ls_cc_flujo_de_inversion = this.centroCostosService.listarCuentasFlujodeInversion(cta);
         List<_Centro_Costo> ls_cc_ingresos_financieros = this.centroCostosService.listarCuentasFlujoIngresosFinancierosSemanal(cta);
         List<_Centro_Costo> ls_cc_egresos_financiero = this.centroCostosService.listarCuentasFlujoEgresosFinancierosSemanal(cta);
         _Log log2 = new _Log();
         log2.setMensage("280");
         this.logService.insertaMsgLog(log2);
         List<List> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(ls_cc_ingresos_operativos);
         agrupa_lista.add(ls_cc_egresos_operativos);
         agrupa_lista.add(ls_cc_flujo_de_inversion);
         agrupa_lista.add(ls_cc_ingresos_financieros);
         agrupa_lista.add(ls_cc_egresos_financiero);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         company.setId_empresa(reporte.getId_empresa());
         _Log log3 = new _Log();
         log3.setMensage("297");
         this.logService.insertaMsgLog(log3);
         _Parametros parr = new _Parametros();
         parr.setCodigo("FLJSEM");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_flujo_semanal = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_flujo_semanal;
         FileInputStream fsIP = new FileInputStream(appPath);
         _Log log4 = new _Log();
         log4.setMensage("311");
         this.logService.insertaMsgLog(log4);
         XSSFWorkbook wb = this.excelService.armarExcelFlujoSemanal(fsIP, agrupa_lista, reporte.getPeriodo_anno(), company);
         _Log log5 = new _Log();
         log5.setMensage("315");
         this.logService.insertaMsgLog(log5);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "FLUJO DE CAJA SEMANAL" + ".xlsx";
         _Log log6 = new _Log();
         log6.setMensage(appPath2);
         this.logService.insertaMsgLog(log6);
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         _Log log7 = new _Log();
         log7.setMensage("326");
         this.logService.insertaMsgLog(log7);
         Path path = Paths.get(appPath2);
         data = Files.readAllBytes(path);
         _Log log8 = new _Log();
         log8.setMensage("331");
         this.logService.insertaMsgLog(log8);
         return data;
      } catch (IOException var42) {
         _Log log = new _Log();
         log.setMensage("excelFlujoSemanal \n" + var42.getMessage() + "\n Linea nro : " + var42.getStackTrace()[0].getLineNumber());
         this.logService.insertaMsgLog(log);
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelFlujoSemanal",
            var42.getStackTrace()[0].getFileName()
               + " => "
               + var42.getStackTrace()[0].getMethodName()
               + " => "
               + var42.getClass()
               + " => message: "
               + var42.getMessage()
               + "=> linea nro: "
               + var42.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelEstadoResultado"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelEstadoResultado(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String rutabase = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";
         String excel_estado_resultado = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var31 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Centro_Costo> var35 = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetas(cc);
         List<_Centro_Costo> ls_cc_costos_ventas = this.centroCostosService.listarCentroCostosUtilidadBrutaCostosVentas(cc);
         List<_Centro_Costo> ls_cc_utilidad_operativa = this.centroCostosService.listarCentroCostosUtilidadOperativa(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta_igv = this.centroCostosService.listarCentroCostosUtilidadNetaIgv(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta = this.centroCostosService.listarCentroCostoUtilidadNeta(cc);
         List<List<_Centro_Costo>> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(var35);
         agrupa_lista.add(ls_cc_costos_ventas);
         agrupa_lista.add(ls_cc_utilidad_operativa);
         agrupa_lista.add(ls_cc_utilidad_neta_igv);
         agrupa_lista.add(ls_cc_utilidad_neta);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         _Parametros parr = new _Parametros();
         parr.setCodigo("ESTRES");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_estado_resultado = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_estado_resultado;
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService.armarExcelEstadoResultado(fsIP, agrupa_lista, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "ESTADO DE RESULTADOS" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (Exception var29) {
         System.out.println("" + var29.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelEstadoResultado",
            var29.getStackTrace()[0].getFileName()
               + " => "
               + var29.getStackTrace()[0].getMethodName()
               + " => "
               + var29.getClass()
               + " => message: "
               + var29.getMessage()
               + "=> linea nro: "
               + var29.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/excelEstadoResultadoResumen"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelEstadoResultadoResumen(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_estado_resultado_resumen = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var41 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Datos_adicionales> ls_datos_depreciacion_Op = new ArrayList<>();
         List<_Datos_adicionales> ls_datos_depreciacion_Ad = new ArrayList<>();
         new ArrayList();
         new ArrayList();
         _Datos_adicionales datos = new _Datos_adicionales();
         _Cuenta cuenta = new _Cuenta();
         List<_Centro_Costo> var45 = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetasResumen(cc);
         List<Double[]> porcentaje_cc = null;
         if (var45 != null && var45.size() > 0) {
            porcentaje_cc = ((_Centro_Costo)var45.get(0)).getPorcentaje_cc();
         }

         List<_Centro_Costo> ls_cc_costos_ventas = this.centroCostosService.listarCentroCostosUtilidadBrutaCostosVentasResumen(cc, porcentaje_cc);
         List<_Centro_Costo> ls_cc_utilidad_operativa = this.centroCostosService.listarCentroCostosUtilidadOperativaResumen(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta_igv = this.centroCostosService.listarCentroCostosUtilidadNetaIgvResumen(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta = this.centroCostosService.listarCentroCostoUtilidadNetaResumen(cc);
         cuenta.setId_empresa(reporte.getId_empresa());
         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         List<_Cuenta> ls_depreciacion_Operativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Operativo) {
            for (PeriodoMes mes : var41) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Op.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Op);
         }

         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         List<_Cuenta> ls_depreciacion_Administrativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Administrativo) {
            for (PeriodoMes mes : var41) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Ad.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Ad);
         }

         List<List<_Centro_Costo>> agrupa_lista = new ArrayList<>();
         List<List<_Cuenta>> agrupa_lista_cuenta_dep = new ArrayList<>();
         agrupa_lista.add(var45);
         agrupa_lista.add(ls_cc_costos_ventas);
         agrupa_lista.add(ls_cc_utilidad_operativa);
         agrupa_lista.add(ls_cc_utilidad_neta_igv);
         agrupa_lista.add(ls_cc_utilidad_neta);
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Operativo);
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Administrativo);
         _Parametros parr = new _Parametros();
         parr.setCodigo("ESTRESRES");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_estado_resultado_resumen = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_estado_resultado_resumen;
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaEmpresaPorIdempresa(company);
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService.armarExcelEstadoResultadoResumen(fsIP, agrupa_lista, agrupa_lista_cuenta_dep, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "ESTADO DE RESULTADOS R PRODUCTORA" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (Exception var39) {
         System.out.println("" + var39.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelEstadoResultadoResumen",
            var39.getStackTrace()[0].getFileName()
               + " => "
               + var39.getStackTrace()[0].getMethodName()
               + " => "
               + var39.getClass()
               + " => message: "
               + var39.getMessage()
               + "=> linea nro: "
               + var39.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelCuentasPagar"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelCuentasPagar(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_cuentas_pagar = "";
         String rutaExcelPrueba = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         _Parametros parr = new _Parametros();
         parr.setCodigo("CUPAGAR");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_cuentas_pagar = parr.getValor();
         new ArrayList();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_cuentas_pagar;
         FileInputStream fsIP = new FileInputStream(appPath);
         _Egreso egreso = new _Egreso();
         egreso.setId_empresa(reporte.getId_empresa());
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         new ArrayList();
         new _Company();
         List<_Egreso> lsEgreso = this.egresoService.listarEgresosPorPagar(egreso);
         _Company lsEmpresa = this.companyService.retornaEmpresaPorIdempresa(company);
         XSSFWorkbook wb = this.excelService.armarExcelCuentasPagar(fsIP, lsEgreso, lsEmpresa);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "CUENTAS POR PAGAR" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var28) {
         System.out.println("" + var28.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelCuentasPagarLinea nro : " + var28.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelCuentasPagar",
            var28.getStackTrace()[0].getFileName()
               + " => "
               + var28.getStackTrace()[0].getMethodName()
               + " => "
               + var28.getClass()
               + " => message: "
               + var28.getMessage()
               + "=> linea nro: "
               + var28.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelCuentasCobrar"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelCuentasCobrar(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_cuentas_cobrar = "";
         String rutaExcelPrueba = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         _Parametros parr = new _Parametros();
         parr.setCodigo("CUCOBRAR");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_cuentas_cobrar = parr.getValor();
         new ArrayList();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_cuentas_cobrar;
         FileInputStream fsIP = new FileInputStream(appPath);
         _Ingreso ingreso = new _Ingreso();
         ingreso.setId_empresa(reporte.getId_empresa());
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         new ArrayList();
         new _Company();
         List<_Ingreso> lsIngreso = this.ingresoService.listarIngresosPorCobrar(ingreso);
         _Company lsEmpresa = this.companyService.retornaEmpresaPorIdempresa(company);
         XSSFWorkbook wb = this.excelService.armarExcelCuentasCobrar(fsIP, lsIngreso, lsEmpresa);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "CUENTAS POR COBRAR" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var28) {
         System.out.println("" + var28.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelPruebaLinea nro : " + var28.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelCuentasCobrar",
            var28.getStackTrace()[0].getFileName()
               + " => "
               + var28.getStackTrace()[0].getMethodName()
               + " => "
               + var28.getClass()
               + " => message: "
               + var28.getMessage()
               + "=> linea nro: "
               + var28.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelDistribucionVenta"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelDistribucionVenta(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_distribucion_venta = "";
         String rutaExcelPrueba = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         _Parametros parr = new _Parametros();
         parr.setCodigo("DISVENTA");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_distribucion_venta = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_distribucion_venta;
         FileInputStream fsIP = new FileInputStream(appPath);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         String ano = reporte.getPeriodo_anno();
         new _Company();
         _Company lsEmpresa = this.companyService.retornaEmpresaPorIdempresa(company);
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         List<_Centro_Costo> ls_cc_ventas_netas = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetasPorcentaje(cc);
         XSSFWorkbook wb = this.excelService.armarExcelDistribucionVenta(fsIP, lsEmpresa, ano, ls_cc_ventas_netas);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "DISTRIBUICION VENTA" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var28) {
         System.out.println("" + var28.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelPruebaLinea nro : " + var28.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelDistribucionVenta",
            var28.getStackTrace()[0].getFileName()
               + " => "
               + var28.getStackTrace()[0].getMethodName()
               + " => "
               + var28.getClass()
               + " => message: "
               + var28.getMessage()
               + "=> linea nro: "
               + var28.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/excelFlujoMensualServicio"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelFlujoMensualServicio(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_flujo_mensual = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var34 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(reporte.getId_empresa());
         cta.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Centro_Costo> ls_cc_ingresos_operativos = this.centroCostosService.listarCentroCostosIngresosOperativos(cc);
         List<_Centro_Costo> ls_cc_egresos_operativos = this.centroCostosService.listarCentroCostosEgresosOperativosServicios(cc);
         List<_Cuenta> ls_cc_flujo_de_inversion = this.cuentaService.listarCuentasFlujodeInversion(cta);
         List<_Cuenta> ls_cc_ingresos_financieros = this.cuentaService.listarCuentasIngresosFinancieros(cta);
         List<_Cuenta> ls_cc_egresos_financiero = this.cuentaService.listarCuentaEgresosFinancieros(cta);
         List<List> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(ls_cc_ingresos_operativos);
         agrupa_lista.add(ls_cc_egresos_operativos);
         agrupa_lista.add(ls_cc_flujo_de_inversion);
         agrupa_lista.add(ls_cc_ingresos_financieros);
         agrupa_lista.add(ls_cc_egresos_financiero);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         _Parametros parr = new _Parametros();
         parr.setCodigo("FLJMEN");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_flujo_mensual = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_flujo_mensual;
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService.armarExcelFlujoMensual(fsIP, agrupa_lista, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "FLUJO DE CAJA MENSUAL SERVICIO" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var32) {
         System.out.println("" + var32.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelPruebaLinea nro : " + var32.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelFlujoMensualServicio",
            var32.getStackTrace()[0].getFileName()
               + " => "
               + var32.getStackTrace()[0].getMethodName()
               + " => "
               + var32.getClass()
               + " => message: "
               + var32.getMessage()
               + "=> linea nro: "
               + var32.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/excelFlujoSemanalServicio"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelFlujoSemanalServicio(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcelBase = "";
         String excel_flujo_semanal = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var34 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(reporte.getId_empresa());
         cta.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Centro_Costo> ls_cc_ingresos_operativos = this.centroCostosService.retornaListaCentroCostoRepFlujoSemIngresosOper(cc);
         List<_Centro_Costo> ls_cc_egresos_operativos = this.centroCostosService.retornaListaFlujoOperativoSemanalEgresosServicios(cc);
         List<_Centro_Costo> ls_cc_flujo_de_inversion = this.centroCostosService.listarCuentasFlujodeInversion(cta);
         List<_Centro_Costo> ls_cc_ingresos_financieros = this.centroCostosService.listarCuentasFlujoIngresosFinancierosSemanal(cta);
         List<_Centro_Costo> ls_cc_egresos_financiero = this.centroCostosService.listarCuentasFlujoEgresosFinancierosSemanal(cta);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         List<List> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(ls_cc_ingresos_operativos);
         agrupa_lista.add(ls_cc_egresos_operativos);
         agrupa_lista.add(ls_cc_flujo_de_inversion);
         agrupa_lista.add(ls_cc_ingresos_financieros);
         agrupa_lista.add(ls_cc_egresos_financiero);
         _Parametros parr = new _Parametros();
         parr.setCodigo("FLJSEM");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_flujo_semanal = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_flujo_semanal;
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService.armarExcelFlujoSemanal(fsIP, agrupa_lista, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "FLUJO DE CAJA SEMANAL SERVICIO" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var31) {
         _Log log = new _Log();
         log.setMensage("excelFlujoSemanalServicio \n" + var31.getMessage() + "\n Linea nro : " + var31.getStackTrace()[0].getLineNumber());
         this.logService.insertaMsgLog(log);
         System.out.println("" + var31.getMessage());
         System.err.println(this.getClass().getSimpleName() + "/excelFlujoSemanalServicioLinea nro : " + var31.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelFlujoSemanalServicio",
            var31.getStackTrace()[0].getFileName()
               + " => "
               + var31.getStackTrace()[0].getMethodName()
               + " => "
               + var31.getClass()
               + " => message: "
               + var31.getMessage()
               + "=> linea nro: "
               + var31.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/excelEstadoResultadoResumenEmpServicios"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelEstadoResultadoResumenEmpServicios(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_estado_resultado_resumen = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var40 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Datos_adicionales> ls_datos_depreciacion_Op = new ArrayList<>();
         List<_Datos_adicionales> ls_datos_depreciacion_Ad = new ArrayList<>();
         new ArrayList();
         new ArrayList();
         _Datos_adicionales datos = new _Datos_adicionales();
         _Cuenta cuenta = new _Cuenta();
         List<_Centro_Costo> var44 = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetasResumen(cc);
         List<_Centro_Costo> ls_cc_costos_ventas = this.centroCostosService.listarCentroCostosUtilidadBrutaCostosVentasResumenEServicios(cc);
         List<_Centro_Costo> ls_cc_utilidad_operativa = this.centroCostosService.listarCentroCostosUtilidadOperativaResumen(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta_igv = this.centroCostosService.listarCentroCostosUtilidadNetaIgvResumen(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta = this.centroCostosService.listarCentroCostoUtilidadNetaResumen(cc);
         cuenta.setId_empresa(reporte.getId_empresa());
         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         List<_Cuenta> ls_depreciacion_Operativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Operativo) {
            for (PeriodoMes mes : var40) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Op.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Op);
         }

         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         List<_Cuenta> ls_depreciacion_Administrativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Administrativo) {
            for (PeriodoMes mes : var40) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Ad.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Ad);
         }

         List<List<_Centro_Costo>> agrupa_lista = new ArrayList<>();
         List<List<_Cuenta>> agrupa_lista_cuenta_dep = new ArrayList<>();
         agrupa_lista.add(var44);
         agrupa_lista.add(ls_cc_costos_ventas);
         agrupa_lista.add(ls_cc_utilidad_operativa);
         agrupa_lista.add(ls_cc_utilidad_neta_igv);
         agrupa_lista.add(ls_cc_utilidad_neta);
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Operativo);
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Administrativo);
         _Parametros parr = new _Parametros();
         parr.setCodigo("ESTRESRESSERV");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_estado_resultado_resumen = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_estado_resultado_resumen;
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaEmpresaPorIdempresa(company);
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService
            .armarExcelEstadoResultadoResumenEServicios(fsIP, agrupa_lista, agrupa_lista_cuenta_dep, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "ESTADO DE RESULTADOS R SERVICIO" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (Exception var38) {
         System.out.println("" + var38.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelEstadoResultadoResumenEmpServicios",
            var38.getStackTrace()[0].getFileName()
               + " => "
               + var38.getStackTrace()[0].getMethodName()
               + " => "
               + var38.getClass()
               + " => message: "
               + var38.getMessage()
               + "=> linea nro: "
               + var38.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }

   @RequestMapping(
      value = {"/excelEstadoResultadoEServicios"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] excelEstadoResultadoEServicios(@RequestBody @Validated Reporte reporte, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String directorio = System.getProperty("user.dir");
         String separador = System.getProperty("file.separator");
         new ResponseWrapper();
         _Parametros par = new _Parametros();
         new ArrayList();
         par.setGrupo("INI");
         List<_Parametros> lspar = this.parametrosService.retornaParametrosPorGrupo(par);
         String file = "";
         String rutabase = "";
         String rutaExcel = "";
         String excel_estado_resultado = "";
         String rutaExcelBase = "";
         String rutaExcelOutput = "";

         for (_Parametros parametro : lspar) {
            if (parametro.getCodigo().equals("DIRBAS")) {
               String[] dir = parametro.getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELBASE")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelBase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (parametro.getCodigo().equals("DIREXCELOUT")) {
               String[] dir = parametro.getValor().split("\\|");
               rutaExcelOutput = dir[0] + separador + dir[1] + separador + dir[2];
            }
         }

         new ArrayList();
         List<PeriodoMes> var40 = this.periodomes.listarPeriodoMes();
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(reporte.getId_empresa());
         cc.setPeriodo_anno(reporte.getPeriodo_anno());
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         new ArrayList();
         List<_Datos_adicionales> ls_datos_depreciacion_Op = new ArrayList<>();
         List<_Datos_adicionales> ls_datos_depreciacion_Ad = new ArrayList<>();
         _Cuenta cuenta = new _Cuenta();
         _Datos_adicionales datos = new _Datos_adicionales();
         List<_Centro_Costo> var44 = this.centroCostosService.listarCentroCostoUtilidadBrutaVentasNetas(cc);
         List<_Centro_Costo> ls_cc_costos_ventas = this.centroCostosService.listarCentroCostoUtilidadBrutaCostoVentasServicios(cc);
         List<_Centro_Costo> ls_cc_utilidad_operativa = this.centroCostosService.listarCentroCostosUtilidadOperativa(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta_igv = this.centroCostosService.listarCentroCostosUtilidadNetaIgv(cc);
         List<_Centro_Costo> ls_cc_utilidad_neta = this.centroCostosService.listarCentroCostoUtilidadNeta(cc);
         cuenta.setId_empresa(reporte.getId_empresa());
         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO OPERATIVO");
         List<_Cuenta> ls_depreciacion_Operativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Operativo) {
            for (PeriodoMes mes : var40) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Op.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Op);
         }

         cuenta.setCod_tipo_cuenta("DEPRECIACION ACTIVO ADMINISTRATIVO /VENTAS");
         List<_Cuenta> ls_depreciacion_Administrativo = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);

         for (_Cuenta c : ls_depreciacion_Administrativo) {
            for (PeriodoMes mes : var40) {
               datos.setId_cuenta(c.getId_cuenta());
               datos.setAno(reporte.getPeriodo_anno());
               datos.setMes(mes.getCod_pdo_mes());
               datos = this.datosAdicionalesService.RetornaDepreciacion(datos);
               if (datos == null) {
                  datos = new _Datos_adicionales();
                  datos.setDepreciacion(0.0);
               }

               ls_datos_depreciacion_Ad.add(datos);
            }

            c.setLsDatosAdicionales(ls_datos_depreciacion_Ad);
         }

         List<List<_Cuenta>> agrupa_lista_cuenta_dep = new ArrayList<>();
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Operativo);
         agrupa_lista_cuenta_dep.add(ls_depreciacion_Administrativo);
         List<List<_Centro_Costo>> agrupa_lista = new ArrayList<>();
         agrupa_lista.add(var44);
         agrupa_lista.add(ls_cc_costos_ventas);
         agrupa_lista.add(ls_cc_utilidad_operativa);
         agrupa_lista.add(ls_cc_utilidad_neta_igv);
         agrupa_lista.add(ls_cc_utilidad_neta);
         _Company company = new _Company();
         company.setId_empresa(reporte.getId_empresa());
         company = this.companyService.retornaCompanyPorIdempresaRepo(company);
         _Parametros parr = new _Parametros();
         parr.setCodigo("ESTRESSERV");
         parr = this.parametrosService.retornaObjParametrosPorCodigo(parr);
         excel_estado_resultado = parr.getValor();
         String appPath = directorio + separador + rutabase + separador + rutaExcelBase + separador + excel_estado_resultado;
         FileInputStream fsIP = new FileInputStream(appPath);
         XSSFWorkbook wb = this.excelService
            .armarExcelEstadoResultadoEServicios(fsIP, agrupa_lista, agrupa_lista_cuenta_dep, reporte.getPeriodo_anno(), company);
         fsIP.close();
         String appPath2 = directorio + separador + rutabase + separador + rutaExcelOutput + separador + "ESTADO DE RESULTADOS SERVICIO" + ".xlsx";
         FileOutputStream output_file = new FileOutputStream(new File(appPath2));
         wb.write(output_file);
         output_file.close();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (Exception var38) {
         System.out.println("" + var38.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelEstadoResultadoEServicios",
            var38.getStackTrace()[0].getFileName()
               + " => "
               + var38.getStackTrace()[0].getMethodName()
               + " => "
               + var38.getClass()
               + " => message: "
               + var38.getMessage()
               + "=> linea nro: "
               + var38.getStackTrace()[0].getLineNumber(),
            reporte
         );
      }
   }
}
