package com.ptech.gemp.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._Ingreso;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service._ClienteService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._EgresoService;
import com.ptech.gemp.service._IngresoService;
import com.ptech.gemp.service.__DocumentoServiceGemp;
import com.ptech.gemp.utils.Constantes;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping({"/api/cliente"})
public class _ClienteRestController {
   @Resource(
      name = "clienteService"
   )
   _ClienteService clienteService;
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   @Resource(
      name = "companyService"
   )
   _CompanyService companyService;
   @Resource(
      name = "ingresoService"
   )
   _IngresoService ingresoService;
   @Resource(
      name = "egresoService"
   )
   _EgresoService egresoService;
   @Resource(
      name = "documentoServiceGemp"
   )
   __DocumentoServiceGemp documentoServiceGemp;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaCliente"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper insertCliente(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.clienteService.insertarCliente(cliente);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El cliente fue insertado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El cliente no fue insertado correctamente");
            throw new Exception("El cliente no fue insertado correctamente");
         }
      } catch (Exception var5) {
         System.out.println(this.getClass().getSimpleName() + " insertarCliente. ERROR : " + var5.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaCliente",
            var5.getStackTrace()[0].getFileName()
               + " => "
               + var5.getStackTrace()[0].getMethodName()
               + " => "
               + var5.getClass()
               + " => message: "
               + var5.getMessage()
               + "=> linea nro: "
               + var5.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarCliente"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarCliente(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.clienteService.listarCliente(cliente);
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
         System.out.println(this.getClass().getSimpleName() + " listCliente. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/insertaCliente",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarCliente"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper actualizarCliente(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         cat = this.clienteService.actualizarCliente(cliente);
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
         System.out.println(this.getClass().getSimpleName() + " actualizarCliente. ERROR : " + var6.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/actualizarClienteLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/actualizarCliente",
            var6.getStackTrace()[0].getFileName()
               + " => "
               + var6.getStackTrace()[0].getMethodName()
               + " => "
               + var6.getClass()
               + " => message: "
               + var6.getMessage()
               + "=> linea nro: "
               + var6.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarCliente"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarCliente(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();

      try {
         Integer cat = 0;
         new ArrayList();
         __DocumentoGemp doc = new __DocumentoGemp();
         new _Clientes();
         doc.setId_cliente(cliente.getId_cliente());

         for (__DocumentoGemp docu : this.documentoServiceGemp.listarDocumentoPorIdCliente(doc)) {
            if (docu.getId_ingreso() != null) {
               _Ingreso ingreso = new _Ingreso();
               ingreso.setId_ingreso(docu.getId_ingreso());
               cat = this.ingresoService.eliminarIngreso(ingreso);
            }

            if (docu.getId_egreso() != null) {
               _Egreso egreso = new _Egreso();
               egreso.setId_egreso(docu.getId_egreso());
               cat = this.egresoService.eliminarEgreso(egreso);
            }
         }

         cat = this.clienteService.eliminarDocumentoPorIdCliente(cliente);
         cat = this.clienteService.eliminarCliente(cliente);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El cliente fue eliminado correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El cliente no fue eliminado correctamente");
            throw new Exception("El cliente no fue eliminado correctamente");
         }
      } catch (Exception var11) {
         System.out.println(this.getClass().getSimpleName() + " eliminarCliente. ERROR : " + var11.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarClienteLinea nro : " + var11.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarCliente",
            var11.getStackTrace()[0].getFileName()
               + " => "
               + var11.getStackTrace()[0].getMethodName()
               + " => "
               + var11.getClass()
               + " => message: "
               + var11.getMessage()
               + "=> linea nro: "
               + var11.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarClientePorEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarClientePorEmpresa(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.clienteService.listarClientePorEmpresa(cliente);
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
         System.out.println(this.getClass().getSimpleName() + " listarClientePorEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarClientePorEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/cargarArchivoCliente"},
      method = {RequestMethod.POST},
      consumes = {"multipart/form-data"}
   )
   @ResponseBody
   public Object handleFileUpload3(@RequestPart("cliente") _Clientes cliente, @RequestPart("files") MultipartFile[] files, HttpServletRequest request) throws Exception {
      MultipartFile file = null;
      Integer empresa_actualizada = 0;
      ResponseWrapper response = new ResponseWrapper();
      Boolean bol = false;
      Boolean flgNull = false;
      _Parametros parametro = new _Parametros();
      new ArrayList();
      String rutabase = "";
      Integer cat = 0;

      try {
         if (files.length != 0) {
            file = files[0];
            file.getSize();
            byte[] bytes = file.getBytes();
            parametro.setGrupo("INI");
            parametro.setId_empresa(Constantes.parametroIdEmpresaGlobal);
            List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);

            for (int i = 0; i < lsPar.size(); i++) {
               if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
                  rutabase = ((_Parametros)lsPar.get(i)).getValor();
               }
            }

            _Company emp = new _Company();
            emp.setId_empresa(cliente.getId_empresa());
            emp = this.companyService.retornaEmpresaPorIdempresa(emp);
            bol = Files.deleteIfExists(Paths.get(rutabase + "\\RECURSOS\\" + emp.getNro_documento_empresa() + ".xlsx"));
            bol = false;
            BufferedOutputStream stream = new BufferedOutputStream(
               new FileOutputStream(new File(rutabase + "\\RECURSOS\\" + emp.getNro_documento_empresa() + ".xlsx"))
            );
            stream.write(bytes);
            stream.close();
            FileInputStream fsIP = new FileInputStream(rutabase + "\\RECURSOS\\" + emp.getNro_documento_empresa() + ".xlsx");
            XSSFWorkbook wb = new XSSFWorkbook(fsIP);
            XSSFSheet worksheet = wb.getSheetAt(0);

            for (int ix = 2; ix <= worksheet.getLastRowNum(); ix++) {
               XSSFRow fil1 = worksheet.getRow(ix);
               if (fil1 != null) {
                  XSSFCell A1 = fil1.getCell(0);
                  XSSFCell B1 = fil1.getCell(1);
                  XSSFCell C1 = fil1.getCell(2);
                  XSSFCell D1 = fil1.getCell(3);
                  XSSFCell E1 = fil1.getCell(4);
                  XSSFCell F1 = fil1.getCell(5);
                  XSSFCell G1 = fil1.getCell(6);
                  XSSFCell H1 = fil1.getCell(7);
                  XSSFCell I1 = fil1.getCell(8);
                  if (A1 == null || A1.getCellType() == CellType.BLANK) {
                     response.setEstado(Constantes.valTransaccionErrornull);
                     response.setMsg("Por favor complete los datos de la celda A" + (ix + 1) + " del documento Excel y vuelva a cargarlo al sistema");
                     return response;
                  }

                  if (A1.getCellType() != CellType.NUMERIC) {
                     response.setEstado(Constantes.valTransaccionErrornull);
                     response.setMsg("El número de documento solo debe contener digitos");
                     return response;
                  }

                  cliente.setTipo_doc(String.valueOf((int)A1.getNumericCellValue()));
                  if (B1 == null || B1.getCellType() == CellType.BLANK) {
                     response.setEstado(Constantes.valTransaccionErrornull);
                     response.setMsg("Por favor complete los datos de la celda B" + (ix + 1) + " del documento Excel y vuelva a cargarlo al sistema");
                     return response;
                  }

                  if (B1.getCellType() != CellType.NUMERIC) {
                     response.setEstado(Constantes.valTransaccionErrornull);
                     response.setMsg("El número de documento solo debe contener digitos, corregir celda B" + ix + 1);
                     return response;
                  }

                  cliente.setNro_doc(String.valueOf((int)B1.getNumericCellValue()));
                  if (C1 == null || C1.getCellType() == CellType.BLANK) {
                     cliente.setRazon_social("");
                  } else if (C1.getCellType() == CellType.STRING) {
                     cliente.setRazon_social(C1.getStringCellValue());
                  } else {
                     cliente.setRazon_social("");
                  }

                  if (D1 == null || D1.getCellType() == CellType.BLANK) {
                     cliente.setRazon_comercial("");
                  } else if (D1.getCellType() == CellType.STRING) {
                     cliente.setRazon_comercial(D1.getStringCellValue());
                  } else {
                     cliente.setRazon_comercial("");
                  }

                  if (E1 == null || E1.getCellType() == CellType.BLANK) {
                     cliente.setEmail("");
                  } else if (E1.getCellType() == CellType.STRING) {
                     cliente.setEmail(E1.getStringCellValue());
                  } else {
                     cliente.setEmail("");
                  }

                  if (F1 == null || F1.getCellType() == CellType.BLANK) {
                     cliente.setDireccion_fiscal("");
                  } else if (F1.getCellType() == CellType.STRING) {
                     cliente.setDireccion_fiscal(F1.getStringCellValue());
                  } else {
                     cliente.setDireccion_fiscal("");
                  }

                  if (G1 == null || G1.getCellType() == CellType.BLANK) {
                     cliente.setMovil("");
                  } else if (G1.getCellType() == CellType.NUMERIC) {
                     cliente.setMovil(String.valueOf((int)G1.getNumericCellValue()));
                  } else {
                     cliente.setMovil("");
                  }

                  if (H1 == null || H1.getCellType() == CellType.BLANK) {
                     cliente.setFijo("");
                  } else if (H1.getCellType() == CellType.NUMERIC) {
                     cliente.setFijo(String.valueOf((int)H1.getNumericCellValue()));
                  } else {
                     cliente.setFijo("");
                  }

                  if (I1 == null || I1.getCellType() == CellType.BLANK) {
                     cliente.setCuenta_detraccion("");
                  } else if (I1.getCellType() == CellType.NUMERIC) {
                     cliente.setCuenta_detraccion(String.valueOf((int)I1.getNumericCellValue()));
                  } else {
                     cliente.setCuenta_detraccion("");
                  }

                  cat = this.clienteService.actualizarClientePorNumDocumento(cliente);
                  if (cat == 0) {
                     cat = this.clienteService.insertarCliente(cliente);
                  }
               }
            }

            bol = Files.deleteIfExists(Paths.get(rutabase + "\\RECURSOS\\" + emp.getNro_documento_empresa() + ".xlsx"));
         }

         if (cat != null && cat > 0 && bol) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El cliente fue insertado correctamente");
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("El documento no pudo ser cargado correctamente");
         }

         return response;
      } catch (Exception var30) {
         System.out.println(this.getClass().getSimpleName() + " cargarArchivoCliente. ERROR : " + var30.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/cargarArchivoClienteLinea nro : " + var30.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/cargarArchivoCliente",
            var30.getStackTrace()[0].getFileName()
               + " => "
               + var30.getStackTrace()[0].getMethodName()
               + " => "
               + var30.getClass()
               + " => message: "
               + var30.getMessage()
               + "=> linea nro: "
               + var30.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarClienteDocumento"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarClienteDocumento(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.clienteService.listarClienteDocumento(cliente);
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
         System.out.println(this.getClass().getSimpleName() + " listarClienteDocumento. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarClienteDocumento",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }
}
