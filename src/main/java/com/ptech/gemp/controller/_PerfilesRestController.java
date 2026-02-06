package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Perfiles;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._PerfilesService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/perfil"})
public class _PerfilesRestController {
   @Resource(
      name = "perfilService"
   )
   _PerfilesService perfilService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaPerfil"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaPerfil(@RequestBody @Validated Perfiles perfiles, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.perfilService.insertarPerfiles(perfiles);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El perfil fue insertado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El perfil no fue insertado correctamente");
            throw new Exception("El perfil no fue insertado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " insertaPerfil. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaPerfil",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            perfiles
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaPerfilesPagina"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaPerfilesPagina(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.perfilService.insertarPerfilesPagina(pagina);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("Se aceptaron los permisos correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("Los permisos no se aceptaron correctamente");
            throw new Exception("Los permisos no se aceptaron correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " insertaPerfilesPagina. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaPerfilesPagina",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            pagina
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarPerfiles"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarPerfiles(@RequestBody @Validated Perfiles perfiles, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.perfilService.listarPerfiles();
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listPerfiles. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarPerfiles",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            perfiles
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarPagina"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarPagina(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.perfilService.listarPagina(pagina);
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarPagina. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarPagina",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            pagina
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarPerfil"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarCliente(@RequestBody @Validated Perfiles perfiles, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.perfilService.actualizarPerfiles(perfiles);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El cliente fue actualizado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El cliente no fue actualizado correctamente");
            throw new Exception("El cliente no fue actualizado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarPerfiles. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarPerfilesLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarPerfiles",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            perfiles
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarPerfil"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarCliente(@RequestBody @Validated Perfiles perfiles, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.perfilService.eliminarPerfiles(perfiles);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El perfil fue eliminado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El perfil no fue eliminado correctamente");
            throw new Exception("El perfil no fue eliminado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarPerfiles. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarPerfilesLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarPerfiles",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            perfiles
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarPerfilesPaginas"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarPerfilesPaginas(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.perfilService.eliminarPerfilesPagina(pagina);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El perfil fue eliminado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El perfil no fue eliminado correctamente");
            throw new Exception("El perfil no fue eliminado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarPerfilesPaginas. ERROR : " + var5.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarPerfilesPaginasLinea nro : " + var5.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarPerfilesPaginas",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            pagina
         );
      }
   }
}
