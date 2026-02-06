package com.ptech.gemp.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._DocumentoCpe;
import com.ptech.gemp.domain._Parametros;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.mail.ApplicationMailer;
import com.ptech.gemp.service.ParametrosService;
import com.ptech.gemp.service._CompanyService;
import com.ptech.gemp.service._DocumentoService;
import com.ptech.gemp.utils.Constantes;
import javax.sql.DataSource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/cliente"})
public class _CorreoRestController {
   @Resource(
      name = "parametrosService"
   )
   ParametrosService parametrosService;
   @Resource(
      name = "companyService"
   )
   _CompanyService companyService;
   @Resource(
      name = "documentoService"
   )
   _DocumentoService documentoService;
   @Resource(
      name = "dataSource"
   )
   private DataSource dataSource;
   @Resource(
      name = "mailService"
   )
   ApplicationMailer mailService;

   @Transactional(
      propagation = Propagation.REQUIRED,
      rollbackFor = {Exception.class}
   )
   @RequestMapping(
      value = {"/envioCPE"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper enviarEmail(@RequestBody _DocumentoCpe documento, HttpServletResponse response) throws IOException, Exception {
      byte[] file = null;
      ResponseWrapper res = new ResponseWrapper();

      try {
         _Parametros parametro = new _Parametros();
         new ArrayList();
         String email = "";
         String password = "";
         new _DocumentoCpe();
         Integer id_empresa = documento.getId_empresa();
         Integer id_documento = documento.getId_documento();
         String ruta = "";
         String extension = ".XML";
         String rutabase = "";
         String rutareportes = "";
         String rutafile = "";
         String reportedoc = "factura_electronica.jasper";
         String correo_destino = "100021716@ucientifica.edu.pe";
         String asunco_correo = documento.getAsunto();
         String nombredoc_xml = "";
         String nombrecdr_xml = "";
         documento = this.documentoService.retornaDocumentoId(documento);
         _DocumentoCpe doc = this.documentoService.retornaDocumentoCPEXML(documento);
         if (documento.getEstado() == Constantes.estaoDocumentoDeBaja) {
            String[] parts = documento.getFecha_baja().split("-");
            nombredoc_xml = doc.getCompany().getNro_documento_empresa() + "-" + "RA" + "-" + parts[0] + parts[1] + parts[2] + "-" + 1 + extension;
            nombrecdr_xml = "R-" + doc.getCompany().getNro_documento_empresa() + "-" + "RA" + "-" + parts[0] + parts[1] + parts[2] + "-" + 1 + extension;
         } else {
            nombredoc_xml = doc.getCompany().getNro_documento_empresa()
               + "-"
               + documento.getCod_tipo_documento()
               + "-"
               + documento.getSerie_comprobante()
               + "-"
               + documento.getNro_comprobante()
               + extension;
            nombrecdr_xml = "R-"
               + doc.getCompany().getNro_documento_empresa()
               + "-"
               + documento.getCod_tipo_documento()
               + "-"
               + documento.getSerie_comprobante()
               + "-"
               + documento.getNro_comprobante()
               + extension;
         }

         id_documento = documento.getId_documento();
         if (documento.getCod_tipo_documento().equals("01")) {
            rutafile = "FACTURA";
         }

         if (documento.getCod_tipo_documento().equals("03")) {
            rutafile = "BOLETA";
         }

         if (documento.getCod_tipo_documento().equals("07")) {
            rutafile = "NC";
         }

         if (documento.getCod_tipo_documento().equals("08")) {
            rutafile = "ND";
         }

         if (documento.getCod_tipo_documento().equals("09")) {
            rutafile = "GUIA";
         }

         if (documento.getCod_tipo_documento().equals("40")) {
            rutafile = "RTC";
         }

         if (documento.getCod_tipo_documento().equals("20")) {
            rutafile = "PCP";
         }

         parametro.setGrupo("INI");
         parametro.setId_empresa(id_empresa);
         List<_Parametros> lsPar = this.parametrosService.retornaObjParametrosPorGrupoe(parametro);
         if (lsPar != null && lsPar.size() > 0) {
            for (int i = 0; i < lsPar.size(); i++) {
               if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBAS")) {
                  rutabase = ((_Parametros)lsPar.get(i)).getValor();
               }

               if (((_Parametros)lsPar.get(i)).getCodigo().equals("DIRBASREP")) {
                  rutareportes = ((_Parametros)lsPar.get(i)).getValor();
               }
            }

            _Company emp = new _Company();
            emp.setId_empresa(id_empresa);
            emp = this.companyService.retornaEmpresaPorIdempresa(emp);
            JasperPrint print = null;
            Map<String, Object> parametor = new HashMap<>();
            String rutaImagen = rutabase + "\\" + emp.getNro_documento_empresa() + "\\logo1.PNG";
            parametor.put("iddocumento", id_documento);
            parametor.put("url", rutaImagen);
            parametor.put("SUBREPORT_DIR", rutareportes);
            response.setHeader("Content-Disposition", "inline; filename=file.pdf");
            response.setContentType("application/pdf");
            Connection cn = this.dataSource.getConnection();
            print = JasperFillManager.fillReport(new FileInputStream(new File(rutareportes + reportedoc)), parametor, cn);
            String dirprin = rutabase + "//" + emp.getNro_documento_empresa() + "//" + rutafile + "//";
            File freporte_documento = new File(dirprin + id_documento + ".pdf");
            JasperExportManager.exportReportToPdfFile(print, freporte_documento.getPath());
            String ruta_xml = rutabase + "//" + emp.getNro_documento_empresa() + "//" + rutafile + "//";
            File fdoc_xml = new File(ruta_xml + nombredoc_xml);
            File fcdr_xml = new File(ruta_xml + nombrecdr_xml);
            _Parametros par_correo = new _Parametros();
            par_correo.setCodigo("CORREOFACT");
            par_correo.setId_empresa(id_empresa);
            par_correo = this.parametrosService.retornaObjParametrosPorCosigoe(par_correo);
            if (par_correo != null) {
               email = par_correo.getValor();
               password = par_correo.getNombre();
            }

            int envio_correo = this.mailService.enviarMailCPE(correo_destino, asunco_correo, freporte_documento, fdoc_xml, fcdr_xml, email, password);
            if (envio_correo != 1) {
               res.setEstado(0);
               res.setMsg("Error enviando el correo");
               throw new Exception("Error enviando el correo");
            }

            res.setEstado(1);
            res.setMsg("Se envio el correo");
         }

         return res;
      } catch (SQLException var34) {
         System.out.println("" + var34.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/envioCPE",
            var34.getStackTrace()[0].getFileName()
               + " => "
               + var34.getStackTrace()[0].getMethodName()
               + " => "
               + var34.getClass()
               + " => message: "
               + var34.getMessage()
               + "=> linea nro: "
               + var34.getStackTrace()[0].getLineNumber(),
            documento
         );
      } catch (JRException var35) {
         System.out.println("" + var35.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/envioCPE",
            var35.getStackTrace()[0].getFileName()
               + " => "
               + var35.getStackTrace()[0].getMethodName()
               + " => "
               + var35.getClass()
               + " => message: "
               + var35.getMessage()
               + "=> linea nro: "
               + var35.getStackTrace()[0].getLineNumber(),
            documento
         );
      }
   }
}
