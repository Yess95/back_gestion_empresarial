package com.ptech.gemp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.Principal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.servlet.http.HttpServletRequest;

public class Funciones {
   public Timestamp retornaTimestampFromDate(Date d) {
      new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
      return new Timestamp(d.getTime());
   }

   public String retornaIp() throws IOException, URISyntaxException {
      String ip = "";

      try {
         URL whatismyip = new URI("http://checkip.amazonaws.com").toURL();
         BufferedReader in = new BufferedReader(new InputStreamReader(whatismyip.openStream()));
         ip = in.readLine();
         in.close();
         return ip;
      } catch (MalformedURLException var7) {
         Logger.getLogger(Funciones.class.getName()).log(Level.SEVERE, null, var7);
         return ip;
      } finally {
         ;
      }
   }

   public String sacaid(HttpServletRequest request) {
      Principal principal = request.getUserPrincipal();
      return principal.getName();
   }

   public String codigoGenerado(int numero, String abrev, int longi) {
      String cod = "0";
      int tamanoAb = abrev.length();
      String codStr = String.valueOf(numero);
      int lengCodStr = codStr.length();

      for (int i = 1; i < longi - lengCodStr; i++) {
         cod = "0" + cod;
      }

      return abrev + cod + numero;
   }

   public String excluirLetrasSerieStr(String cod) {
      String sinletras = "";

      for (int i = 0; i < cod.length(); i++) {
         char el = cod.charAt(i);
         if (Character.isDigit(el)) {
            sinletras = sinletras + el;
         }
      }

      return sinletras;
   }

   public Timestamp sumarDiasAFecha(Date fecha, int dias) {
      Timestamp timestamp = new Timestamp(fecha.getTime());
      if (dias == 0) {
         return timestamp;
      } else {
         Calendar calendar = Calendar.getInstance();
         calendar.setTime(timestamp);
         calendar.add(6, dias);
         return new Timestamp(calendar.getTimeInMillis());
      }
   }

   public Timestamp retornaCalendarFromString(String val) throws ParseException {
      SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
      Date date = formatter.parse(val);
      return new Timestamp(date.getTime());
   }

   public Timestamp retornaCalendarFromStringLArge(String val) throws ParseException {
      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
      Date date = formatter.parse(val);
      return new Timestamp(date.getTime());
   }

   public Timestamp retornaCalendarParaFiltros(String val, int ac) throws ParseException {
      SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
      Date date = formatter.parse(val);
      Calendar cl = Calendar.getInstance();
      cl.setTime(date);
      if (ac == 1) {
         cl.add(10, 0);
         cl.add(12, 0);
         cl.add(13, 0);
         Timestamp timestamp = new Timestamp(cl.getTimeInMillis());
         return timestamp;
      } else if (ac == 2) {
         cl.add(10, 23);
         cl.add(12, 59);
         cl.add(13, 59);
         return new Timestamp(cl.getTimeInMillis());
      } else {
         return null;
      }
   }

   public Timestamp sumaDiasTimestam(Timestamp fecha, int ac) throws ParseException {
      new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
      Calendar cl = Calendar.getInstance();
      cl.setTimeInMillis(fecha.getTime());
      cl.add(5, ac);
      return new Timestamp(cl.getTimeInMillis());
   }

   public Date retornaDateFromString(String val) throws ParseException {
      SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
      return formatter.parse(val);
   }

   public Date retornaDateSinhoras(Date fecha, int t) {
      Calendar cl1 = Calendar.getInstance();
      cl1.setTime(fecha);
      SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
      if (t == 1) {
         cl1.add(10, 0);
         cl1.add(12, 0);
         cl1.add(13, 0);
      }

      if (t == 2) {
         cl1.add(10, 23);
         cl1.add(12, 59);
         cl1.add(13, 59);
      }

      String strdate = null;
      strdate = sdf.format(cl1.getTime());
      return cl1.getTime();
   }

   public Date retornaDateCompleto(Date fecha, int t) {
      Calendar cl1 = Calendar.getInstance();
      cl1.setTime(fecha);
      SimpleDateFormat sdf = new SimpleDateFormat("MM-dd-yyyy HH:mm:ss");
      if (t == 1) {
         cl1.add(10, 0);
         cl1.add(12, 0);
         cl1.add(13, 0);
      }

      if (t == 2) {
         cl1.add(10, 23);
         cl1.add(12, 59);
         cl1.add(13, 59);
      }

      String strdate = null;
      strdate = sdf.format(cl1.getTime());
      return cl1.getTime();
   }

   public String getCadenaAlfanumAleatoria(int longitud) {
      String cadenaAleatoria = "";
      long milis = new GregorianCalendar().getTimeInMillis();
      Random r = new Random(milis);
      int i = 0;

      while (i < longitud) {
         char c = (char)r.nextInt(255);
         if (c >= '0' && c <= '9' || c >= 'A' && c <= 'Z') {
            cadenaAleatoria = cadenaAleatoria + c;
            i++;
         }
      }

      return cadenaAleatoria;
   }

   public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
      long diffInMillies = date2.getTime() - date1.getTime();
      return timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS);
   }

   public Date retornaDate() {
      return new Date();
   }

   public int compareTimesTamp(Timestamp t1, Timestamp t2) {
      long l1 = t1.getTime();
      long l2 = t2.getTime();
      if (l2 > l1) {
         return 1;
      } else {
         return l1 > l2 ? -1 : 0;
      }
   }

   public Long diferenciaFechasSegundos(Calendar cinicio) {
      Calendar fechaact = Calendar.getInstance();
      long milis1 = fechaact.getTimeInMillis();
      long milis2 = cinicio.getTimeInMillis();
      long diff = milis2 - milis1;
      long diffSegundos = Math.abs(diff / 1000L);
      long diffMinutos = Math.abs(diff / 60000L);
      long restominutos = diffMinutos % 60L;
      long diffHoras = diff / 3600000L;
      long diffdias = Math.abs(diff / 86400000L);
      String devolver = String.valueOf(diffHoras + "H " + restominutos + "m ");
      return diffSegundos;
   }

   public Timestamp retornaTimeStamp() {
      Calendar cal = Calendar.getInstance();
      return new Timestamp(cal.getTimeInMillis());
   }

   public Timestamp retornaTimeStampAgregado(Timestamp t, Integer cant) {
      Calendar cal = Calendar.getInstance();
      cal.setTimeInMillis(t.getTime());
      cal.add(5, cant);
      return new Timestamp(cal.getTime().getTime());
   }

   public static String diferenciaFechas(Calendar cinicio) {
      Calendar fechaact = Calendar.getInstance();
      long milis1 = cinicio.getTimeInMillis();
      long milis2 = fechaact.getTimeInMillis();
      long diff = milis2 - milis1;
      long diffSegundos = Math.abs(diff / 1000L);
      long diffMinutos = Math.abs(diff / 60000L);
      long restominutos = diffMinutos % 60L;
      long diffHoras = diff / 3600000L;
      long diffdias = Math.abs(diff / 86400000L);
      return String.valueOf(diffHoras + "H " + restominutos + "m ");
   }

   public String retornaTimeStamp(String fechaemisionString) {
      throw new UnsupportedOperationException("Not supported yet.");
   }

   public static double redondearDecimales(double valorInicial, int numeroDecimales) {
      double parteEntera = Math.floor(valorInicial);
      double resultado = (valorInicial - parteEntera) * Math.pow(10.0, (double)numeroDecimales);
      resultado = (double)Math.round(resultado);
      return resultado / Math.pow(10.0, (double)numeroDecimales) + parteEntera;
   }
}
