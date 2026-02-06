package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._DocumentoCpe;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service._ClienteService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._DocumentoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/documento"})
public class _DocumentoRestController {
   @Resource(
      name = "documentoService"
   )
   _DocumentoService documentoService;
   @Resource(
      name = "companyService"
   )
   _CompanyService companyService;
   @Resource(
      name = "clienteService"
   )
   _ClienteService clienteService;
   @Autowired
   ParametrosService parametrosService;

   @RequestMapping(
      value = {"/insertaDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaDocumento(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.documentoService.insertarDocumento(documento);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue insertado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
         }

         return response;
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " insertaDocumento. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaDocumento",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }

   @RequestMapping(
      value = {"/listarDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarDocumento(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            objtList = this.documentoService.listarDocumento(documento);
            if (objtList != null && objtList.size() > 0) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setAaData(objtList);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setAaData(objtList);
            }
         } catch (Exception var7) {
            System.out.println(this.getClass().getSimpleName() + " listDocumento. ERROR : " + var7.getMessage());
            obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " listarDocumento. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarDocumento",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }

   @RequestMapping(
      value = {"/actualizarDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarDocumento(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.documentoService.actualizarDocumento(documento);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue actualizado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue actualizado correctamente");
         }

         return response;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarDocumento. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarDocumento",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }

   @RequestMapping(
      value = {"/eliminarDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarDocumento(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.documentoService.eliminarDocumento(documento);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue eliminado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue eliminado correctamente");
         }

         return response;
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarDocumento. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarDocumento",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }

   @RequestMapping(
      value = {"/retornaultimonrocomprobante"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaultimonrocomprobante(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         String nroDocumento = this.documentoService.retornaultimonrocomprobante(documento);
         if (nroDocumento != null && nroDocumento != "") {
            response.setMsg(nroDocumento);
            response.setEstado(Constantes.valTransaccionOk);
         } else {
            response.setMsg("No existen registros para el filtro");
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " retornaultimonrocomprobante. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaultimonrocomprobante",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }

   @RequestMapping(
      value = {"/retornaDocumentoPorId"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaDocumentoPorId(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new _DocumentoCpe();

      try {
         _DocumentoCpe documentoCpe = this.documentoService.retornaDocumentoPorId(documento);
         if (documentoCpe != null) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setDefaultObj(documentoCpe);
         } else {
            response.setMsg("No existen registros para el filtro");
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " retornaDocumentoPorId. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaDocumentoPorId",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }
}
