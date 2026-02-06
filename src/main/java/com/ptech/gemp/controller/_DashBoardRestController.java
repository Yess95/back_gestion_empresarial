package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.DashBoard;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.service._CuentaService;
import com.ptech.gemp.service._DashBoardService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/dashboard"})
public class _DashBoardRestController {
   @Resource(
      name = "dashboardService"
   )
   _DashBoardService dashboardService;
   @Resource(
      name = "centroCostosService"
   )
   _Centro_CostoService centroCostosService;
   @Autowired
   _CuentaService cuentaService;

   @RequestMapping(
      value = {"/retornaVentaClientexDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaVentaClientexDocumento(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      DashBoard dash = new DashBoard();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            dash = this.dashboardService.retornaVentaClientexDocumento(cliente);
            if (dash != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setDefaultObj(dash);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setDefaultObj(dash);
            }
         } catch (Exception var11) {
            System.out.println(this.getClass().getSimpleName() + " listCliente. ERROR : " + var11.getMessage());
            obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setDefaultObj(dash);
         }

         return obj;
      } catch (Exception var12) {
         System.out.println(this.getClass().getSimpleName() + " retornaVentaClientexDocumento. ERROR : " + var12.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaVentaClientexDocumento",
            var12.getStackTrace()[0].getFileName()
               + " => "
               + var12.getStackTrace()[0].getMethodName()
               + " => "
               + var12.getClass()
               + " => message: "
               + var12.getMessage()
               + "=> linea nro: "
               + var12.getStackTrace()[0].getLineNumber(),
            cliente
         );
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/retornarVentaAnioCCT5"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornarVentaAnioCCT5(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            objtList = this.dashboardService.retornaVentaDelAnio(company);
            if (objtList != null && objtList.size() > 0) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setAaData(objtList);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setAaData(objtList);
            }
         } catch (Exception var11) {
            System.out.println(this.getClass().getSimpleName() + " listCliente. ERROR : " + var11.getMessage());
            obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var12) {
         System.out.println(this.getClass().getSimpleName() + " retornarVentaAnioCCT5. ERROR : " + var12.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornarVentaAnioCCT5",
            var12.getStackTrace()[0].getFileName()
               + " => "
               + var12.getStackTrace()[0].getMethodName()
               + " => "
               + var12.getClass()
               + " => message: "
               + var12.getMessage()
               + "=> linea nro: "
               + var12.getStackTrace()[0].getLineNumber(),
            company
         );
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/evolucionDeGastosOperativos"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper evolucionDeGastosOperativos(@RequestBody @Validated DashBoard dash, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new DashBoard();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         DashBoard objtList = this.dashboardService.evolucionDeGastosOperativos(dash);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setDefaultObj(objtList);
         }

         return obj;
      } catch (Exception var10) {
         System.out.println(this.getClass().getSimpleName() + " evolucionDeGastosOperativos. ERROR : " + var10.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/evolucionDeGastosOperativos",
            var10.getStackTrace()[0].getFileName()
               + " => "
               + var10.getStackTrace()[0].getMethodName()
               + " => "
               + var10.getClass()
               + " => message: "
               + var10.getMessage()
               + "=> linea nro: "
               + var10.getStackTrace()[0].getLineNumber(),
            dash
         );
      } finally {
         ;
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarPorcentajeVentasNetas"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarPorcentajeVentasNetas(@RequestBody @Validated DashBoard dashboard, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new DashBoard();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         DashBoard dash = this.dashboardService.listarPorcentajeVentasNetas(dashboard);
         if (dash != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(dash);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setDefaultObj(dash);
         }

         return obj;
      } catch (Exception var10) {
         System.out.println(this.getClass().getSimpleName() + " listarPorcentajeVentasNetas. ERROR : " + var10.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarPorcentajeVentasNetas",
            var10.getStackTrace()[0].getFileName()
               + " => "
               + var10.getStackTrace()[0].getMethodName()
               + " => "
               + var10.getClass()
               + " => message: "
               + var10.getMessage()
               + "=> linea nro: "
               + var10.getStackTrace()[0].getLineNumber(),
            dashboard
         );
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/listarSaldosFinales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarSaldosFinales(@RequestBody @Validated DashBoard dashboard, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new DashBoard();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         _Centro_Costo cc = new _Centro_Costo();
         cc.setId_empresa(dashboard.getId_empresa());
         cc.setPeriodo_anno(dashboard.getPeriodo_anno());
         _Cuenta cta = new _Cuenta();
         cta.setId_empresa(dashboard.getId_empresa());
         cta.setPeriodo_anno(dashboard.getPeriodo_anno());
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
         DashBoard dash = this.dashboardService.listarSaldosFinales(agrupa_lista, dashboard);
         if (dash != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(dash);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setDefaultObj(dash);
         }

         return obj;
      } catch (Exception var17) {
         System.out.println(this.getClass().getSimpleName() + " listarSaldosFinales. ERROR : " + var17.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarSaldosFinales",
            var17.getStackTrace()[0].getFileName()
               + " => "
               + var17.getStackTrace()[0].getMethodName()
               + " => "
               + var17.getClass()
               + " => message: "
               + var17.getMessage()
               + "=> linea nro: "
               + var17.getStackTrace()[0].getLineNumber(),
            dashboard
         );
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/listarPorcentajeUtilidades"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarPorcentajeUtilidades(@RequestBody @Validated DashBoard dashboard, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.dashboardService.listarPorcentajeUtilidades(dashboard);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var10) {
         System.out.println(this.getClass().getSimpleName() + " listarPorcentajeUtilidades. ERROR : " + var10.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarPorcentajeUtilidades",
            var10.getStackTrace()[0].getFileName()
               + " => "
               + var10.getStackTrace()[0].getMethodName()
               + " => "
               + var10.getClass()
               + " => message: "
               + var10.getMessage()
               + "=> linea nro: "
               + var10.getStackTrace()[0].getLineNumber(),
            dashboard
         );
      } finally {
         ;
      }
   }
}
