package com.ptech.gemp.controller;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Datos_adicionales;
import com.ptech.gemp.domain._Datos_adicionales_Iniciales;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service._DatosAdicionalesService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/datosAdicionales"})
public class _DatosAdicionalesRestController {
   @Resource(
      name = "datosAdicionalesService"
   )
   _DatosAdicionalesService datosAdicionalesService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarDatosAdicionales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCuenta(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.datosAdicionalesService.listarDatosAdicionales(datosAdicionales);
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
         System.out.println(this.getClass().getSimpleName() + " listarDatosAdicionales. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarDatosAdicionales",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarDatosAdicionalesxAñoyIdCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarDatosAdicionalesxAñoyIdCuenta(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.datosAdicionalesService.listarDatosAdicionalesxAñoyIdCuenta(datosAdicionales);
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
         System.out.println(this.getClass().getSimpleName() + " listarDatosAdicionalesxAñoyIdCuenta. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarDatosAdicionalesxAñoyIdCuenta",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarDepreciacionxAñoyIdCuenta"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarDepreciacionxAñoyIdCuenta(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.datosAdicionalesService.listarDepreciacionxAñoyIdCuenta(datosAdicionales);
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
         System.out.println(this.getClass().getSimpleName() + " listarDatosAdicionalesxAñoyIdCuenta. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarDepreciacionxAñoyIdCuenta",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarDatosAdicionales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarDatosAdicionales(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new _Datos_adicionales();

      try {
         Integer cat = 0;
         _Datos_adicionales datosAdicionales_old = this.datosAdicionalesService.retornaDatoAdicional(datosAdicionales);
         if (datosAdicionales_old == null) {
            String mes_s = "";
            Integer mes_i = 0;
            mes_s = datosAdicionales.getMes();
            mes_i = Integer.parseInt(mes_s);
            if (mes_i > 1) {
               datosAdicionales_old = new _Datos_adicionales();
               datosAdicionales_old.setId_cuenta(datosAdicionales.getId_cuenta());
               datosAdicionales_old.setId_centro_costo(datosAdicionales.getId_centro_costo());
               datosAdicionales_old.setAno(datosAdicionales.getAno());
               mes_i = mes_i - 1;
               mes_s = Integer.toString(mes_i);
               mes_s = String.format("%2s", mes_s).replace(" ", "0");
               datosAdicionales_old.setMes(mes_s);
               datosAdicionales_old = this.datosAdicionalesService.retornaDatoAdicional(datosAdicionales_old);
               if (datosAdicionales_old == null) {
                  obj.setEstado(Constantes.valTransaccionIncompleta);
                  obj.setMsg("No se ha registrado el consumo del mes anterior, registrelo antes de continuar.Gracias.");
                  return obj;
               }

               cat = this.datosAdicionalesService.insertarDatosAdicionales(datosAdicionales);
            } else {
               cat = this.datosAdicionalesService.insertarDatosAdicionales(datosAdicionales);
            }
         } else {
            cat = this.datosAdicionalesService.actualizarDatosAdicionalesPorMesPorAno(datosAdicionales);
         }

         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Dato Adiconal fue insertado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Dato Adiconal no fue insertado correctamente");
            throw new Exception("El Dato Adiconal no fue insertado correctamente");
         }
      } catch (Exception var9) {
         System.out.println(this.getClass().getSimpleName() + " insertarDatosAdicionales. ERROR : " + var9.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertarDatosAdicionalesLinea nro : " + var9.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarDatosAdicionales",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarDatosAdiconales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarDatosAdiconales(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.datosAdicionalesService.actualizarDatosAdiconales(datosAdicionales);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Dato Adiconal fue actualizado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Dato Adiconal no fue actualizado correctamente");
            throw new Exception("El Dato Adiconal no fue actualizado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarDatosAdiconales. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarDatosAdiconalesLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarDatosAdiconales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarDatosAdiconales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarDatosAdiconales(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.datosAdicionalesService.eliminarDatosAdiconales(datosAdicionales);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Dato Adiconal fue eliminado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Dato Adiconal no fue eliminado correctamente");
            throw new Exception("El Dato Adiconal no fue eliminado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " eliminarDatosAdiconales. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarDatosAdiconalesLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarDatosAdiconales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/ltDatosAdicionales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper ltDatosAdicionales(@RequestBody @Validated _Datos_adicionales datosadicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new _Datos_adicionales();
         _Datos_adicionales e = this.datosAdicionalesService.ltDatosAdicionales(datosadicionales);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " ltDatosAdicionales. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/ltDatosAdicionales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosadicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarDatosAdicionalesIniciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarDatosAdicionalesIniciales(
      @RequestBody @Validated _Datos_adicionales_Iniciales datosAdicionalesiniciales, HttpServletRequest request
   ) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new _Datos_adicionales_Iniciales();

      try {
         Integer cat = 0;
         datosAdicionalesiniciales.setMes("01");
         _Datos_adicionales_Iniciales objd = this.datosAdicionalesService.listaDatosAdicionalesInicialesPorAño(datosAdicionalesiniciales);
         if (objd == null) {
            cat = this.datosAdicionalesService.insertarDatosAdicionalesIniciales(datosAdicionalesiniciales);
         } else if (objd != null) {
            cat = this.datosAdicionalesService.actualizarDatosAdicionalesIniciales(datosAdicionalesiniciales);
         }

         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El consumo inicial fue insertado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El consumo  inicial no fue insertado correctamente");
            throw new Exception("El consumo  inicial no fue insertado correctamente");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertarDatosAdicionales. ERROR : " + var7.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertarDatosAdicionalesLinea nro : " + var7.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarDatosAdicionalesIniciales",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            datosAdicionalesiniciales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaDatosAdicionalesInicialesPorAño"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaDatosAdicionalesInicialesPorAño(@RequestBody @Validated _Datos_adicionales_Iniciales datos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new _Datos_adicionales_Iniciales();
         _Datos_adicionales_Iniciales e = this.datosAdicionalesService.listaDatosAdicionalesIniciales(datos);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listaDatosAdicionalesInicialesPorAño. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaDatosAdicionalesInicialesPorAño",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaDatosAdicionalesIniciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaDatosAdicionalesIniciales(@RequestBody @Validated _Datos_adicionales_Iniciales datosadicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new _Datos_adicionales_Iniciales();
         _Datos_adicionales_Iniciales e = this.datosAdicionalesService.listaDatosAdicionalesIniciales(datosadicionales);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " listaDatosAdicionalesIniciales. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaDatosAdicionalesIniciales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosadicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/RetornarInventarioInicial"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper RetornarInventarioInicial(@RequestBody @Validated _Datos_adicionales_Iniciales datosAdicionalesiniciales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new _Datos_adicionales_Iniciales();
      _Datos_adicionales datosAdicionales = new _Datos_adicionales();
      new _Datos_adicionales();

      try {
         datosAdicionales.setAno(datosAdicionalesiniciales.getAno());
         datosAdicionales.setMes(datosAdicionalesiniciales.getMes());
         datosAdicionales.setId_cuenta(datosAdicionalesiniciales.getId_cuenta());
         datosAdicionales.setId_centro_costo(datosAdicionalesiniciales.getId_centro_costo());
         _Datos_adicionales_Iniciales objd = this.datosAdicionalesService.RetornarInventarioInicial(datosAdicionalesiniciales);
         _Datos_adicionales objd2 = this.datosAdicionalesService.RetornarInventarioAdicional(datosAdicionales);
         if (objd2 != null) {
            obj.setDefaultObj(objd2);
            return obj;
         } else {
            if (objd != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setDefaultObj(objd);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
            }

            return obj;
         }
      } catch (Exception var9) {
         System.out.println(this.getClass().getSimpleName() + " RetornarInventarioInicial. ERROR : " + var9.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/RetornarInventarioInicial",
            var9.getStackTrace()[0].getFileName()
               + " => "
               + var9.getStackTrace()[0].getMethodName()
               + " => "
               + var9.getClass()
               + " => message: "
               + var9.getMessage()
               + "=> linea nro: "
               + var9.getStackTrace()[0].getLineNumber(),
            datosAdicionalesiniciales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/RetornarDepreciacion"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper RetornarDepreciacion(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new _Datos_adicionales();

      try {
         _Datos_adicionales objd = this.datosAdicionalesService.RetornarDepreciacion(datosAdicionales);
         if (objd != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(objd);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " RetornarDepreciacion. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/RetornarDepreciacion",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarDatosAdicionalesIniciales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarDatosAdicionalesIniciales(
      @RequestBody @Validated _Datos_adicionales_Iniciales datosAdicionalesiniciales, HttpServletRequest request
   ) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.datosAdicionalesService.actualizarDatosAdicionalesIniciales(datosAdicionalesiniciales);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El consumo inicial fue actualizado correctamente");
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El consumo inicial no fue actualizado correctamente");
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " actualizarDatosAdicionalesIniciales. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarDatosAdicionalesInicialesLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarDatosAdicionalesIniciales",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosAdicionalesiniciales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/RetornarInventarioInicialxAnio"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper RetornarInventarioInicialxAnio(@RequestBody @Validated _Datos_adicionales_Iniciales datosadicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         new _Datos_adicionales_Iniciales();
         _Datos_adicionales_Iniciales e = this.datosAdicionalesService.RetornarInventarioInicialxAnio(datosadicionales);
         if (e != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(e);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " RetornarInventarioInicialxAnio. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/RetornarInventarioInicialxAnio",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            datosadicionales
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertarDepreciacionDatosAdicionales"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertarDepreciacionDatosAdicionales(@RequestBody @Validated _Datos_adicionales datosAdicionales, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();
      new _Datos_adicionales();

      try {
         Integer cat = 0;
         _Datos_adicionales datosAdicionales_old = this.datosAdicionalesService.retornaDatoAdicionalDepreciacion(datosAdicionales);
         if (datosAdicionales_old == null) {
            String mes_s = "";
            Integer mes_i = 0;
            mes_s = datosAdicionales.getMes();
            mes_i = Integer.parseInt(mes_s);
            if (mes_i > 1) {
               datosAdicionales_old = new _Datos_adicionales();
               datosAdicionales_old.setId_cuenta(datosAdicionales.getId_cuenta());
               datosAdicionales_old.setAno(datosAdicionales.getAno());
               mes_i = mes_i - 1;
               mes_s = Integer.toString(mes_i);
               mes_s = String.format("%2s", mes_s).replace(" ", "0");
               datosAdicionales_old.setMes(mes_s);
               datosAdicionales_old = this.datosAdicionalesService.retornaDatoAdicionalDepreciacion(datosAdicionales_old);
               if (datosAdicionales_old == null) {
                  obj.setEstado(Constantes.valTransaccionIncompleta);
                  obj.setMsg("No se ha registrado el consumo del mes anterior, registrelo antes de continuar.Gracias.");
                  return obj;
               }

               Timestamp timestamp = new Timestamp(System.currentTimeMillis());
               datosAdicionales.setFecha_operacion(timestamp);
               cat = this.datosAdicionalesService.insertarDatosAdicionalesDepreciacion(datosAdicionales);
            } else {
               Timestamp timestamp = new Timestamp(System.currentTimeMillis());
               datosAdicionales.setFecha_operacion(timestamp);
               cat = this.datosAdicionalesService.insertarDatosAdicionalesDepreciacion(datosAdicionales);
            }
         } else {
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            datosAdicionales.setFecha_operacion(timestamp);
            cat = this.datosAdicionalesService.actualizarDatosAdicionalesDepreciacionPorMesPorAno(datosAdicionales);
         }

         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El Dato Adiconal fue insertado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setMsg("El Dato Adiconal no fue insertado correctamente");
            throw new Exception("El Dato Adiconal no fue insertado correctamente");
         }
      } catch (Exception var10) {
         System.out.println(this.getClass().getSimpleName() + " insertarDepreciacionDatosAdicionales. ERROR : " + var10.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/insertarDepreciacionDatosAdicionalesLinea nro : " + var10.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertarDepreciacionDatosAdicionales",
            var10.getStackTrace()[0].getFileName()
               + " => "
               + var10.getStackTrace()[0].getMethodName()
               + " => "
               + var10.getClass()
               + " => message: "
               + var10.getMessage()
               + "=> linea nro: "
               + var10.getStackTrace()[0].getLineNumber(),
            datosAdicionales
         );
      }
   }
}
