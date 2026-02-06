package com.ptech.gemp.controller.gateway;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._DocumentoCpe;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service._ClienteService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._EgresoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/public/sunat"})
public class PruebasSunatRestController {
   @Autowired
   _CompanyService companyService;
   @Autowired
   _ClienteService clienteService;
   @Autowired
   ParametrosService parametrosService;
   @Resource(
      name = "egresoService"
   )
   _EgresoService egresoService;

   @RequestMapping(
      method = {RequestMethod.GET},
      value = {"/facturacion"}
   )
   public void facturacion(HttpServletRequest request, HttpServletResponse response) {
      String[] args = null;

      try {
         Integer e = 1;
      } catch (Exception var5) {
         System.out.print("Error facturacion " + var5.getMessage());
      }
   }

   @RequestMapping(
      method = {RequestMethod.POST},
      value = {"/consultaEstadodocumento"}
   )
   public ResponseWrapper consultaEstadoDocumento(@RequestBody @Validated _DocumentoCpe documento, HttpServletRequest request) {
      String[] rpta_sunat = null;
      ResponseWrapper obj_respuesta = new ResponseWrapper();
      Boolean campos_incompletos = false;
      Integer inserta_documento = 0;
      Integer inserta_detalle_document = 0;
      _Company company = new _Company();

      try {
         company.setId_empresa(documento.getId_empresa());
         company = this.companyService.retornaEmpresaPorIdempresa(company);
         String ruc = company.getNro_documento_empresa();
         String UsuSol = company.getUsuario_sol_empresa();
         String PassSol = company.getPass_sol_empresa();
         String PassFirma = company.getPass_firma_empresa();
         documento.setRuc_empresaEmisora(ruc);
         documento.setUserSol_empresaEmisora(UsuSol);
         documento.setPassSol_empresaEmisora(PassSol);
         documento.setPassFirma_empresaEmisora(PassFirma);
         obj_respuesta.setEstado(Integer.parseInt(rpta_sunat[0]));
         obj_respuesta.setMsg(rpta_sunat[2]);
      } catch (Exception var13) {
         System.out.println(this.getClass().getSimpleName() + "/generaDocumentoLinea nro : " + var13.getStackTrace()[0].getLineNumber());
         System.out.print("Error " + var13.getMessage());
      }

      return obj_respuesta;
   }

   @RequestMapping(
      method = {RequestMethod.GET},
      value = {"/listarEgresosPorPagar"}
   )
   public ResponseWrapper listarEgresosPorPagar(@RequestBody @Validated _Egreso egreso, HttpServletRequest request) {
      ResponseWrapper obj_respuesta = new ResponseWrapper();
      new ArrayList();

      try {
         List objtList = this.egresoService.listarEgresosPorPagar(egreso);
      } catch (Exception var6) {
         System.out.println(this.getClass().getSimpleName() + "/listarEgresosPorPagarLinea nro : " + var6.getStackTrace()[0].getLineNumber());
         System.out.print("Error " + var6.getMessage());
      }

      return obj_respuesta;
   }
}
