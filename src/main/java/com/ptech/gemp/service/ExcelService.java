package com.ptech.gemp.service;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Company;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.domain._Egreso;
import com.ptech.gemp.domain._Ingreso;

public interface ExcelService {
   XSSFWorkbook armarExcelFlujoMensual(FileInputStream var1, List<List> var2, String var3, _Company var4) throws Exception;

   XSSFWorkbook armarExcelFlujoSemanal(FileInputStream var1, List<List> var2, String var3, _Company var4) throws Exception;

   XSSFWorkbook armarExcelEstadoResultadoResumen(FileInputStream var1, List<List<_Centro_Costo>> var2, List<List<_Cuenta>> var3, String var4, _Company var5) throws Exception;

   XSSFWorkbook armarExcelEstadoResultado(FileInputStream var1, List<List<_Centro_Costo>> var2, String var3, _Company var4) throws Exception;

   XSSFWorkbook armarExcelEstadoResultadoEServicios(FileInputStream var1, List<List<_Centro_Costo>> var2, List<List<_Cuenta>> var3, String var4, _Company var5) throws Exception;

   XSSFWorkbook armarExcelCuentasPagar(FileInputStream var1, List<_Egreso> var2, _Company var3) throws IOException;

   XSSFWorkbook armarExcelCuentasCobrar(FileInputStream var1, List<_Ingreso> var2, _Company var3) throws IOException;

   XSSFWorkbook armarExcelDistribucionVenta(FileInputStream var1, _Company var2, String var3, List<_Centro_Costo> var4) throws IOException;

   XSSFWorkbook armarExcelEstadoResultadoResumenEServicios(
      FileInputStream var1, List<List<_Centro_Costo>> var2, List<List<_Cuenta>> var3, String var4, _Company var5
   ) throws Exception;
}
