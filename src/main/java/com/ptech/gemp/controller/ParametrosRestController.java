package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import com.ptech.gemp.domain.Auditoria;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/parametros"})
public class ParametrosRestController {
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   Auditoria auditoria;
   Funciones funciones = new Funciones();

   @RequestMapping(
      value = {"/insertarGlobal"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarGlobal(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();

      try {
         Integer cat = 0;
         if (parametros.getTipo_cuenta()) {
            parametros.setGrupo("CUENTAS");
         } else {
            parametros.setGrupo("PARMGLOBAL");
            List<_Parametros> lsParam = this.parametrosService.listarUltimoRegistroGlobal(parametros);
            if (lsParam.size() > 0) {
               String string = ((_Parametros)lsParam.get(0)).getCodigo();
               String[] parts = string.split("-");
               int aux = Integer.parseInt(parts[1]) + 1;
               parametros.setCodigo(parts[0] + '-' + aux);
            } else {
               parametros.setCodigo("GLOBAL-1");
            }
         }

         parametros.setEstado(1);
         parametros.setId_empresa(0);
         cat = this.parametrosService.insertaRegistroGlobal(parametros);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El parametro ha sido guardado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El parametro no ha sido guardado correctamente");
         }

         return response;
      } catch (Exception var9) {
         System.out.println(this.getClass().getSimpleName() + "/insertarGloballinea nro:" + var9.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarGlobal",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/insertarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarEmpresa(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();

      try {
         Integer cat = 0;
         if (parametros.getTipo_cuenta()) {
            parametros.setGrupo("CUENTAS");
         } else {
            parametros.setGrupo("PARMEMPRESA");
            List<_Parametros> lsParam = this.parametrosService.listarUltimoRegistroEmpresa(parametros);
            if (lsParam.size() > 0) {
               String string = ((_Parametros)lsParam.get(0)).getCodigo();
               String[] parts = string.split("-");
               int aux = Integer.parseInt(parts[1]) + 1;
               parametros.setCodigo(parts[0] + '-' + aux);
            } else {
               parametros.setCodigo("EMPRESA-1");
            }
         }

         parametros.setEstado(1);
         cat = this.parametrosService.insertaRegistroEmpresa(parametros);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El parametro ha sido guardado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El parametro no ha sido guardado correctamente");
         }

         return response;
      } catch (Exception var9) {
         response.setEstado(Constantes.valTransaccionSinPermiso);
         response.setMsg("El parametro no ha sido guardado correctamente");
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarGlobal",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/updateparamEmpGlb"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper updateparamEmpresa(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         if (parametros.getId_parametros() != null) {
            cat = this.parametrosService.actualizarParamEmpGlb(parametros);
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
         }

         return response;
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " updateAlmacen. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/updateAlmacenLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/updateparamEmpGlb",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornalsPorEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornalsPorEmpresa(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();
      new Constantes();

      try {
         List lsAlmc = this.parametrosService.retornalsPorEmpresa(parametros);
         if (lsAlmc != null && lsAlmc.size() > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setAaData(lsAlmc);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornalsPorEmpresa. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornalsPorEmpresaLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornalsPorEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornalsGlobales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornalsGlobales(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();
      new Constantes();

      try {
         parametros.setId_empresa(0);
         List lsAlmc = this.parametrosService.retornalsGlobales(parametros);
         if (lsAlmc != null && lsAlmc.size() > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setAaData(lsAlmc);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornalsGlobales. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornalsGlobalesLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornalsGlobales",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornalsCuentasxEmpr"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornalsCuentasxEmpr(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();
      Constantes co = new Constantes();

      try {
         parametros.setGrupo("CUENTAS");
         List lsAlmc = this.parametrosService.retornalsCuentasxEmpr(parametros);
         if (lsAlmc != null && lsAlmc.size() > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setAaData(lsAlmc);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
            response.setAaData(lsAlmc);
         }

         return response;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornalsCuentasxEmpr. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornalsCuentasxEmprLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornalsCuentasxEmpr",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornaValorIGV"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaValorIGV(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         parametros.setCodigo("GLOBAL-1");
         parametros.setGrupo("PARMGLOBAL");
         _Parametros obj = this.parametrosService.retornaValIGV(parametros);
         if (obj != null) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setDefaultObj(obj);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " retornaValorIGV. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornaValorIGVLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornalsCuentasxEmpr",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornaValorISC"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaValorISC(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         parametros.setCodigo("GLOBAL-2");
         parametros.setGrupo("PARMGLOBAL");
         _Parametros obj = this.parametrosService.retornaValISC(parametros);
         if (obj != null) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setDefaultObj(obj);
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existe un valor para ISC");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " retornaValorISC. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornaValorISCLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaValorISC",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }

   @RequestMapping(
      value = {"/retornaTipoMoneda"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipoMoneda(@RequestBody @Validated _Parametros parametros, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new ArrayList();
      new Constantes();

      try {
         List objList = this.parametrosService.retornaParametrosPorGrupo(parametros);
         if (objList != null && objList.size() > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setAaData(objList);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
            response.setAaData(objList);
         }

         return response;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " /retornaTipoMoneda. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/retornaTipoMonedaLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaTipoMoneda",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            parametros
         );
      }
   }
}
