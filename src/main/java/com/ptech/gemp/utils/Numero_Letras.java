package com.ptech.gemp.utils;

import java.util.regex.Pattern;

public class Numero_Letras {
   private final String[] UNIDADES = new String[]{"", "un ", "dos ", "tres ", "cuatro ", "cinco ", "seis ", "siete ", "ocho ", "nueve "};
   private final String[] DECENAS = new String[]{
      "diez ",
      "once ",
      "doce ",
      "trece ",
      "catorce ",
      "quince ",
      "dieciseis ",
      "diecisiete ",
      "dieciocho ",
      "diecinueve",
      "veinte ",
      "treinta ",
      "cuarenta ",
      "cincuenta ",
      "sesenta ",
      "setenta ",
      "ochenta ",
      "noventa "
   };
   private final String[] CENTENAS = new String[]{
      "", "ciento ", "doscientos ", "trecientos ", "cuatrocientos ", "quinientos ", "seiscientos ", "setecientos ", "ochocientos ", "novecientos "
   };

   public String Convertir(String numero, boolean mayusculas) {
      String literal = "";
      numero = numero.replace(".", ",");
      if (numero.indexOf(",") == -1) {
         numero = numero + ",00";
      }

      if (Pattern.matches("\\d{1,9},\\d{1,2}", numero)) {
         String[] Num = numero.split(",");
         String parte_decimal = "y " + Num[1] + "/100 Soles";
         if (Integer.parseInt(Num[0]) == 0) {
            literal = "cero ";
         } else if (Integer.parseInt(Num[0]) > 999999) {
            literal = this.getMillones(Num[0]);
         } else if (Integer.parseInt(Num[0]) > 999) {
            literal = this.getMiles(Num[0]);
         } else if (Integer.parseInt(Num[0]) > 99) {
            literal = this.getCentenas(Num[0]);
         } else if (Integer.parseInt(Num[0]) > 9) {
            literal = this.getDecenas(Num[0]);
         } else {
            literal = this.getUnidades(Num[0]);
         }

         return mayusculas ? (literal + parte_decimal).toUpperCase() : literal + parte_decimal;
      } else {
         literal = null;
         return null;
      }
   }

   private String getUnidades(String numero) {
      String num = numero.substring(numero.length() - 1);
      return this.UNIDADES[Integer.parseInt(num)];
   }

   private String getDecenas(String num) {
      int n = Integer.parseInt(num);
      if (n < 10) {
         return this.getUnidades(num);
      } else if (n > 19) {
         String u = this.getUnidades(num);
         return u.equals("") ? this.DECENAS[Integer.parseInt(num.substring(0, 1)) + 8] : this.DECENAS[Integer.parseInt(num.substring(0, 1)) + 8] + "y " + u;
      } else {
         return this.DECENAS[n - 10];
      }
   }

   private String getCentenas(String num) {
      if (Integer.parseInt(num) > 99) {
         return Integer.parseInt(num) == 100 ? " cien " : this.CENTENAS[Integer.parseInt(num.substring(0, 1))] + this.getDecenas(num.substring(1));
      } else {
         return this.getDecenas(Integer.parseInt(num) + "");
      }
   }

   private String getMiles(String numero) {
      String c = numero.substring(numero.length() - 3);
      String m = numero.substring(0, numero.length() - 3);
      String n = "";
      if (Integer.parseInt(m) > 0) {
         n = this.getCentenas(m);
         return n + "mil " + this.getCentenas(c);
      } else {
         return "" + this.getCentenas(c);
      }
   }

   private String getMillones(String numero) {
      String miles = numero.substring(numero.length() - 6);
      String millon = numero.substring(0, numero.length() - 6);
      String n = "";
      if (millon.length() > 1) {
         n = this.getCentenas(millon) + "millones ";
      } else {
         n = this.getUnidades(millon) + "millon ";
      }

      return n + this.getMiles(miles);
   }
}
