package com.ptech.gemp.controller;

import java.util.Date;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Porcentaje_Venta;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._Porcentaje_VentaService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/porcentajeVenta"})
public class _Porcentaje_VentaRestController {
   @Resource(
      name = "porcentajeVentaService"
   )
   _Porcentaje_VentaService porcentajeVentaService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornaPorcentajeVenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaPorcentajeVenta(@RequestBody @Validated _Porcentaje_Venta porcentajeVenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new _Porcentaje_Venta();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         _Porcentaje_Venta objs = this.porcentajeVentaService.retornaPorcentajeVenta(porcentajeVenta);
         if (objs != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("Transacción ejecutada correctamente");
            obj.setDefaultObj(objs);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornaTipoCobro. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaPorcentajeVenta",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            porcentajeVenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaPorcentajeVenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaPorcentajeVenta(@RequestBody @Validated _Porcentaje_Venta porcentajeVenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.porcentajeVentaService.insertaPorcentajeVenta(porcentajeVenta);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Porcentaje fue insertado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Porcentaje no fue insertado correctamente");
            throw new Exception("El Porcentaje no fue insertado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " insertaPorcentajeVenta. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertaPorcentajeVentaLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaPorcentajeVenta",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            porcentajeVenta
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizaPorcentajeVenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizaPorcentajeVenta(@RequestBody @Validated _Porcentaje_Venta porcentajeVenta, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.porcentajeVentaService.actualizaPorcentajeVenta(porcentajeVenta);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Porcentaje fue actualizado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Porcentaje no fue actualizado correctamente");
            throw new Exception("El Porcentaje no fue actualizado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarTipoOperacionIngreso. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarTipoOperacionIngresoLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizaPorcentajeVenta",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            porcentajeVenta
         );
      }
   }
}
