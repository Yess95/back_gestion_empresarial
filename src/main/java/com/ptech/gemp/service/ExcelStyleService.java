package com.ptech.gemp.service;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public interface ExcelStyleService {
   CellStyle cabecera_tabla_campos_numericos(XSSFWorkbook var1);

   CellStyle cabecera_tabla_campos_numericos_tot(XSSFWorkbook var1);

   CellStyle cabecera_tabla_cc(XSSFWorkbook var1);

   CellStyle cabecera_tabla_tot_cc(XSSFWorkbook var1);

   CellStyle tabla_campos_numericos(XSSFWorkbook var1);

   CellStyle tabla_cc_tot(XSSFWorkbook var1);

   CellStyle tabla_titulo(XSSFWorkbook var1);

   CellStyle tabla_campo_numerico_titulo(XSSFWorkbook var1);

   CellStyle titulo_cuenta_egreso_tpo3(XSSFWorkbook var1);

   CellStyle titulo_cuenta_egreso_tpo4(XSSFWorkbook var1);

   CellStyle titulo_cuenta_egreso_tpo5(XSSFWorkbook var1);

   CellStyle titulo_cuenta_egreso_tpo6(XSSFWorkbook var1);

   CellStyle titulo_cuenta_egreso_tpo7(XSSFWorkbook var1);

   CellStyle tabla_titulo_cc_padre(XSSFWorkbook var1);

   CellStyle tabla_titulo_meses(XSSFWorkbook var1);

   CellStyle tabla_titulo_marron(XSSFWorkbook var1);

   CellStyle cuerpo_tabla_campo(XSSFWorkbook var1);

   CellStyle cuerpo_tabla_campo_integer(XSSFWorkbook var1);

   CellStyle cabezera_tabla_distribucion_venta(XSSFWorkbook var1);

   CellStyle tabla_distribuvion_venta_padre(XSSFWorkbook var1);

   CellStyle tabla_distribuvion_venta_hijo(XSSFWorkbook var1);

   CellStyle tabla_distribuvion_venta_netas(XSSFWorkbook var1);

   CellStyle tabla_titulo_ER(XSSFWorkbook var1);

   CellStyle tabla_campos_numericos_ER(XSSFWorkbook var1);

   CellStyle tabla_campo_numerico_ccpadre(XSSFWorkbook var1);

   CellStyle tabla_subtitulo_color_yellow(XSSFWorkbook var1);

   CellStyle porcentaje_cc_padre(XSSFWorkbook var1);

   CellStyle porcentaje_cc_hijo(XSSFWorkbook var1);

   CellStyle porcentaje_sub_cab(XSSFWorkbook var1);

   CellStyle porcentaje_cab(XSSFWorkbook var1);

   CellStyle porcentaje_yellow(XSSFWorkbook var1);

   CellStyle periodo_ano_style(XSSFWorkbook var1);

   CellStyle titulo_flujo_mensual_style(XSSFWorkbook var1);

   CellStyle titulo_Estado_resultado_style(XSSFWorkbook var1);

   CellStyle periodo_ano_estado_resultado_style(XSSFWorkbook var1);

   CellStyle acumulado_ano_estado_resultado_style(XSSFWorkbook var1);
}
