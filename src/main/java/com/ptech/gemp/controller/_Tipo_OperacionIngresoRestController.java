package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._TipoOperacionIngreso;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._Tipo_OperacionIngresoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/tipoOperacionIngreso"})
public class _Tipo_OperacionIngresoRestController {
   @Resource(
      name = "tipoOperacionIngresoService"
   )
   _Tipo_OperacionIngresoService tipoOperacionIngresoService;

   @RequestMapping(
      value = {"/retornaTipoOperacionIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipoOperacionIngreso(@RequestBody @Validated _TipoOperacionIngreso tipoOperacionIngreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.tipoOperacionIngresoService.retornaTipoOperacionIngreso(tipoOperacionIngreso);
         if (objtList != null && objtList.size() >= 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornaTipoCobro. ERROR : " + var7.getMessage());
         obj.setEstado(Constantes.valTransaccionErrornull);
         throw new Exception("Error inesperado, en la base de datos ó valor nulo.");
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaTipoOperacionIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaTipoOperacionIngreso(@RequestBody @Validated _TipoOperacionIngreso tipoOperacionIngreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionIngresoService.insertaTipoOperacionIngreso(tipoOperacionIngreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo Operacion de Ingreso fue insertado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Ingreso no fue insertado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " insertaTipoOperacionIngreso. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaTipoOperacionIngreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionIngreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarTipoOperacionIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarTipoOperacionIngreso(@RequestBody @Validated _TipoOperacionIngreso tipoOperacionIngreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionIngresoService.actualizarTipoOperacionIngreso(tipoOperacionIngreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo de cobro fue actualizado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Ingreso no fue actualizado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarTipoOperacionIngreso. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarTipoOperacionIngreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionIngreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarTipoOperacionIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarTipoOperacionIngreso(@RequestBody @Validated _TipoOperacionIngreso tipoOperacionIngreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionIngresoService.eliminarTipoOperacionIngreso(tipoOperacionIngreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo Operacion de Ingreso fue eliminado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Ingreso no fue eliminado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " eliminarTipoOperacionIngreso. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarTipoOperacionIngreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionIngreso
         );
      }
   }
}
