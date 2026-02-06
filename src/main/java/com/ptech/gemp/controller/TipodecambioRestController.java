package com.ptech.gemp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import com.ptech.gemp.domain.ResponseWrapper;
import com.ptech.gemp.domain.Tipodecambio;
import com.ptech.gemp.domain.__DocumentoGemp;
import com.ptech.gemp.exception.ExceptionResponse;
import com.ptech.gemp.utils.Constantes;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/tipocambio"})
public class TipodecambioRestController {
   @RequestMapping(
      value = {"/leersbstipocambio"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper leerTipoCambioSBS(@RequestBody @Validated Tipodecambio tipocambio, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      List objtList = new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();

      try {
         URL urla = new URL("http://www.sunat.gob.pe/cl-at-ittipcam/tcS01Alias");
         HttpURLConnection uc = (HttpURLConnection)urla.openConnection();
         uc.setRequestProperty("User-Agent", "");
         BufferedReader ins = new BufferedReader(new InputStreamReader(uc.getInputStream()));
         int f = 0;
         int g = 0;
         String read = "";
         String dia = "<td width='4%' align='center' class=\"H3\">";
         int encontro = 0;
         int diatc = 0;
         double compra = 0.0;
         double venta = 0.0;
         new Tipodecambio();
         List<Tipodecambio> lsTp = new ArrayList<>();

         String str;
         while ((str = ins.readLine()) != null) {
            if (f == 1) {
               diatc = Integer.parseInt(str.replace("<strong>", "").replace("</strong>", "").trim());
               f = 0;
               encontro = 1;
            }

            if (str.contains(dia)) {
               f++;
               encontro = 0;
            }

            if (encontro == 1) {
               g++;
            }

            if (g == 5) {
               compra = Double.parseDouble(str.trim());
            }

            if (g == 9) {
               Tipodecambio tp = new Tipodecambio();
               venta = Double.parseDouble(str.trim());
               encontro = 0;
               g = 0;
               tp.setPrecio(venta);
               tp.setCompra(compra);
               tp.setMonedaorigen(1);
               tp.setMonedadestino(2);
               tp.setDia(diatc);
               lsTp.add(tp);
               diatc = 0;
               compra = 0.0;
               venta = 0.0;
            }
         }

         Calendar fecha = Calendar.getInstance();
         int año = fecha.get(1);
         int mes = fecha.get(2) + 1;
         int diaact = fecha.get(5);
         new Date();

         for (int i = 0; i < lsTp.size(); i++) {
            if (lsTp.get(i).getDia() == diaact) {
               lsTp.get(i).setEstado(1);
            } else {
               lsTp.get(i).setEstado(2);
            }

            objtList.add(lsTp.get(i));
         }

         ins.close();
         obj.setAaData(objtList);
         return obj;
      } catch (Exception var31) {
         System.out.println(this.getClass().getSimpleName() + " leersbstipocambio. ERROR : " + var31.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/leersbstipocambio",
            var31.getStackTrace()[0].getFileName()
               + " => "
               + var31.getStackTrace()[0].getMethodName()
               + " => "
               + var31.getClass()
               + " => message: "
               + var31.getMessage()
               + "=> linea nro: "
               + var31.getStackTrace()[0].getLineNumber(),
            tipocambio
         );
      } finally {
         ;
      }
   }

   @RequestMapping(
      value = {"/retornaTipodeCambio"},
      method = {RequestMethod.POST}
   )
   public ResponseWrapper retornaTipodeCambio(@RequestBody @Validated __DocumentoGemp doc, HttpServletRequest request) throws Exception {
      HttpSession session = request.getSession();
      new ArrayList();
      ResponseWrapper obj = new ResponseWrapper();
      String tipodecambio = "";

      try {
         tipodecambio = this.obtenerTipoCambio(doc.getFecha_documento());
         if (tipodecambio != null) {
            obj.setMsg("Transacción ejecutada correctamente");
            obj.setEstado(Constantes.valTransaccionOk);
            obj.setTipodeCambio(tipodecambio);
         } else {
            obj.setMsg("Error no hay conexion con la SUNAT");
            obj.setEstado(Constantes.valTransaccionNoEncontro);
            obj.setTipodeCambio(tipodecambio);
         }

         return obj;
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " retornaTipodeCambio. ERROR : " + var8.getMessage());
         throw new ExceptionResponse(
            new Date(),
            this.getClass().getSimpleName() + "/retornaTipodeCambio",
            var8.getStackTrace()[0].getFileName()
               + " => "
               + var8.getStackTrace()[0].getMethodName()
               + " => "
               + var8.getClass()
               + " => message: "
               + var8.getMessage()
               + "=> linea nro: "
               + var8.getStackTrace()[0].getLineNumber(),
            doc
         );
      }
   }

   public String obtenerTipoCambio(Timestamp fechapago) throws IOException {
      new ArrayList();
      DateFormat formatoFecha_mes = new SimpleDateFormat("MM");
      DateFormat formatoFecha_año = new SimpleDateFormat("yyyy");
      Date fecha_pago_date = new Date(fechapago.getTime());
      String fechapago_mes = formatoFecha_mes.format(fecha_pago_date);
      String fechapago_año = formatoFecha_año.format(fecha_pago_date);
      URL urla = new URL("http://www.sunat.gob.pe/cl-at-ittipcam/tcS01Alias?mes=" + fechapago_mes + "&anho=" + fechapago_año);
      HttpURLConnection uc = (HttpURLConnection)urla.openConnection();
      uc.setRequestProperty("User-Agent", "");
      BufferedReader ins = new BufferedReader(new InputStreamReader(uc.getInputStream()));
      int f = 0;
      int g = 0;
      String read = "";
      String dia2 = "<td width='4%' align='center' class=\"H3\">";
      int encontro = 0;
      int diatc = 0;
      double compra = 0.0;
      double venta = 0.0;
      new Tipodecambio();
      List<Tipodecambio> lsTp = new ArrayList<>();

      String str;
      while ((str = ins.readLine()) != null) {
         if (f == 1) {
            diatc = Integer.parseInt(str.replace("<strong>", "").replace("</strong>", "").trim());
            f = 0;
            encontro = 1;
         }

         if (str.contains(dia2)) {
            f++;
            encontro = 0;
         }

         if (encontro == 1) {
            g++;
         }

         if (g == 5) {
            compra = Double.parseDouble(str.trim());
         }

         if (g == 9) {
            Tipodecambio tp = new Tipodecambio();
            venta = Double.parseDouble(str.trim());
            encontro = 0;
            g = 0;
            tp.setPrecio(venta);
            tp.setCompra(compra);
            tp.setMonedaorigen(1);
            tp.setMonedadestino(2);
            tp.setDia(diatc);
            lsTp.add(tp);
            diatc = 0;
            compra = 0.0;
            venta = 0.0;
         }
      }

      Double tipo_cambio = 0.0;
      Calendar fecha = Calendar.getInstance();
      fecha.setTimeInMillis(fechapago.getTime());
      int diaact = fecha.get(5);
      new Date();
      Integer index = null;

      try {
         for (int j = 0; j < lsTp.size(); j++) {
            if (lsTp.get(j).getDia() == diaact) {
               lsTp.get(j).setEstado(1);
               index = j;
               break;
            }

            if (lsTp.get(j).getDia() >= diaact) {
               break;
            }

            lsTp.get(j).setEstado(3);
            index = j;
         }

         if (index != null) {
            tipo_cambio = lsTp.get(index).getPrecio();
         } else {
            tipo_cambio = lsTp.get(lsTp.size() - 1).getPrecio();
         }

         ins.close();
      } catch (Exception var33) {
         var33.getMessage();
      } finally {
         return Double.toString(tipo_cambio);
      }
   }
}
