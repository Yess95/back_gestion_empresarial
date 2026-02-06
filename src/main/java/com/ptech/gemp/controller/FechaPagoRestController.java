package com.ptech.gemp.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.FechaPago;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.FechaPagoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/pub/fechapago"})
public class FechaPagoRestController {
   @Resource(
      name = "fechaPagoService"
   )
   FechaPagoService fechaPagoService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertar_fechaPago"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertar_fechaPago(@RequestBody @Validated FechaPago fecha) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         Date fecha_hoy = new Date();
         Timestamp fecha_actual = new Timestamp(fecha_hoy.getTime());
         fecha.setFecha_operacion(fecha_actual);
         fecha.setEstado(1);
         cat = this.fechaPagoService.insertar_fechaPago(fecha);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La fecha de pago fue insertado correctamente");
            response.setDefaultObj(cat);
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("La fecha de pago no fue insertado correctamente");
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " insertaFechaPago. ERROR : " + var6.getMessage());
         System.err.println("Linea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertar_fechaPago",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            fecha
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaFechaPago"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaFechaPago(@RequestBody @Validated FechaPago fecha, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.fechaPagoService.listaFechaPago(fecha);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("La fecha de pago fue listada correctamente");
            obj.setAaData(objtList);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setMsg("La fecha de pago no fue listada correctamente");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listaFechaPago. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaFechaPago",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            fecha
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarFechaPago"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarFechaPago(@RequestBody @Validated FechaPago fecha) throws Exception {
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El registro fue eliminado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El registro no fue eliminado");
            throw new Exception("Error inesperado, en la base de datos ó valor nulo.");
         }
      } catch (Exception var4) {
         System.out.println(this.getClass().getSimpleName() + " eliminarFechaPago. ERROR : " + var4.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarFechaPagoLinea nro : " + var4.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaFechaPago",
            var4.getStackTrace()[0].getFileName()
               + " => "
               + var4.getStackTrace()[0].getMethodName()
               + " => "
               + var4.getClass()
               + " => message: "
               + var4.getMessage()
               + "=> linea nro: "
               + var4.getStackTrace()[0].getLineNumber(),
            fecha
         );
      }
   }
}
