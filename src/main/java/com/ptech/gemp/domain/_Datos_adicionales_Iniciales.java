package com.ptech.gemp.domain;

public class _Datos_adicionales_Iniciales {
   private Integer id_datos_adicionales_iniciales;
   private Integer id_cuenta;
   private Integer id_centro_costo;
   private String mes;
   private String ano;
   private Double inventario_inicio;

   public Integer getId_datos_adicionales_iniciales() {
      return this.id_datos_adicionales_iniciales;
   }

   public void setId_datos_adicionales_iniciales(Integer id_datos_adicionales_iniciales) {
      this.id_datos_adicionales_iniciales = id_datos_adicionales_iniciales;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public String getMes() {
      return this.mes;
   }

   public void setMes(String mes) {
      this.mes = mes;
   }

   public String getAno() {
      return this.ano;
   }

   public void setAno(String ano) {
      this.ano = ano;
   }

   public Double getInventario_inicio() {
      return this.inventario_inicio;
   }

   public void setInventario_inicio(Double inventario_inicio) {
      this.inventario_inicio = inventario_inicio;
   }
}
