package com.ptech.gemp.controller;

import java.util.Date;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Valores_Iniciales;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.Valores_InicialesService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/valoresIniciales"})
public class ValoresInicialesRestController {
   @Resource(
      name = "valores_adicionalesService"
   )
   Valores_InicialesService valores_adicionalesService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarValoresInciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarValoresInciales(@RequestBody @Validated Valores_Iniciales valores, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new Valores_Iniciales();

      try {
         Integer cat = 0;
         Valores_Iniciales objd = this.valores_adicionalesService.listaValoresPorAño(valores);
         if (objd == null) {
            cat = this.valores_adicionalesService.insertarValoresInciales(valores);
         } else if (objd != null) {
            valores.setId_valores_iniciales(objd.getId_valores_iniciales());
            cat = this.valores_adicionalesService.actualizarValoresIniciales(valores);
         }

         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El valor inicial fue insertado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El valor inicial no fue insertado correctamente");
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertarDatosAdicionales. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertarDatosAdicionalesLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarValoresInciales",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            valores
         );
      }
   }

   @RequestMapping(
      value = {"/RetornarValoreInicialxano"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper RetornarValoreInicialxano(@RequestBody @Validated Valores_Iniciales valores, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new Valores_Iniciales();

      try {
         Valores_Iniciales objd = this.valores_adicionalesService.RetornarValoreInicialxano(valores);
         if (objd != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(objd);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " RetornarValoreInicialxano. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/RetornarValoreInicialxano",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            valores
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaValoresIniciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaValoresIniciales(@RequestBody @Validated Valores_Iniciales valores, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new Valores_Iniciales();
         Valores_Iniciales e = this.valores_adicionalesService.listaValoresIniciales(valores);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listaValoresIniciales. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaValoresIniciales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            valores
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarValoresIniciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarValoresIniciales(@RequestBody @Validated Valores_Iniciales valores, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.valores_adicionalesService.actualizarValoresIniciales(valores);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El CostoAdiconal fue actualizado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El CostoAdiconal no fue actualizado correctamente");
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarValoresInciales. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarValoresIncialesLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarValoresIniciales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            valores
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaValoresPorAño"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaValoresPorAño(@RequestBody @Validated Valores_Iniciales valores, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new Valores_Iniciales();
         Valores_Iniciales e = this.valores_adicionalesService.listaValoresPorAño(valores);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listaValoresPorAño. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaValoresPorAño",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            valores
         );
      }
   }
}
