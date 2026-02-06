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
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._TipoOperacionEgreso;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.FechaPagoService;
import com.ptech.gemp.service._EgresoService;
import com.ptech.gemp.service._PagosDocumentoService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/egreso"})
public class _EgresoRestController {
   @Resource(
      name = "egresoService"
   )
   _EgresoService egresoService;
   @Resource(
      name = "documentoServiceGemp"
   )
   __DocumentoServiceGemp documentoServiceGemp;
   @Resource(
      name = "_pagosDocumentoService"
   )
   _PagosDocumentoService _pagosDocumentoService;
   FechaPagoRestController fechaPagoRestController = new FechaPagoRestController();
   @Resource(
      name = "fechaPagoService"
   )
   FechaPagoService fechaPagoService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarEgreso(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         Integer pago = 0;
         Integer fecha_estimada = 0;
         Boolean cancelado = false;
         cancelado = this.documentoServiceGemp.evualarDocumentoCancelado(egreso.getDocumento());
         if (cancelado) {
            egreso.setCobro("SI");
         } else if (egreso.getDocumento().getTotal_pagado() != null && egreso.getDocumento().getTotal_pagado() != 0.0) {
            egreso.setCobro("PARCIAL");
         } else {
            egreso.setCobro("NO");
         }

         cat = this.egresoService.insertarEgreso(egreso);
         if (egreso.getDocumento() != null) {
            egreso.getDocumento().setId_egreso(egreso.getId_egreso());
            egreso.getDocumento().setId_empresa(egreso.getId_empresa());
            egreso.getDocumento().setId_centro_costo(egreso.getId_centro_costo());
            cat = this.documentoServiceGemp.insertarDocumento(egreso.getDocumento());
            if (cat > 0) {
               pago = this._pagosDocumentoService.registrarPagoDocumento(egreso.getDocumento());
               if (egreso.getFecha_estimada_cobro() != null) {
                  FechaPago fechaPago = new FechaPago();
                  fechaPago.setId_operacion(egreso.getId_egreso());
                  fechaPago.setFecha_estimada(egreso.getFecha_estimada_cobro());
                  Date fecha_hoy = new Date();
                  Timestamp fecha_actual = new Timestamp(fecha_hoy.getTime());
                  fechaPago.setFecha_operacion(fecha_actual);
                  fechaPago.setEstado(1);
                  fechaPago.setOperacion("EGRESO");
                  fecha_estimada = this.fechaPagoService.insertar_fechaPago(fechaPago);
               }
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
         System.out.println(this.getClass().getSimpleName() + " insertarEgreso. ERROR : " + var11.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarEgreso",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarEgresos"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarEgresos(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.egresoService.listarEgreso(egreso);
         if (objtList != null && objtList.size() >= 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarEgresos. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarEgresos",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/selecEgresoxId"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper selecEgresoxId(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         new _Egreso();
         _Egreso e = this.egresoService.selecEgresoxId(egreso);
         if (e != null) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue insertado correctamente");
            response.setDefaultObj(e);
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue insertado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " selecEgresoxId. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/selecEgresoxId",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarEgreso(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      Integer fecha_estimada = 0;

      try {
         Integer cat = 0;
         if (egreso.getDocumento() == null) {
            cat = this.egresoService.actualizarEgreso(egreso);
            FechaPago fechaPago = new FechaPago();
            fechaPago.setId_operacion(egreso.getId_egreso());
            fechaPago.setOperacion("EGRESO");
            this.fechaPagoService.eliminarFechaPagoAll(fechaPago);

            for (FechaPago fp : egreso.getLsFechasEstimadas()) {
               fp.setId_operacion(egreso.getId_egreso());
               if (fp.getFecha_operacion() == null) {
                  Date fecha_hoy = new Date();
                  Timestamp fecha_actual = new Timestamp(fecha_hoy.getTime());
                  fp.setFecha_operacion(fecha_actual);
               }

               fp.setEstado(0);
               fp.setOperacion("EGRESO");
            }

            if (egreso.getLsFechasEstimadas().size() > 0) {
               egreso.getLsFechasEstimadas().get(egreso.getLsFechasEstimadas().size() - 1).setEstado(1);
            }

            for (FechaPago fp : egreso.getLsFechasEstimadas()) {
               fecha_estimada = this.fechaPagoService.insertar_fechaPago(fp);
            }
         } else {
            Boolean cancelado = false;
            cancelado = this.documentoServiceGemp.evualarDocumentoCancelado(egreso.getDocumento());
            if (cancelado) {
               egreso.setCobro("SI");
            } else if (egreso.getDocumento().getTotal_pagado() != null && egreso.getDocumento().getTotal_pagado() != 0.0) {
               egreso.setCobro("PARCIAL");
            } else {
               egreso.setCobro("NO");
            }

            cat = this.egresoService.actualizarEstadoEgreso(egreso);
            cat = this.documentoServiceGemp.actualizarDocumento(egreso.getDocumento());
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El documento fue insertado correctamente");
            response.setDefaultObj(egreso);
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue insertado correctamente");
         }
      } catch (Exception var11) {
         System.out.println(this.getClass().getSimpleName() + " actualizarEgreso. ERROR : " + var11.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarEgreso",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornaTipoOpeEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipoOpeEgreso(@RequestBody @Validated _TipoOperacionEgreso egreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.egresoService.retornaTipoOpeEgreso(egreso);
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
         System.out.println(this.getClass().getSimpleName() + " retornaTipoOpeEgreso. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaTipoOpeEgreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarEgreso(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.documentoServiceGemp.eliminarDocumento(egreso.getDocumento());
         if (cat > 0) {
            cat = 0;
            cat = this.egresoService.eliminarEgreso(egreso);
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El egreso fue eliminado correctamente ");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no fue insertado correctamente");
            throw new Exception("El documento no fue eliminado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarEgreso. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarEgreso",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            egreso
         );
      }
   }

   @RequestMapping(
      value = {"/retornaTotalRegistrosEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTotalRegistrosEgreso(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();
      Integer cant = 0;

      try {
         cant = this.egresoService.retornaTotalRegistrosEgreso(egreso);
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
            egreso
         );
      }
   }
}
