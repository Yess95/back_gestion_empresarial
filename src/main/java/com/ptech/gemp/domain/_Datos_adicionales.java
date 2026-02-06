package com.ptech.gemp.domain;

import java.sql.Timestamp;

public class _Datos_adicionales {
   private Integer id_datos_adicionales;
   private Double inventario_inicio;
   private Double compra_mes;
   private Double inventario_fin;
   private Integer id_cuenta;
   private Double depreciacion;
   private Timestamp fecha_operacion;
   private Integer id_centro_costo;
   private String mes;
   private String ano;
   private Boolean existe = false;
   private Integer centro_costo_nivel;

   public Boolean getExiste() {
      return this.existe;
   }

   public void setExiste(Boolean existe) {
      this.existe = existe;
   }

   public Integer getCentro_costo_nivel() {
      return this.centro_costo_nivel;
   }

   public void setCentro_costo_nivel(Integer centro_costo_nivel) {
      this.centro_costo_nivel = centro_costo_nivel;
   }

   public Integer getId_datos_adicionales() {
      return this.id_datos_adicionales;
   }

   public void setId_datos_adicionales(Integer id_datos_adicionales) {
      this.id_datos_adicionales = id_datos_adicionales;
   }

   public Double getInventario_inicio() {
      return this.inventario_inicio;
   }

   public void setInventario_inicio(Double inventario_inicio) {
      this.inventario_inicio = inventario_inicio;
   }

   public Double getCompra_mes() {
      return this.compra_mes;
   }

   public void setCompra_mes(Double compra_mes) {
      this.compra_mes = compra_mes;
   }

   public Double getInventario_fin() {
      return this.inventario_fin;
   }

   public void setInventario_fin(Double inventario_fin) {
      this.inventario_fin = inventario_fin;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public Double getDepreciacion() {
      return this.depreciacion;
   }

   public void setDepreciacion(Double depreciacion) {
      this.depreciacion = depreciacion;
   }

   public Timestamp getFecha_operacion() {
      return this.fecha_operacion;
   }

   public void setFecha_operacion(Timestamp fecha_operacion) {
      this.fecha_operacion = fecha_operacion;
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
}
