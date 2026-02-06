package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._Tipo_CuentaService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/tipocuenta"})
public class _Tipo_CuentaRestController {
   @Resource(
      name = "tipocuentaService"
   )
   _Tipo_CuentaService tipocuentaService;

   @RequestMapping(
      value = {"/retornarcomboTipoCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper comboTipoCuenta(HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.tipocuentaService.comboTipoCuenta();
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
            this.getClass().getSimpleName() + "/retornarcomboTipoCuenta",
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
}
