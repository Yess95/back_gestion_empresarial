package com.ptech.gemp.threads;

import java.util.List;
import com.ptech.gemp.domain._Centro_Costo;
import com.ptech.gemp.domain._Cuenta;
import com.ptech.gemp.service._Centro_CostoService;
import org.springframework.beans.factory.annotation.Autowired;

public class ExcelSemanalThread implements Runnable {
   @Autowired
   _Centro_CostoService centroCostoService;
   private String tipo_flujo_excel;
   private List<_Centro_Costo> ls_cc_ingresos_operativos;
   private List<_Centro_Costo> ls_cc_egresos_operativos;
   private List<_Centro_Costo> ls_cc_flujo_de_inversion;
   private List<_Centro_Costo> ls_cc_ingresos_financieros;
   private List<_Centro_Costo> ls_cc_egresos_financiero;
   private _Centro_Costo centro_costo;
   private _Cuenta cuenta;

   @Override
   public void run() {
   }

   public String getTipo_flujo_excel() {
      return this.tipo_flujo_excel;
   }

   public void setTipo_flujo_excel(String tipo_flujo_excel) {
      this.tipo_flujo_excel = tipo_flujo_excel;
   }

   public _Centro_CostoService getCentroCostoService() {
      return this.centroCostoService;
   }

   public void setCentroCostoService(_Centro_CostoService centroCostoService) {
      this.centroCostoService = centroCostoService;
   }

   public List<_Centro_Costo> getLs_cc_ingresos_operativos() {
      return this.ls_cc_ingresos_operativos;
   }

   public void setLs_cc_ingresos_operativos(List<_Centro_Costo> ls_cc_ingresos_operativos) {
      this.ls_cc_ingresos_operativos = ls_cc_ingresos_operativos;
   }

   public List<_Centro_Costo> getLs_cc_egresos_operativos() {
      return this.ls_cc_egresos_operativos;
   }

   public void setLs_cc_egresos_operativos(List<_Centro_Costo> ls_cc_egresos_operativos) {
      this.ls_cc_egresos_operativos = ls_cc_egresos_operativos;
   }

   public List<_Centro_Costo> getLs_cc_flujo_de_inversion() {
      return this.ls_cc_flujo_de_inversion;
   }

   public void setLs_cc_flujo_de_inversion(List<_Centro_Costo> ls_cc_flujo_de_inversion) {
      this.ls_cc_flujo_de_inversion = ls_cc_flujo_de_inversion;
   }

   public List<_Centro_Costo> getLs_cc_ingresos_financieros() {
      return this.ls_cc_ingresos_financieros;
   }

   public void setLs_cc_ingresos_financieros(List<_Centro_Costo> ls_cc_ingresos_financieros) {
      this.ls_cc_ingresos_financieros = ls_cc_ingresos_financieros;
   }

   public List<_Centro_Costo> getLs_cc_egresos_financiero() {
      return this.ls_cc_egresos_financiero;
   }

   public void setLs_cc_egresos_financiero(List<_Centro_Costo> ls_cc_egresos_financiero) {
      this.ls_cc_egresos_financiero = ls_cc_egresos_financiero;
   }

   public _Centro_Costo getCentro_costo() {
      return this.centro_costo;
   }

   public void setCentro_costo(_Centro_Costo centro_costo) {
      this.centro_costo = centro_costo;
   }

   public _Cuenta getCuenta() {
      return this.cuenta;
   }

   public void setCuenta(_Cuenta cuenta) {
      this.cuenta = cuenta;
   }
}
