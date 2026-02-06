package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.Auditoria;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.service.PaginaService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/pagina"})
public class PaginaRestController {
   @Resource(
      name = "paginaService"
   )
   PaginaService paginaService;
   Auditoria auditoria;
   Funciones funciones = new Funciones();

   @RequestMapping(
      value = {"/inserta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertaPagina(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      this.auditoria = new Auditoria();
      ResponseWrapper response = new ResponseWrapper();

      try {
         this.auditoria.setIdempleado(this.funciones.sacaid(request));
         Integer cat = 0;
         if (pagina.getAccion().equals("D")) {
            if (pagina.getEstado() == 1) {
               pagina.setEstado(0);
            } else {
               pagina.setEstado(1);
            }

            this.auditoria.setAccion("D");
            cat = this.paginaService.eliminaPagina(pagina);
         } else if (pagina.getIdpagina() != null && pagina.getIdpagina() > 0) {
            this.auditoria.setAccion("U");
            cat = this.paginaService.updatePagina(pagina);
         } else {
            this.auditoria.setAccion("I");
            cat = this.paginaService.insertaPagina(pagina);
         }

         if (cat != null && cat > 0) {
            this.auditoria.setIdregistro(pagina.getIdpagina());
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("Transacción ejecutada correctamente");
            this.auditoria.setMensaje("Transacción ejecutada correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("Ocurrio un error durante la transacción");
            this.auditoria.setMensaje("Ocurrio un error durante la transacción");
         }
      } catch (Exception var9) {
         response.setEstado(Constantes.valTransaccionSinPermiso);
         response.setMsg("Ocurrio un error durante la transacción");
         if (var9.getMessage().contains("viola la llave foránea")) {
            response.setMsg("El registro no puede ser eliminado.");
         } else {
            response.setMsg("Ocurrio un error durante la transacción");
         }

         this.auditoria.setAccion(this.auditoria.getAccion() + "-E");
         this.auditoria.setMensaje("Ocurrio un error durante la transacción" + var9.getMessage());
      } finally {
         this.auditoria.setTabla("pagina");
         this.auditoria.setMetodo("pagina-inserta");
         return response;
      }
   }

   @RequestMapping(
      value = {"/list"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listPaginaActivas(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      this.auditoria = new Auditoria();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         if (pagina.getAccion() != null) {
            try {
               int val = Integer.parseInt(pagina.getAccion());
               pagina.setEstado(val);
               objtList = this.paginaService.retornaPaginaPorEstado(pagina);
               if (objtList != null && objtList.size() > 0) {
                  obj.setMsg("Transacción ejecutada correctamente");
                  obj.setEstado(Constantes.valTransaccionOk);
                  obj.setAaData(objtList);
                  obj.setCantidad(((Pagina)objtList.get(0)).getCantidad());
               } else {
                  obj.setMsg("No existen registros para el filtro");
                  obj.setEstado(Constantes.valTransaccionNoEncontro);
                  obj.setAaData(objtList);
               }
            } catch (Exception var11) {
               obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
               obj.setEstado(Constantes.valTransaccionErrornull);
               obj.setAaData(objtList);
            }
         }

         return obj;
      } catch (Exception var12) {
         this.auditoria.setIdempleado(this.funciones.sacaid(request));
         this.auditoria.setTabla("pagina");
         this.auditoria.setMetodo("pagina-list");
         this.auditoria.setMensaje("Ocurrio un error durante la transacción" + var12.getMessage());
         this.auditoria.setAccion("L-paginas");
         obj.setMsg("Error inesperado, en la base de datos ó valor nulo.");
         obj.setEstado(Constantes.valTransaccionErrornull);
         obj.setAaData(objtList);
         return obj;
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/like"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listPaginaPorLikeNombre(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      this.auditoria = new Auditoria();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         if (pagina.getAccion() != null) {
            try {
               List objtList = this.paginaService.retornaPaginaLikePorNombre(pagina);
               if (objtList != null && objtList.size() > 0) {
                  obj.setMsg("Transacción ejecutada correctamente");
                  obj.setEstado(Constantes.valTransaccionOk);
                  obj.setAaData(objtList);
               } else {
                  obj.setMsg("No existen registros para el filtro");
                  obj.setEstado(Constantes.valTransaccionNoEncontro);
                  obj.setAaData(objtList);
               }
            } catch (Exception var11) {
               obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
               obj.setEstado(Constantes.valTransaccionErrornull);
            }
         }

         return obj;
      } catch (Exception var12) {
         this.auditoria.setIdempleado(this.funciones.sacaid(request));
         this.auditoria.setTabla("pagina");
         this.auditoria.setMetodo("pagina-like");
         this.auditoria.setMensaje("Ocurrio un error durante la transacción" + var12.getMessage());
         this.auditoria.setAccion("LK-pagina");
         obj.setMsg("Error inesperado, en la base de datos ó valor nulo.");
         obj.setEstado(Constantes.valTransaccionErrornull);
         return obj;
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/finid"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaPaginaPorId(@RequestBody @Validated Pagina pagina, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new Pagina();
      this.auditoria = new Auditoria();

      try {
         Pagina c = this.paginaService.retornaObjPagina(pagina);
         if (c != null) {
            obj.setDefaultObj(c);
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("Transacción ejecutada correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setMsg("No se encontro el registro buscado");
         }

         return obj;
      } catch (Exception var10) {
         this.auditoria.setIdempleado(this.funciones.sacaid(request));
         this.auditoria.setTabla("pagina");
         this.auditoria.setMetodo("pagina-finid");
         this.auditoria.setMensaje("Ocurrio un error durante la transacción" + var10.getMessage());
         this.auditoria.setAccion("FD-pagina");
         obj.setEstado(Constantes.valTransaccionError);
         obj.setMsg("Ocurrio un error durante la transacción");
         return obj;
      } finally {
         ;
      }
   }
}
