package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Userempresa;
import com.ptech.gemp.domain.Userperfiles;
import com.ptech.gemp.domain.Users;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.UserempresaService;
import com.ptech.gemp.service.UserperfilesService;
import com.ptech.gemp.service.UsersService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/users"})
public class UsersRestController {
   @Resource(
      name = "usersService"
   )
   UsersService usersService;
   @Resource(
      name = "userempresaService"
   )
   UserempresaService userempresaService;
   @Resource(
      name = "userperfilesService"
   )
   UserperfilesService userperfilesService;
   Funciones fun = new Funciones();

   @RequestMapping(
      value = {"/insertUsers"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertUsers(@RequestBody @Validated Users users, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer auxiliar1 = 0;
         Integer auxiliar2 = 0;
         Integer auxiliar3 = 0;
         Integer auxiliar4 = null;
         Userperfiles userperfiles = new Userperfiles();
         Userempresa userempresa = new Userempresa();
         auxiliar1 = this.usersService.verificarUsername(users);
         if (auxiliar1.equals(0)) {
            users.setEstado(1);
            auxiliar2 = this.usersService.insertUsers(users);
            if (auxiliar2 > 0) {
               new ArrayList();
               List<Users> lsuser = this.usersService.listUltUser();
               userperfiles.setId_perfiles(users.getIdperfiles());
               userperfiles.setId_usuarios(((Users)lsuser.get(0)).getId_usuarios());
               userperfiles.setEstado(((Users)lsuser.get(0)).getEstado());
               auxiliar3 = this.userperfilesService.insertUserperf(userperfiles);
               if (auxiliar3 > 0) {
                  userempresa.setId_empresa(users.getId_empresa());
                  userempresa.setId_usuarios(((Users)lsuser.get(0)).getId_usuarios());
                  auxiliar4 = this.userempresaService.insertUserEmpr(userempresa);
               }
            }
         } else {
            response.setEstado(3);
            response.setMsg("El username ya existe , intente con otra");
         }

         if (auxiliar4 != null) {
            System.out.println("Usuario insertado correctamente");
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El usuario fue insertado correctamente");
         } else {
            System.out.println("No se pudo insertar el usuario");
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El username ya existe , intente con otra");
         }

         return response;
      } catch (Exception var11) {
         System.out.println(this.getClass().getSimpleName() + " insertUsers. ERROR : " + var11.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertUsers",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            users
         );
      }
   }

   @RequestMapping(
      value = {"/listarusuarios"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarusuarios(@RequestBody @Validated Users users, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      List lsUsu = new ArrayList();

      try {
         if (users.getId_empresa() != null) {
            lsUsu = this.usersService.retornaUsuarios(users);
         }

         if (lsUsu != null && lsUsu.size() > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setAaData(lsUsu);
         } else {
            response.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return response;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listarusuarios. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarusuarios",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            users
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminaUsuario"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminaUsuario(@RequestBody @Validated Users users, HttpServletRequest request) throws Exception {
      try {
         ResponseWrapper response = new ResponseWrapper();
         Userempresa userempresa = new Userempresa();
         Userperfiles userperfiles = new Userperfiles();
         Integer delete_userempresa = 0;
         Integer delete_userperfil = 0;
         Integer delete_usuario = 0;
         userempresa.setId_usuarios(users.getId_usuarios());
         delete_userempresa = this.userempresaService.eliminarUserEmpr(userempresa);
         userperfiles.setId_usuarios(users.getId_usuarios());
         delete_userperfil = this.userperfilesService.eliminarUserPerfil(userperfiles);
         if (delete_userempresa == 1 && delete_userperfil == 1) {
            delete_usuario = this.usersService.eliminaUsuario(users);
            if (delete_usuario == 1) {
               response.setEstado(Constantes.valTransaccionOk);
               response.setMsg("El usuario fue eliminado correctamente");
               return response;
            } else {
               System.out.println(this.getClass().getSimpleName() + " eliminaUsuario");
               throw new Exception("El usuario fue eliminado correctamente");
            }
         } else {
            System.out.println(this.getClass().getSimpleName() + " eliminarUserPerfil");
            throw new Exception("El usuario fue eliminado correctamente");
         }
      } catch (Exception var9) {
         System.out.println(this.getClass().getSimpleName() + " eliminaUsuario. ERROR : " + var9.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminaUsuario",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            users
         );
      }
   }

   @RequestMapping(
      value = {"/actualizarUser"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarUser(@RequestBody @Validated Users users, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         if (users.getUsername() != null) {
            cat = this.usersService.actualizarUser(users);
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El usuario fue actualizado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El usuario no fue actualizado correctamente");
         }

         return response;
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " actualizarUser. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarUser",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            users
         );
      }
   }

   @RequestMapping(
      value = {"/loginuser"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper autentificate(@RequestBody @Validated Users users, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new Users();
      ResponseWrapper defaukt = new ResponseWrapper();
      Users objtList = this.usersService.loginUsers(users);
      if (objtList != null) {
         if (objtList.getPerfiles().getNombres().equals("Administrador")) {
            objtList.setPerfil_admin(true);
         } else {
            objtList.setPerfil_admin(false);
            if (!objtList.getCompany().getHabilitado()) {
               objtList.setEstado(0);
            }
         }

         String token = "";
         if (objtList.getEstado() == 1) {
            if (objtList.getEstado() == 1) {
               new ArrayList();
               new ArrayList();
               defaukt.setDefaultObj(objtList);
               defaukt.setEstado(1);
               defaukt.setToken(token);
            } else if (objtList.getEstado() == 2) {
            }
         }
      } else {
         defaukt.setEstado(0);
      }

      return defaukt;
   }

   @RequestMapping(
      value = {"/retornaModulosPaginasPorPerfil"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaModulosPaginasPorPerfil(@RequestBody @Validated Users user, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper retu = new ResponseWrapper();
      new ArrayList();
      Users g = new Users();

      try {
         g.setUsername(this.fun.sacaid(request));
         g = this.usersService.findUsername(g);
         List objtList = this.usersService.retornaModulosPaginasPorPerfil(g);
         retu.setEstado(1);
         retu.setAaData(objtList);
         return retu;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " retornaModulosPaginasPorPerfil. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaModulosPaginasPorPerfil",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            user
         );
      }
   }
}
