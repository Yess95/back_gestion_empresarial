package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Sutipodocumento;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.SutipodocumentoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/sutipodocumento"})
public class SutipodocumentoRestController {
   @Resource(
      name = "sutipodocumentoService"
   )
   SutipodocumentoService sutipodocumentoService;

   @RequestMapping(
      value = {"/retornaSutipodocumentoPorEstado"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaSutipodocumentoPorEstado(@RequestBody @Validated Sutipodocumento sutipodocumento, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.sutipodocumentoService.retornaSutipodocumentoPorEstado(sutipodocumento);
         if (objtList != null && objtList.size() > 0) {
            obj.setMsg("Transacción ejecutada correctamente");
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/excelEstadoResultadoEServicios",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            sutipodocumento
         );
      }
   }

   @RequestMapping(
      value = {"/retornacomboSutipodocumentoidentidad"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper comboSutipodocumentoidentidad(HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.sutipodocumentoService.comboSutipodocumentoidentidad();
         if (objtList != null && objtList.size() > 0) {
            obj.setMsg("Transacción ejecutada correctamente");
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var6) {
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornacomboSutipodocumentoidentidad",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            null
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarSutipodocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarSutipodocumento(@RequestBody @Validated Sutipodocumento suTipoDocumento, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer a = null;
         Integer b = 0;
         Integer c = 0;
         Integer d = null;
         a = this.sutipodocumentoService.verificarSutipodocumento(suTipoDocumento);
         if (a == 0) {
            suTipoDocumento.setEstado(1);
            b = this.sutipodocumentoService.insertarSutipodocumento(suTipoDocumento);
         }

         if (a > 0) {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El CodSunat ya existe , intente con otra");
         } else {
            if (a == null) {
               obj.setEstado(Constantes.valTransaccionErrornull);
               obj.setMsg("El tipo de documento no fue insertado correctamente");
               throw new Exception("El tipo de documento no fue actualizado correctamente");
            }

            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El tipo de documento fue insertado correctamente");
         }

         return obj;
      } catch (Exception var9) {
         System.out.println(this.getClass().getSimpleName() + " insertarSutipodocumento. ERROR : " + var9.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertarSutipodocumentoLinea nro : " + var9.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarSutipodocumento",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            suTipoDocumento
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarSutipodocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarSutipodocumento(@RequestBody @Validated Sutipodocumento suTipoDocumento, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.sutipodocumentoService.actualizarSutipodocumento(suTipoDocumento);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El tipo de documento fue actualizado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El tipo de documento no fue actualizado correctamente");
            throw new Exception("El tipo de documento no fue actualizado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarSutipodocumento. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarSutipodocumentoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarSutipodocumento",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            suTipoDocumento
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarSutipodocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarSutipodocumento(@RequestBody @Validated Sutipodocumento suTipoDocumento, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.sutipodocumentoService.eliminarSutipodocumento(suTipoDocumento);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El tipo de documento fue eliminado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El tipo de documento no fue eliminado correctamente");
            throw new Exception("El tipo de documento no fue eliminado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " eliminarSutipodocumento. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarSutipodocumentoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarSutipodocumento",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            suTipoDocumento
         );
      }
   }
}
