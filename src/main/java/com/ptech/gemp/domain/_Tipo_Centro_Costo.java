package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Tipo_Centro_Costo {
   private Integer id_tipo_centro_costo;
   private String codigo;
   private String descripcion;
   private Boolean cuenta_egreso;
   private Boolean cuenta_ingreso;
   private Boolean cuenta_consumo;

   public Boolean getCuenta_consumo() {
      return this.cuenta_consumo;
   }

   public void setCuenta_consumo(Boolean cuenta_consumo) {
      this.cuenta_consumo = cuenta_consumo;
   }

   public Boolean getCuenta_egreso() {
      return this.cuenta_egreso;
   }

   public void setCuenta_egreso(Boolean cuenta_egreso) {
      this.cuenta_egreso = cuenta_egreso;
   }

   public Boolean getCuenta_ingreso() {
      return this.cuenta_ingreso;
   }

   public void setCuenta_ingreso(Boolean cuenta_ingreso) {
      this.cuenta_ingreso = cuenta_ingreso;
   }

   public Integer getId_tipo_centro_costo() {
      return this.id_tipo_centro_costo;
   }

   public void setId_tipo_centro_costo(Integer id_tipo_centro_costo) {
      this.id_tipo_centro_costo = id_tipo_centro_costo;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }
}
