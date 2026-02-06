package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._CuentaService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/cuenta"})
public class _CuentaRestController {
   @Resource(
      name = "cuentaService"
   )
   _CuentaService cuentaService;
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   @Resource(
      name = "companyService"
   )
   _CompanyService companyService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCuenta(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.cuentaService.insertarCuenta(cuenta);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La cuenta fue insertada correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("La cuenta no fue insertada");
            throw new Exception("La cuenta no fue insertada");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " insertarCuenta. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/desahabilitarEmpresa",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuenta(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuenta(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listCuenta. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCuenta",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarCuenta(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.cuentaService.actualizarCuenta(cuenta);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La cuenta fue actualizada correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("La cuenta no fue actualizada correctamente");
            throw new Exception("La cuenta no fue actualizada correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarCuenta. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarCuentaLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarCuenta",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarCuenta(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.cuentaService.eliminarCuenta(cuenta);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La cuenta fue eliminada correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("La cuenta no fue eliminado");
            throw new Exception("La cuenta no fue eliminado");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarCuenta. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarCuentaLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarCuenta",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCuentaPorEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaPorEmpresa(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaPorEmpresa(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCuentaPorEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCuentaPorEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornarCuentaxIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaxIngreso(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaxIngreso(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornarCuentaxIngreso. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornarCuentaxIngreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornarCuentaxEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaxEgreso(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaxEgreso(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornarCuentaxEgreso. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornarCuentaxEgreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCuentaxConsumo"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaxConsumo(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaxConsumo(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCuentaxConsumo. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCuentaxConsumo",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaCuenta(@RequestBody @Validated _Datos_adicionales datos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new _Cuenta();
         _Cuenta e = this.cuentaService.listaCuenta(datos);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listaCuenta. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaCuenta",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCuentaPorEmpresaTipoCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaPorEmpresaTipoCuenta(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaPorEmpresaTipoCuenta(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCuentaPorEmpresaTipoCuenta. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCuentaPorEmpresaTipoCuenta",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCuentaDepreciacion"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuentaDepreciacion(@RequestBody @Validated _Cuenta cuenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.cuentaService.listarCuentaDepreciacion(cuenta);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCuentaDepreciacion. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCuentaDepreciacion",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cuenta
         );
      }
   }
}
