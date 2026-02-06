package com.ptech.gemp.controller;

import java.util.Base64;
import java.awt.image.BufferedImage;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import javax.imageio.ImageIO;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Users;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.domain._TipoCobro;
import com.ptech.gemp.domain._TipoOperacionEgreso;
import com.ptech.gemp.domain._TipoOperacionIngreso;
import com.ptech.gemp.domain._Tipo_Empresa;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service.UsersService;
import com.ptech.gemp.service._CobroService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._Tipo_OperacionEgresoService;
import com.ptech.gemp.service._Tipo_OperacionIngresoService;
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
@RequestMapping({"/api/company"})
public class _CompanyRestController {
   @Resource(
      name = "companyService"
   )
   _CompanyService companyService;
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   @Resource(
      name = "tipoOperacionEgresoService"
   )
   _Tipo_OperacionEgresoService tipoOperacionEgresoService;
   @Resource(
      name = "tipoOperacionIngresoService"
   )
   _Tipo_OperacionIngresoService tipoOperacionIngresoService;
   @Resource(
      name = "cobroService"
   )
   _CobroService cobroService;
   @Resource(
      name = "usersService"
   )
   UsersService usersService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/insertaEmpresa"},
      method = {RequestMethod.POST},
      consumes = {"multipart/form-data"}
   )
   @ResponseBody
   public Object handleFileUpload(@RequestPart("empresa") _Company empresa, @RequestPart("files") MultipartFile[] files, HttpServletRequest request) throws Exception {
      String directorio = System.getProperty("user.dir");
      String separador = System.getProperty("file.separator");
      MultipartFile file = null;
      Integer empresa_registrada = 0;
      ResponseWrapper response = new ResponseWrapper();
      _Parametros parametro = new _Parametros();
      new ArrayList();
      parametro.setGrupo("INI");
      parametro.setId_empresa(0);
      List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
      if (lsPar != null && lsPar.size() > 0) {
         String rutabase = "";
         String rutagenLogo = "";
         String idempresa_modelo = "";
         String rutafiles = "";

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
               String[] dir = ((_Parametros)lsPar.get(i)).getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRLOG")) {
               rutagenLogo = ((_Parametros)lsPar.get(i)).getValor();
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("EMPMOD")) {
               idempresa_modelo = ((_Parametros)lsPar.get(i)).getValor();
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRFILES")) {
               rutafiles = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         String dir_base = directorio + separador + rutabase + separador + rutafiles;

         try {
            if (files.length != 0) {
               file = files[0];
               file.getSize();
               byte[] bytes = file.getBytes();
               File dirempresa = new File(dir_base + separador + empresa.getNro_documento_empresa());
               if (dirempresa.mkdirs()) {
                  System.out.println("Directory is created");
               } else {
                  System.out.println("Directory cannot be created");
               }

               String fileName = empresa.getNro_documento_empresa() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
               String path = "";
               path = dir_base + separador + empresa.getNro_documento_empresa() + separador + fileName;
               BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(new File(path)));
               stream.write(bytes);
               stream.close();
               empresa.setLogo(fileName);
               empresa.setUrlimagen(path);
               empresa.setEstado(1);
               empresa.setHabilitado(true);
               empresa_registrada = this.companyService.insertEmpresa(empresa);
               if (empresa_registrada > 0) {
                  _TipoCobro tipo_cobro = new _TipoCobro();
                  _TipoOperacionEgreso tipo_operacion_egreso = new _TipoOperacionEgreso();
                  _TipoOperacionIngreso tipo_operacion_ingreso = new _TipoOperacionIngreso();
                  new ArrayList();
                  new ArrayList();
                  new ArrayList();
                  tipo_cobro.setId_empresa(empresa.getId_empresa());
                  tipo_operacion_egreso.setId_empresa(empresa.getId_empresa());
                  tipo_operacion_ingreso.setId_empresa(empresa.getId_empresa());
                  List<_TipoOperacionIngreso> lsoperacingreso_modelo = this.tipoOperacionIngresoService.retornaTipoOperacionIngreso(tipo_operacion_ingreso);
                  List<_TipoOperacionEgreso> lsoperacegreso_modelo = this.tipoOperacionEgresoService.retornaTipoOperacionEgreso(tipo_operacion_egreso);

                  for (_TipoCobro tipo : this.cobroService.retornaTipoCobro(tipo_cobro)) {
                     tipo.setId_empresa(empresa.getId_empresa());
                     this.cobroService.insertarTipoCobro(tipo);
                  }

                  for (_TipoOperacionEgreso tipo_egreso : lsoperacegreso_modelo) {
                     tipo_egreso.setId_empresa(empresa.getId_empresa());
                     this.tipoOperacionEgresoService.insertaTipoOperacionEgreso(tipo_egreso);
                  }

                  for (_TipoOperacionIngreso tipo_ingreso : lsoperacingreso_modelo) {
                     tipo_ingreso.setId_empresa(empresa.getId_empresa());
                     this.tipoOperacionIngresoService.insertaTipoOperacionIngreso(tipo_ingreso);
                  }
               }
            } else {
               File dirempresax = new File(dir_base + separador + empresa.getNro_documento_empresa());
               if (dirempresax.mkdirs()) {
                  System.out.println("Directory is created");
               } else {
                  System.out.println("Directory cannot be created");
               }

               empresa.setEstado(1);
               empresa_registrada = this.companyService.insertEmpresa(empresa);
               if (empresa_registrada > 0) {
                  _TipoCobro tipo_cobro = new _TipoCobro();
                  _TipoOperacionEgreso tipo_operacion_egreso = new _TipoOperacionEgreso();
                  _TipoOperacionIngreso tipo_operacion_ingreso = new _TipoOperacionIngreso();
                  new ArrayList();
                  new ArrayList();
                  new ArrayList();
                  tipo_cobro.setId_empresa(empresa.getId_empresa());
                  tipo_operacion_egreso.setId_empresa(empresa.getId_empresa());
                  tipo_operacion_ingreso.setId_empresa(empresa.getId_empresa());
                  List<_TipoOperacionIngreso> lsoperacingreso_modelo = this.tipoOperacionIngresoService.retornaTipoOperacionIngreso(tipo_operacion_ingreso);
                  List<_TipoOperacionEgreso> lsoperacegreso_modelo = this.tipoOperacionEgresoService.retornaTipoOperacionEgreso(tipo_operacion_egreso);

                  for (_TipoCobro tipo : this.cobroService.retornaTipoCobro(tipo_cobro)) {
                     tipo.setId_empresa(empresa.getId_empresa());
                     this.cobroService.insertarTipoCobro(tipo);
                  }

                  for (_TipoOperacionEgreso tipo_egreso : lsoperacegreso_modelo) {
                     tipo_egreso.setId_empresa(empresa.getId_empresa());
                     this.tipoOperacionEgresoService.insertaTipoOperacionEgreso(tipo_egreso);
                  }

                  for (_TipoOperacionIngreso tipo_ingreso : lsoperacingreso_modelo) {
                     tipo_ingreso.setId_empresa(empresa.getId_empresa());
                     this.tipoOperacionIngresoService.insertaTipoOperacionIngreso(tipo_ingreso);
                  }
               }
            }

            if (empresa_registrada != null && empresa_registrada > 0) {
               response.setEstado(Constantes.valTransaccionOk);
               response.setMsg("La empresa fue insertada correctamente");
               response.setDefaultObj(empresa);
            } else {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("La empresa no fue insertada correctamente");
               response.setDefaultObj(empresa);
            }
         } catch (Exception var29) {
            System.out.println(this.getClass().getSimpleName() + " insertaEmpresa. ERROR : " + var29.getMessage());
            System.out.println(this.getClass().getSimpleName() + "/insertaEmpresaLinea nro : " + var29.getStackTrace()[0].getLineNumber());
            throw new ExceptionResponse(
               new Date(),
               this.getClass().getSimpleName() + "/insertaEmpresa",
               var29.getStackTrace()[0].getFileName()
                  + " => "
                  + var29.getStackTrace()[0].getMethodName()
                  + " => "
                  + var29.getClass()
                  + " => message: "
                  + var29.getMessage()
                  + "=> linea nro: "
                  + var29.getStackTrace()[0].getLineNumber(),
               empresa
            );
         }
      }

      return response;
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/subirCertificado"},
      method = {RequestMethod.POST},
      consumes = {"multipart/form-data"}
   )
   @ResponseBody
   public Object subirCertificado(@RequestPart("empresa") _Company empresa, @RequestPart("files") MultipartFile[] files, HttpServletRequest request) throws Exception {
      MultipartFile file = null;
      Integer firma_actualizada = 0;
      ResponseWrapper response = new ResponseWrapper();
      _Parametros parametro = new _Parametros();
      new ArrayList();
      parametro.setGrupo("INI");
      parametro.setId_empresa(0);
      List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
      if (lsPar != null && lsPar.size() > 0) {
         String rutabase = "";

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
               rutabase = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         try {
            if (files.length == 0) {
               System.out.println("No se ha subido ningun archivo");
               throw new Exception("No se ha subido ningun archivo");
            }

            for (int ix = 0; ix < files.length; ix++) {
               file = files[ix];
               if (file.isEmpty()) {
                  System.out.println("Fallo al subir " + file.getOriginalFilename() + " porque el archivo estÃ¡ vacÃ­o.\n");
                  response.setEstado(0);
                  return response;
               }

               file.getSize();
               byte[] bytes = file.getBytes();
               String fileName = empresa.getNro_documento_empresa() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
               String path = "";
               path = rutabase + "//" + empresa.getNro_documento_empresa() + "//" + fileName;
               BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(new File(path)));
               stream.write(bytes);
               stream.close();
               empresa.setUrlfirma(path);
               firma_actualizada = this.companyService.actualizarFirma(empresa);
               if (firma_actualizada != null && firma_actualizada > 0) {
                  response.setEstado(Constantes.valTransaccionOk);
                  response.setMsg("El cliente fue insertado correctamente");
               } else {
                  response.setEstado(Constantes.valTransaccionErrornull);
                  response.setMsg("El cliente no fue insertado correctamente");
               }
            }
         } catch (Exception var15) {
            System.out.println(this.getClass().getSimpleName() + " subirCertificado. ERROR : " + var15.getMessage());
            System.out.println(this.getClass().getSimpleName() + "/subirCertificadoLinea nro : " + var15.getStackTrace()[0].getLineNumber());
            throw new ExceptionResponse(
               new Date(),
               this.getClass().getSimpleName() + "/subirCertificado",
               var15.getStackTrace()[0].getFileName()
                  + " => "
                  + var15.getStackTrace()[0].getMethodName()
                  + " => "
                  + var15.getClass()
                  + " => message: "
                  + var15.getMessage()
                  + "=> linea nro: "
                  + var15.getStackTrace()[0].getLineNumber(),
               empresa
            );
         }
      }

      return response;
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarEmpresa(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.companyService.listEmpresa();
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
         System.out.println(this.getClass().getSimpleName() + " listarEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarEmpresaxIdUsuario"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarEmpresaxIdUsuario(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         Users usu = new Users();
         usu.setId_usuarios(company.getId_usuarios());
         usu = this.usersService.retornaUsuariosxIdUsuario(usu);
         List objtList;
         if (!usu.getPerfiles().getNombres().equals("Administrador")) {
            objtList = this.companyService.listEmpresaxIdUsuario(company);
         } else {
            objtList = this.companyService.listEmpresa();
         }

         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarEmpresaxIdUsuario. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarEmpresaxIdUsuario",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarTipoEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarTipoEmpresa(@RequestBody @Validated _Tipo_Empresa tpoCompany, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         List objtList = this.companyService.listTipoEmpresa();
         if (objtList != null && objtList.size() > 0) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setAaData(objtList);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarTipoEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarTipoEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            tpoCompany
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/actualizarEmpresa"},
      method = {RequestMethod.POST},
      consumes = {"multipart/form-data"}
   )
   @ResponseBody
   public Object handleFileUpload1(@RequestPart("empresa") _Company empresa, @RequestPart("files") MultipartFile[] files, HttpServletRequest request) throws Exception {
      String directorio = System.getProperty("user.dir");
      String separador = System.getProperty("file.separator");
      InputStream inputStream = null;
      OutputStream outputStream = null;
      MultipartFile file = null;
      Integer empresa_actualizada = 0;
      ResponseWrapper response = new ResponseWrapper();
      _Parametros parametro = new _Parametros();
      new ArrayList();
      parametro.setGrupo("INI");
      parametro.setId_empresa(0);
      List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
      if (lsPar != null && lsPar.size() > 0) {
         String rutabase = "";
         String rutagenLogo = "";
         String rutafiles = "";

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
               String[] dir = ((_Parametros)lsPar.get(i)).getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRLOG")) {
               rutagenLogo = ((_Parametros)lsPar.get(i)).getValor();
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRFILES")) {
               rutafiles = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         String dir_base = directorio + separador + rutabase + separador + rutafiles;

         try {
            if (files.length != 0) {
               file = files[0];
               file.getSize();
               byte[] bytes = file.getBytes();
               File dirempresa = new File(dir_base + separador + empresa.getNro_documento_empresa());
               dirempresa.mkdir();
               String fileName = empresa.getNro_documento_empresa() + "." + FilenameUtils.getExtension(file.getOriginalFilename());
               String path = "";
               path = dir_base + separador + empresa.getNro_documento_empresa() + separador + fileName;
               BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(new File(path)));
               stream.write(bytes);
               stream.close();
               empresa.setLogo(fileName);
               empresa.setUrlimagen(path);
               empresa_actualizada = this.companyService.actualizarEmpresa(empresa);
            } else {
               new _Company();
               _Company var34 = this.companyService.retornaEmpresaPorIdempresa(empresa);
               if (empresa.getUrlimagen() != null) {
                  File dirdirectory = new File(dir_base + separador + var34.getNro_documento_empresa());
                  if (dirdirectory.exists()) {
                     File archivo = new File(var34.getUrlimagen());
                     if (archivo.exists()) {
                        String path = "";
                        File dirempresa = new File(dir_base + separador + empresa.getNro_documento_empresa());
                        dirempresa.mkdirs();
                        String dirName = dir_base + separador + var34.getNro_documento_empresa();
                        ByteArrayOutputStream baos = new ByteArrayOutputStream(1000);
                        BufferedImage img = ImageIO.read(new File(dirName, var34.getLogo()));
                        ImageIO.write(img, "png", baos);
                        baos.flush();
                        String base64String = Base64.getEncoder().encodeToString(baos.toByteArray());
                        baos.close();
                        byte[] bytearray = Base64.getDecoder().decode(base64String);
                        String filenewimage = empresa.getNro_documento_empresa() + "." + FilenameUtils.getExtension(var34.getLogo());
                        BufferedImage imag = ImageIO.read(new ByteArrayInputStream(bytearray));
                        ImageIO.write(imag, "png", new File(dir_base + separador + empresa.getNro_documento_empresa(), filenewimage));
                        path = dir_base + separador + empresa.getNro_documento_empresa() + separador + filenewimage;
                        empresa.setUrlimagen(path);
                        empresa.setLogo(filenewimage);
                        FileUtils.deleteDirectory(new File(dirName));
                     } else {
                        String dirName = dir_base + separador + var34.getNro_documento_empresa();
                        FileUtils.deleteDirectory(new File(dirName));
                        empresa.setUrlimagen(null);
                        empresa_actualizada = this.companyService.actualizarEmpresa(empresa);
                     }
                  }
               } else {
                  String dirName = dir_base + separador + var34.getNro_documento_empresa();
                  FileUtils.deleteDirectory(new File(dirName));
                  empresa.setUrlimagen(null);
                  empresa_actualizada = this.companyService.actualizarEmpresa(empresa);
               }
            }

            if (empresa_actualizada == null || empresa_actualizada <= 0) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("La empresa no fue actualizada correctamente");
               response.setDefaultObj(empresa);
               throw new Exception("La empresa no fue actualizada correctamente");
            }

            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La empresa fue actualizada correctamente");
            response.setDefaultObj(empresa);
         } catch (Exception var29) {
            System.out.println(this.getClass().getSimpleName() + " actualizarEmpresa. ERROR : " + var29.getMessage());
            System.out.println(this.getClass().getSimpleName() + "/actualizarEmpresaLinea nro : " + var29.getStackTrace()[0].getLineNumber());
            throw new ExceptionResponse(
               new Date(),
               this.getClass().getSimpleName() + "/actualizarEmpresa",
               var29.getStackTrace()[0].getFileName()
                  + " => "
                  + var29.getStackTrace()[0].getMethodName()
                  + " => "
                  + var29.getClass()
                  + " => message: "
                  + var29.getMessage()
                  + "=> linea nro: "
                  + var29.getStackTrace()[0].getLineNumber(),
               empresa
            );
         }
      }

      return response;
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/eliminarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper eliminarEmpresa(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      ResponseWrapper response = new ResponseWrapper();
      String directorio = System.getProperty("user.dir");
      String separador = System.getProperty("file.separator");
      String rutafiles = "";
      String rutabase = "";
      String rutagenLogo = "";

      try {
         _Parametros parametro = new _Parametros();
         new ArrayList();
         parametro.setGrupo("INI");
         parametro.setId_empresa(0);
         List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
               String[] dir = ((_Parametros)lsPar.get(i)).getValor().split("\\|");
               rutabase = dir[0] + separador + dir[1] + separador + dir[2];
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRLOG")) {
               rutagenLogo = ((_Parametros)lsPar.get(i)).getValor();
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRFILES")) {
               rutafiles = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         String dir_base = directorio + separador + rutabase + separador + rutafiles;
         String dirName = dir_base + separador + company.getNro_documento_empresa();
         FileUtils.deleteDirectory(new File(dirName));
         Integer cat = 0;
         cat = this.companyService.eliminarEmpresa(company);
         if (cat != null && cat > 0) {
            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("La empresa fue eliminada correctamente");
            return response;
         } else {
            response.setEstado(Constantes.valTransaccionErrornull);
            response.setMsg("La empresa no fue eliminada correctamente");
            throw new Exception("La empresa no fue eliminada correctamente");
         }
      } catch (Exception var14) {
         System.out.println(this.getClass().getSimpleName() + " eliminarEmpresa. ERROR : " + var14.getMessage());
         System.out.println(this.getClass().getSimpleName() + "/eliminarEmpresaLinea nro : " + var14.getStackTrace()[0].getLineNumber());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/eliminarEmpresa",
            var14.getStackTrace()[0].getFileName()
               + " => "
               + var14.getStackTrace()[0].getMethodName()
               + " => "
               + var14.getClass()
               + " => message: "
               + var14.getMessage()
               + "=> linea nro: "
               + var14.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/datosActualizarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper datosActualizarEmpresa(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new _Company();
      byte[] file = null;
      ResponseWrapper obj = new ResponseWrapper();
      String directorio = System.getProperty("user.dir");
      String separador = System.getProperty("file.separator");
      String rutafiles = "";
      String rutabase = "";
      String rutagenLogo = "";
      _Parametros parametro = new _Parametros();
      new ArrayList();
      parametro.setGrupo("INI");
      parametro.setId_empresa(0);
      List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);

      for (int i = 0; i < lsPar.size(); i++) {
         if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
            String[] dir = ((_Parametros)lsPar.get(i)).getValor().split("\\|");
            rutabase = dir[0] + separador + dir[1] + separador + dir[2];
         }

         if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRLOG")) {
            rutagenLogo = ((_Parametros)lsPar.get(i)).getValor();
         }

         if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRFILES")) {
            rutafiles = ((_Parametros)lsPar.get(i)).getValor();
         }
      }

      String dir_base = directorio + separador + rutabase + separador + rutafiles;

      try {
         _Company emp = this.companyService.retornaEmpresaPorIdempresa(company);
         if (emp.getUrlimagen() == null) {
            if (emp != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setDefaultObj(emp);
               obj.setFile(file);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setDefaultObj(emp);
               obj.setFile(file);
            }
         } else {
            File archivo = new File(emp.getUrlimagen());
            if (!archivo.exists()) {
               System.out.println("OJO: Â¡Â¡No existe el archivo de imagen!!");
            } else {
               file = Files.readAllBytes(new File(emp.getUrlimagen()).toPath());
            }

            if (emp != null) {
               obj.setEstado(Constantes.valTransaccionOk);
               obj.setDefaultObj(emp);
               obj.setFile(file);
            } else {
               obj.setMsg("No existen registros para el filtro");
               obj.setEstado(Constantes.valTransaccionNoEncontro);
               obj.setDefaultObj(emp);
               obj.setFile(file);
            }
         }

         return obj;
      } catch (Exception var16) {
         System.out.println(this.getClass().getSimpleName() + " datosActualizarEmpresa. ERROR : " + var16.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/datosActualizarEmpresa",
            var16.getStackTrace()[0].getFileName()
               + " => "
               + var16.getStackTrace()[0].getMethodName()
               + " => "
               + var16.getClass()
               + " => message: "
               + var16.getMessage()
               + "=> linea nro: "
               + var16.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/cargarArchivoEmpresa"},
      method = {RequestMethod.POST},
      consumes = {"multipart/form-data"}
   )
   @ResponseBody
   public Object handleFileUpload3(@RequestPart("empresa") _Company empresa, @RequestPart("files") MultipartFile[] files, HttpServletRequest request) throws Exception {
      MultipartFile file = null;
      Integer empresa_actualizada = 0;
      ResponseWrapper response = new ResponseWrapper();
      _Parametros parametro = new _Parametros();
      new ArrayList();
      parametro.setGrupo("INI");
      parametro.setId_empresa(0);
      List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
      if (lsPar != null && lsPar.size() > 0) {
         String rutabase = "";
         String rutagenLogo = "";

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
               rutabase = ((_Parametros)lsPar.get(i)).getValor();
            }

            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRLOG")) {
               rutagenLogo = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         try {
            if (files.length != 0) {
               file = files[0];
               file.getSize();
               byte[] bytes = file.getBytes();
               File dirempresa = new File(rutabase + "//" + empresa.getNro_documento_empresa());
               dirempresa.mkdir();
               if (empresa.getUrlarchivo() != null) {
                  Files.deleteIfExists(Paths.get(empresa.getUrlarchivo()));
               }

               String fileName = file.getOriginalFilename();
               String path = "";
               path = rutabase + "//" + empresa.getNro_documento_empresa() + "//" + fileName;
               BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(new File(path)));
               stream.write(bytes);
               stream.close();
               empresa.setArchivo(fileName);
               empresa.setUrlarchivo(path);
               empresa_actualizada = this.companyService.actualizarEmpresa(empresa);
            } else if (empresa.getUrlimagen() != null) {
               String path = "";
               path = rutabase + "//" + empresa.getNro_documento_empresa() + "//" + empresa.getLogo();
               empresa.setUrlimagen(path);
               empresa_actualizada = this.companyService.actualizarEmpresa(empresa);
            }

            if (empresa_actualizada == null || empresa_actualizada <= 0) {
               response.setEstado(Constantes.valTransaccionErrornull);
               response.setMsg("El cliente no fue insertado correctamente");
               response.setDefaultObj(empresa);
               throw new Exception("La empresa no fue insertada correctamente");
            }

            response.setEstado(Constantes.valTransaccionOk);
            response.setMsg("El cliente fue insertado correctamente");
            response.setDefaultObj(empresa);
         } catch (Exception var16) {
            System.out.println(this.getClass().getSimpleName() + " cargarArchivoEmpresa. ERROR : " + var16.getMessage());
            System.out.println(this.getClass().getSimpleName() + "/cargarArchivoEmpresaLinea nro : " + var16.getStackTrace()[0].getLineNumber());
            throw new ExceptionResponse(
               new Date(),
               this.getClass().getSimpleName() + "/cargarArchivoEmpresa",
               var16.getStackTrace()[0].getFileName()
                  + " => "
                  + var16.getStackTrace()[0].getMethodName()
                  + " => "
                  + var16.getClass()
                  + " => message: "
                  + var16.getMessage()
                  + "=> linea nro: "
                  + var16.getStackTrace()[0].getLineNumber(),
               empresa
            );
         }
      }

      return response;
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/descargaArchivo"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] DescargarArchivos(@RequestBody @Validated _Company empresa, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         new ArrayList();
         new ResponseWrapper();
         _Parametros parametro = new _Parametros();
         String file = "";
         ServletContext context = request.getServletContext();
         parametro.setGrupo("INI");
         parametro.setId_empresa(0);
         List<_Parametros> e = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
         String rutabase = "";
         String rutagenLogo = "";

         for (int i = 0; i < e.size(); i++) {
            if (((_Parametros)e.get(i)).getCodigo().equals("DIRBAS")) {
               rutabase = ((_Parametros)e.get(i)).getValor();
            }

            if (((_Parametros)e.get(i)).getCodigo().equals("DIRLOG")) {
               rutagenLogo = ((_Parametros)e.get(i)).getValor();
            }
         }

         String appPath2 = rutabase + "//" + empresa.getNro_documento_empresa() + "//" + empresa.getArchivo();
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var13) {
         System.out.println("" + var13.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/descargaArchivo",
            var13.getStackTrace()[0].getFileName()
               + " => "
               + var13.getStackTrace()[0].getMethodName()
               + " => "
               + var13.getClass()
               + " => message: "
               + var13.getMessage()
               + "=> linea nro: "
               + var13.getStackTrace()[0].getLineNumber(),
            empresa
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/listarTipoCentroCosto"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper listarTipoCentroCosto(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new _Company();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         _Company comp = this.companyService.listarTipoCentroCosto(company);
         if (comp != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(comp);
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setDefaultObj(comp);
         }

         return obj;
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " listarTipoCentroCosto. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/listarTipoCentroCosto",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/habilitarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper habilitarEmpresa(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      Integer update = 0;
      ResponseWrapper obj = new ResponseWrapper();

      try {
         update = this.companyService.habilitarEmpresa(company);
         if (update != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(update);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setDefaultObj(update);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " habilitarEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/habilitarEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/desahabilitarEmpresa"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper desahabilitarEmpresa(@RequestBody @Validated _Company company, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      Integer update = 0;
      ResponseWrapper obj = new ResponseWrapper();

      try {
         update = this.companyService.desahabilitarEmpresa(company);
         if (update != null) {
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setDefaultObj(update);
            return obj;
         } else {
            obj.setMsg("No existen registros para el filtro");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            throw new Exception("No existen registros para el filtro");
         }
      } catch (Exception var7) {
         System.out.println(this.getClass().getSimpleName() + " desahabilitarEmpresa. ERROR : " + var7.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/desahabilitarEmpresa",
            var7.getStackTrace()[0].getFileName()
               + " => "
               + var7.getStackTrace()[0].getMethodName()
               + " => "
               + var7.getClass()
               + " => message: "
               + var7.getMessage()
               + "=> linea nro: "
               + var7.getStackTrace()[0].getLineNumber(),
            company
         );
      }
   }
}
