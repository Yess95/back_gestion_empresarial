package com.ptech.gemp.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.mappers.CompanyMapper;
import com.ptech.gemp.service._Centro_CostoService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/centrocosto"})
public class _Centro_CostoRestController {
   @Resource(
      name = "centroCostosService"
   )
   _Centro_CostoService centroCostosService;
   @Resource(
      name = "companyMapper"
   )
   CompanyMapper companyMapper;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertCentroCosto"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCentroCosto(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new _Centro_Costo();

      try {
         Integer cat = 0;
         _Centro_Costo obj = this.centroCostosService.listarCentroCostoPorTipoDesc(centrocosto);
         Boolean opcion;
         if (centrocosto.getId_centro_costo() != null) {
            if (obj != null && !obj.getId_centro_costo().equals(centrocosto.getId_centro_costo())) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.actualizarCentro_Costo(centrocosto);
            opcion = true;
         } else {
            if (obj != null) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.insertarCentro_Costo(centrocosto);
            opcion = false;
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            if (!opcion) {
               response.setMsg("El centro de costo fue insertado correctamente");
            } else {
               response.setMsg("El centro de costo fue actualizado correctamente");
            }

            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El centro de costo no fue insertado correctamente");
            throw new Exception("El centro de costo no fue insertado correctamente");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertCentroCosto. ERROR : " + var7.getMessage());
         response.setMsg("El centro de costo no fue insertado correctamente");
         response.setEstado(Constantes.valTransaccionSinPermiso);
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertCentroCosto",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentro_Costo2"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentro_Costo2(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            objtList = this.centroCostosService.listarCentro_Costo2();
            if (objtList != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setAaData(objtList);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setAaData(objtList);
            }
         } catch (Exception var7) {
            System.out.println(this.getClass().getSimpleName() + " listarCentro_Costo2. ERROR : " + var7.getMessage());
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " listarCentro_Costo2. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentro_Costo2",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertCentroCosto2"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCentroCosto2(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new _Centro_Costo();

      try {
         Integer cat = 0;
         _Centro_Costo obj = this.centroCostosService.listarCentroCostoPorTipoDesc(centrocosto);
         Boolean opcion;
         if (centrocosto.getId_centro_costo() != null) {
            if (obj != null && !obj.getId_centro_costo().equals(centrocosto.getId_centro_costo())) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.actualizarCentro_Costo2(centrocosto);
            opcion = true;
         } else {
            if (obj != null) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.insertarCentro_Costo2(centrocosto);
            opcion = false;
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            if (!opcion) {
               response.setMsg("El centro de costo fue insertado correctamente");
            } else {
               response.setMsg("El centro de costo fue actualizado correctamente");
            }

            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El centro de costo no fue insertado correctamente");
            throw new Exception("El centro de costo no fue insertado correctamente");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertCentroCosto2. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertCentroCosto2",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentro_Costo3"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentro_Costo3(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         try {
            objtList = this.centroCostosService.listarCentro_Costo3();
            if (objtList != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setAaData(objtList);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setAaData(objtList);
            }
         } catch (Exception var7) {
            System.out.println(this.getClass().getSimpleName() + " listarCentro_Costo3. ERROR : " + var7.getMessage());
            obj.setEstado(Constantes.valTransaccionErrornull);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " listarCentro_Costo3. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentro_Costo3",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertCentroCosto3"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCentroCosto3(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new _Centro_Costo();

      try {
         Integer cat = 0;
         _Centro_Costo obj = this.centroCostosService.listarCentroCostoPorTipoDesc(centrocosto);
         Boolean opcion;
         if (centrocosto.getId_centro_costo() != null) {
            if (obj != null && !obj.getId_centro_costo().equals(centrocosto.getId_centro_costo())) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.actualizarCentro_Costo3(centrocosto);
            opcion = true;
         } else {
            if (obj != null) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.insertarCentro_Costo3(centrocosto);
            opcion = false;
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            if (!opcion) {
               response.setMsg("El centro de costo fue insertado correctamente");
            } else {
               response.setMsg("El centro de costo fue actualizado correctamente");
            }

            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El centro de costo no fue insertado correctamente");
            throw new Exception("El centro de costo no fue insertado correctamente");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertCentroCosto3. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertCentroCosto3",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertCentroCosto4"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCentroCosto4(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      new _Centro_Costo();

      try {
         Integer cat = 0;
         _Centro_Costo obj = this.centroCostosService.listarCentroCostoPorTipoDesc(centrocosto);
         Boolean opcion;
         if (centrocosto.getId_centro_costo() != null) {
            if (obj != null && !obj.getId_centro_costo().equals(centrocosto.getId_centro_costo())) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.actualizarCentro_Costo4(centrocosto);
            opcion = true;
         } else {
            if (obj != null) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El nombre centro de costo ya está registrado");
               return response;
            }

            cat = this.centroCostosService.insertarCentro_Costo4(centrocosto);
            opcion = false;
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            if (!opcion) {
               response.setMsg("El centro de costo fue insertado correctamente");
            } else {
               response.setMsg("El centro de costo fue actualizado correctamente");
            }

            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El centro de costo no fue insertado correctamente");
            throw new Exception("El centro de costo no fue insertado correctamente");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " insertCentroCosto4. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertCentroCosto4",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaCentroCostoxIdEmpres"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaCentroCostoxIdEmpres(@RequestBody @Validated _Centro_Costo _centro_costo, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.lsCentroCostoxIdEmpres(_centro_costo);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listaCentroCostoxIdEmpres. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaCentroCostoxIdEmpres",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            _centro_costo
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/elminarCeCostoxIdCeCostoNivel"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper elminarCeCostoxIdCeCostoNivel(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.centroCostosService.elminarCeCostoxIdCeCostoNivel(centrocosto);
         if (cat != null && cat > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setMsg("El centro de costo fue eliminado correctamente");
            return obj;
         } else {
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setMsg("El centro de costo no fue eliminado correctamente");
            throw new Exception("El centro de costo no fue eliminado correctamente");
         }
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + " elminarCeCostoxIdCeCostoNivel. ERROR : " + var6.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/elminarCeCostoxIdCeCostoNivel",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostos"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostos(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostos(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostos. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostos",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosIngreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosIngreso(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosIngreso(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosIngreso. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosIngreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosEgreso"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosEgreso(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         String tipo_empresa = this.companyMapper.listTipoEmpresaxId(ccostos.getId_empresa());
         List objtList;
         if (tipo_empresa.equals("P")) {
            objtList = this.centroCostosService.listarCentroCostosEgresoProductora(ccostos);
         } else {
            objtList = this.centroCostosService.listarCentroCostosEgresoServicios(ccostos);
         }

         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosEgreso. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosEgreso",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosNivel2"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosNivel2(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosNivel2(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosNivel2. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosNivel2",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosNivel3"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosNivel3(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosNivel3(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionOk);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosNivel3. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosNivel3",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosNivel4"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosNivel4(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosNivel4(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosNivel4. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosNivel4",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosTipoVentaNivel1"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosTipoVentaNivel1(@RequestBody @Validated _Centro_Costo _centro_costo, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosTipoVentaNivel1(_centro_costo);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel1. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosTipoVentaNivel1",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            _centro_costo
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosTipoVentaNivel2"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosTipoVentaNivel2(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosTipoVentaNivel2(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel2. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosTipoVentaNivel2",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosTipoVentaNivel3"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosTipoVentaNivel3(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosTipoVentaNivel3(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionOk);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel3. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosTipoVentaNivel3",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostosTipoVentaNivel4"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostosTipoVentaNivel4(@RequestBody @Validated _Centro_Costo ccostos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listarCentroCostosTipoVentaNivel4(ccostos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostosTipoVentaNivel4. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostosTipoVentaNivel4",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            ccostos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/retornaListaCosto"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaListaCosto(@RequestBody @Validated _Centro_Costo costos, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.retornaListaCosto(costos);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " retornaListaCosto. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaListaCosto",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            costos
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarCentroCosto"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarCentroCosto(@RequestBody @Validated _Centro_Costo centrocosto, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         if (centrocosto.getId_centro_costo() != null) {
            cat = this.centroCostosService.eliminarCentroCosto(centrocosto);
         }

         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El centro de costo fue eliminado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El centro de costo no fue eliminado correctamente");
            throw new Exception("El centro de costo no fue eliminado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " eliminarCentroCosto. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarCentroCosto",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            centrocosto
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listaCentroCostoxIdEmpresDA"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listaCentroCostoxIdEmpresDA(@RequestBody @Validated _Centro_Costo _centro_costo, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listaCentroCostoxIdEmpresDA(_centro_costo);
         if (objtList != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setAaData(objtList);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listaCentroCostoxIdEmpresDA. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listaCentroCostoxIdEmpresDA",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            _centro_costo
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCentroCostoxTipo"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCentroCostoxTipo(@RequestBody @Validated _Centro_Costo centro_costo, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listaCentroCostoxTipo(centro_costo);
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
         System.out.println(this.getClass().getSimpleName() + " listarCentroCostoxTipo. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarCentroCostoxTipo",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centro_costo
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listCCporEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listCCporEmpresa(@RequestBody @Validated _Centro_Costo centro_costo, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.centroCostosService.listCCporEmpresa(centro_costo);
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
         System.out.println(this.getClass().getSimpleName() + " listCCporEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listCCporEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            centro_costo
         );
      }
   }
}
