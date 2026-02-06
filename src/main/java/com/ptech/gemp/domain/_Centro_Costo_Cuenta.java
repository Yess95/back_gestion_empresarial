package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Centro_Costo_Cuenta {
   private Integer id_centro_costo_cuentas;
   private Integer id_centro_costo;
   private Integer id_cuenta;
   private String reporte1;
   private String tipo_comportamiento_reporte1;
   private String reporte2;
   private String tipo_comportamiento_reporte2;
   private Integer id_empresa;
   private Integer niveles;
   private String descripcion_cuenta;
   private _Cuenta cuenta;
   private String cod_tipo_cuenta;

   public String getCod_tipo_cuenta() {
      return this.cod_tipo_cuenta;
   }

   public void setCod_tipo_cuenta(String cod_tipo_cuenta) {
      this.cod_tipo_cuenta = cod_tipo_cuenta;
   }

   public String getDescripcion_cuenta() {
      return this.descripcion_cuenta;
   }

   public void setDescripcion_cuenta(String descripcion_cuenta) {
      this.descripcion_cuenta = descripcion_cuenta;
   }

   public _Cuenta getCuenta() {
      return this.cuenta;
   }

   public void setCuenta(_Cuenta cuenta) {
      this.cuenta = cuenta;
   }

   public Integer getNiveles() {
      return this.niveles;
   }

   public void setNiveles(Integer niveles) {
      this.niveles = niveles;
   }

   public Integer getId_centro_costo_cuentas() {
      return this.id_centro_costo_cuentas;
   }

   public void setId_centro_costo_cuentas(Integer id_centro_costo_cuentas) {
      this.id_centro_costo_cuentas = id_centro_costo_cuentas;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public String getReporte1() {
      return this.reporte1;
   }

   public void setReporte1(String reporte1) {
      this.reporte1 = reporte1;
   }

   public String getTipo_comportamiento_reporte1() {
      return this.tipo_comportamiento_reporte1;
   }

   public void setTipo_comportamiento_reporte1(String tipo_comportamiento_reporte1) {
      this.tipo_comportamiento_reporte1 = tipo_comportamiento_reporte1;
   }

   public String getReporte2() {
      return this.reporte2;
   }

   public void setReporte2(String reporte2) {
      this.reporte2 = reporte2;
   }

   public String getTipo_comportamiento_reporte2() {
      return this.tipo_comportamiento_reporte2;
   }

   public void setTipo_comportamiento_reporte2(String tipo_comportamiento_reporte2) {
      this.tipo_comportamiento_reporte2 = tipo_comportamiento_reporte2;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }
}
