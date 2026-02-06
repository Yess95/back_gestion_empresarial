package com.ptech.gemp.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import com.ptech.gemp.domain._Clientes;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.domain._Producto;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.utils.Constantes;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"api/excel"})
public class ExcelRestController {
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;

   @RequestMapping(
      value = {"/ExcelModeloBaseProducto"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] ExcelModeloBaseProducto(@RequestBody @Validated _Producto producto, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String desc_mes = "";
         String file = "";
         ServletContext context = request.getServletContext();
         Double I_cos_tot_tot = 0.0;
         Double S_cos_tot_tot = 0.0;
         Double Val_cos_tot_tot = 0.0;
         _Parametros parametro = new _Parametros();
         new ArrayList();
         String rutaExcelbase = "";
         parametro.setGrupo("INI");
         parametro.setId_empresa(Constantes.parametroIdEmpresaGlobal);
         List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIREXCEBAS")) {
               rutaExcelbase = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         String appPath2 = rutaExcelbase + "EXCEL_BASE_PRODUCTO.xlsx";
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var15) {
         System.out.println(this.getClass().getSimpleName() + " ExcelModeloBaseProducto. ERROR : " + var15.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/ExcelModeloBaseProducto",
            var15.getStackTrace()[0].getFileName()
               + " => "
               + var15.getStackTrace()[0].getMethodName()
               + " => "
               + var15.getClass()
               + " => message: "
               + var15.getMessage()
               + "=> linea nro: "
               + var15.getStackTrace()[0].getLineNumber(),
            producto
         );
      }
   }

   @RequestMapping(
      value = {"/ExcelModeloBaseCliente"},
      method = {RequestMethod.POST}
   )
   @ResponseBody
   public byte[] ExcelModeloBaseCliente(@RequestBody @Validated _Clientes cliente, HttpServletRequest request) throws Exception {
      byte[] data = null;

      try {
         String desc_mes = "";
         String file = "";
         ServletContext context = request.getServletContext();
         Double I_cos_tot_tot = 0.0;
         Double S_cos_tot_tot = 0.0;
         Double Val_cos_tot_tot = 0.0;
         _Parametros parametro = new _Parametros();
         new ArrayList();
         String rutaExcelbase = "";
         parametro.setGrupo("INI");
         parametro.setId_empresa(Constantes.parametroIdEmpresaGlobal);
         List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);

         for (int i = 0; i < lsPar.size(); i++) {
            if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIREXCEBAS")) {
               rutaExcelbase = ((_Parametros)lsPar.get(i)).getValor();
            }
         }

         String appPath2 = rutaExcelbase + "EXCEL_BASE_CLIENTE.xlsx";
         Path path = Paths.get(appPath2);
         return Files.readAllBytes(path);
      } catch (IOException var15) {
         System.out.println(this.getClass().getSimpleName() + " ExcelModeloBaseCliente. ERROR : " + var15.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/ExcelModeloBaseCliente",
            var15.getStackTrace()[0].getFileName()
               + " => "
               + var15.getStackTrace()[0].getMethodName()
               + " => "
               + var15.getClass()
               + " => message: "
               + var15.getMessage()
               + "=> linea nro: "
               + var15.getStackTrace()[0].getLineNumber(),
            cliente
         );
      }
   }
}
