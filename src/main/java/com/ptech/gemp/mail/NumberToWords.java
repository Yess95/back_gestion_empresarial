package com.ptech.gemp.mail;

import java.text.DecimalFormat;

public class NumberToWords {
   private static final String[] tens = new String[]{"", " ten", " twenty", " thirty", " forty", " fifty", " sixty", " seventy", " eighty", " ninety"};
   private static final String[] numbers = new String[]{
      "",
      " one",
      " two",
      " three",
      " four",
      " five",
      " six",
      " seven",
      " eight",
      " nine",
      " ten",
      " eleven",
      " twelve",
      " thirteen",
      " fourteen",
      " fifteen",
      " sixteen",
      " seventeen",
      " eighteen",
      " nineteen"
   };

   private static String convertNumberLessThanOneThousand(int number) {
      String rest;
      if (number % 100 < 20) {
         rest = numbers[number % 100];
         number /= 100;
      } else {
         rest = numbers[number % 10];
         number /= 10;
         rest = tens[number % 10] + rest;
         number /= 10;
      }

      return number == 0 ? rest : numbers[number] + " hundred" + rest;
   }

   public static String convertNumber(long number) {
      if (number == 0L) {
         return "zero";
      } else {
         String snumber = Long.toString(number);
         String zeroMask = "000000000000";
         DecimalFormat df = new DecimalFormat(zeroMask);
         snumber = df.format(number);
         int billions = Integer.parseInt(snumber.substring(0, 3));
         int millions = Integer.parseInt(snumber.substring(3, 6));
         int hundredThousands = Integer.parseInt(snumber.substring(6, 9));
         int thousands = Integer.parseInt(snumber.substring(9, 12));
         String billionsString;
         switch (billions) {
            case 0:
               billionsString = "";
               break;
            case 1:
               billionsString = convertNumberLessThanOneThousand(billions) + " billion ";
               break;
            default:
               billionsString = convertNumberLessThanOneThousand(billions) + " billion ";
         }

         String millionsString;
         switch (millions) {
            case 0:
               millionsString = "";
               break;
            case 1:
               millionsString = convertNumberLessThanOneThousand(millions) + " million ";
               break;
            default:
               millionsString = convertNumberLessThanOneThousand(millions) + " million ";
         }

         String result = billionsString + millionsString;
         String hundredThousandsString;
         switch (hundredThousands) {
            case 0:
               hundredThousandsString = "";
               break;
            case 1:
               hundredThousandsString = "one thousand ";
               break;
            default:
               hundredThousandsString = convertNumberLessThanOneThousand(hundredThousands) + " thousand ";
         }

         result = result + hundredThousandsString;
         String thousandString = convertNumberLessThanOneThousand(thousands);
         result = result + thousandString;
         return result.replaceAll("^\\s+", "").replaceAll("\\b\\s{2,}\\b", " ");
      }
   }
}
