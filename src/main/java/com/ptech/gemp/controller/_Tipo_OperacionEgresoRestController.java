package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._TipoOperacionEgreso;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._Tipo_OperacionEgresoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/tipoOperacionEgreso"})
public class _Tipo_OperacionEgresoRestController {
   @Resource(
      name = "tipoOperacionEgresoService"
   )
   _Tipo_OperacionEgresoService tipoOperacionEgresoService;

   @RequestMapping(
      value = {"/retornaTipoOperacionEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipoOperacionEgreso(@RequestBody @Validated _TipoOperacionEgreso tipoOperacionEgreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.tipoOperacionEgresoService.retornaTipoOperacionEgreso(tipoOperacionEgreso);
         if (objtList != null && objtList.size() >= 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornaTipoCobro. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaTipoOperacionEgreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            tipoOperacionEgreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaTipoOperacionEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaTipoOperacionEgreso(@RequestBody @Validated _TipoOperacionEgreso tipoOperacionEgreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionEgresoService.insertaTipoOperacionEgreso(tipoOperacionEgreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo Operacion de Egreso fue insertado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Egreso no fue insertado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " insertaTipoOperacionEgreso. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertaTipoOperacionEgresoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaTipoOperacionEgreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionEgreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarTipoOperacionEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarTipoOperacionEgreso(@RequestBody @Validated _TipoOperacionEgreso tipoOperacionEgreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionEgresoService.actualizarTipoOperacionEgreso(tipoOperacionEgreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo Operacion de Egreso fue actualizado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Egreso no fue actualizado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarTipoOperacionEgreso. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarTipoOperacionEgresoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarTipoOperacionEgreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionEgreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/elimineTipoOperacionEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper elimineTipoOperacionEgreso(@RequestBody @Validated _TipoOperacionEgreso tipoOperacionEgreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.tipoOperacionEgresoService.eliminarTipoOperacionEgreso(tipoOperacionEgreso);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Tipo Operacion de Egreso fue eliminado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Tipo Operacion de Egreso no fue eliminado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " elimineTipoOperacionEgreso. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/elimineTipoOperacionEgresoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/elimineTipoOperacionEgreso",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            tipoOperacionEgreso
         );
      }
   }
}
