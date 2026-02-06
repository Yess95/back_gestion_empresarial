package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Sutipooperacion;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.SutipooperacionService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/sutipooperacion"})
public class SutipooperacionRestController {
   @Resource(
      name = "sutipooperacionService"
   )
   SutipooperacionService sutipooperacionService;

   @RequestMapping(
      value = {"/retornasutioperacionPorEstado"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornasutioperacionPorEstado(@RequestBody @Validated Sutipooperacion sutipooperacion, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.sutipooperacionService.retornaSutipooperacionPorEstado(sutipooperacion);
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
            this.getClass().getSimpleName() + "/retornasutioperacionPorEstado",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            sutipooperacion
         );
      }
   }
}
