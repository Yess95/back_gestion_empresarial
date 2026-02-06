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
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._TipoOperacionIngreso;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.FechaPagoService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._IngresoService;
import com.ptech.gemp.service._PagosDocumentoService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import com.ptech.gemp.utils.Constantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/ingreso"})
public class _IngresoRestController {
   @Resource(
      name = "ingresoService"
   )
   _IngresoService ingresoService;
   @Resource(
      name = "documentoServiceGemp"
   )
   __DocumentoServiceGemp documentoServiceGemp;
   @Resource(
      name = "_pagosDocumentoService"
   )
   _PagosDocumentoService _pagosDocumentoService;
   @Resource(
      name = "fechaPagoService"
   )
   FechaPagoService fechaPagoService;
   @Autowired
   _CompanyService companyService;
   FechaPagoRestController fechaPagoRestController = new FechaPagoRestController();

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarIngreso(@RequestBody @Validated _Ingreso ingreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         Integer pago = 0;
         Integer fecha_estimada = 0;
         Boolean cancelado = false;
         cancelado = this.documentoServiceGemp.evualarDocumentoCancelado(ingreso.getDocumento());
         if (cancelado) {
            ingreso.setCobro("SI");
         } else if (ingreso.getDocumento().getTotal_pagado() != null && ingreso.getDocumento().getTotal_pagado() != 0.0) {
            ingreso.setCobro("PARCIAL");
         } else {
            ingreso.setCobro("NO");
         }

         cat = this.ingresoService.insertarIngreso(ingreso);
         if (ingreso.getDocumento() != null) {
            ingreso.getDocumento().setId_ingreso(ingreso.getId_ingreso());
            ingreso.getDocumento().setId_empresa(ingreso.getId_empresa());
            ingreso.getDocumento().setId_centro_costo(ingreso.getId_centro_costo());
            cat = this.documentoServiceGemp.insertarDocumento(ingreso.getDocumento());
            if (cat <= 0) {
               throw new Exception("El documento no fue insertado correctamente");
            }

            pago = this._pagosDocumentoService.registrarPagoDocumento(ingreso.getDocumento());
            if (ingreso.getFecha_estimada_cobro() != null) {
               FechaPago fechaPago = new FechaPago();
               fechaPago.setId_operacion(ingreso.getId_ingreso());
               fechaPago.setFecha_estimada(ingreso.getFecha_estimada_cobro());
               Date fecha_hoy = new Date();
               Timestamp fecha_actual = new Timestamp(fecha_hoy.getTime());
               fechaPago.setFecha_operacion(fecha_actual);
               fechaPago.setEstado(1);
               fechaPago.setOperacion("INGRESO");
               fecha_estimada = this.fechaPagoService.insertar_fechaPago(fechaPago);
            }
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue insertado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue insertado correctamente");
         }
      } catch (Exception var11) {
         System.out.println(this.getClass().getSimpleName() + " insertarIngreso. ERROR : " + var11.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarIngreso",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarIngresos"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarIngresos(@RequestBody @Validated _Ingreso ingreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      new _Company();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.ingresoService.listarIngreso(ingreso);
         if (objtList != null && objtList.size() >= 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " listarIngresos. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarIngresos",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarIngreso(@RequestBody @Validated _Ingreso ingreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      Integer fecha_estimada = 0;

      try {
         Integer cat = 0;
         if (ingreso.getDocumento() == null) {
            cat = this.ingresoService.actualizarIngreso(ingreso);
            FechaPago fechaPago = new FechaPago();
            fechaPago.setId_operacion(ingreso.getId_ingreso());
            fechaPago.setOperacion("INGRESO");
            this.fechaPagoService.eliminarFechaPagoAll(fechaPago);

            for (FechaPago fp : ingreso.getLsFechasEstimadas()) {
               fp.setId_operacion(ingreso.getId_ingreso());
               if (fp.getFecha_operacion() == null) {
                  Date fecha_hoy = new Date();
                  Timestamp fecha_actual = new Timestamp(fecha_hoy.getTime());
                  fp.setFecha_operacion(fecha_actual);
               }

               fp.setEstado(0);
               fp.setOperacion("INGRESO");
            }

            if (ingreso.getLsFechasEstimadas().size() > 0) {
               ingreso.getLsFechasEstimadas().get(ingreso.getLsFechasEstimadas().size() - 1).setEstado(1);
            }

            for (FechaPago fp : ingreso.getLsFechasEstimadas()) {
               fecha_estimada = this.fechaPagoService.insertar_fechaPago(fp);
            }
         } else {
            Boolean cancelado = false;
            cancelado = this.documentoServiceGemp.evualarDocumentoCancelado(ingreso.getDocumento());
            if (cancelado) {
               ingreso.setCobro("SI");
            } else if (ingreso.getDocumento().getTotal_pagado() != null && ingreso.getDocumento().getTotal_pagado() != 0.0) {
               ingreso.setCobro("PARCIAL");
            } else {
               ingreso.setCobro("NO");
            }

            cat = this.ingresoService.actualizarEstadoIngreso(ingreso);
            cat = this.documentoServiceGemp.actualizarDocumento(ingreso.getDocumento());
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue insertado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue insertado correctamente");
         }
      } catch (Exception var11) {
         System.out.println(this.getClass().getSimpleName() + " actualizarIngreso. ERROR : " + var11.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarIngreso",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornaTipoOpeIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipoOpeIngreso(@RequestBody @Validated _TipoOperacionIngreso ingreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            List objtList = this.ingresoService.retornaTipoOpeIngreso(ingreso);
            if (objtList != null && objtList.size() > 0) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setAaData(objtList);
               return obj;
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               throw new Exception("No existen registros para el filtro");
            }
         } catch (Exception var7) {
            System.out.println(this.getClass().getSimpleName() + " retornaTipoOpeIngreso. ERROR : " + var7.getMessage());
            obj.setMsg("Error inesperado, en la base de datos ó valor nulo.Convirtiendo a numero");
            obj.setEstado(Constantes.valTransaccionErrornull);
            throw new Exception("Error inesperado, en la base de datos ó valor nulo.");
         }
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " retornaTipoOpeIngreso. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaTipoOpeIngreso",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarIngreso(@RequestBody @Validated _Ingreso ingreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.documentoServiceGemp.eliminarDocumento(ingreso.getDocumento());
         if (cat > 0) {
            cat = 0;
            cat = this.ingresoService.eliminarIngreso(ingreso);
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El ingreso fue eliminado correctamente ");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue insertado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarIngreso. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarIngreso",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }

   @RequestMapping(
      value = {"/retornaTotalRegistrosIngresos"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTotalRegistrosIngresos(@RequestBody @Validated _Ingreso ingreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();
      Integer cant = 0;

      try {
         cant = this.ingresoService.retornaTotalRegistrosIngresos(ingreso);
         if (cant != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
            obj.setCantidad(cant);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " listarEgresos. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarEgresos",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            ingreso
         );
      }
   }
}
