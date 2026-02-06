package com.ptech.gemp.domain;

public class _TipoCuenta {
   private Integer id_tipo_cuenta;
   private String cod_tipo_cuenta;
   private String descripcion;

   public Integer getId_tipo_cuenta() {
      return this.id_tipo_cuenta;
   }

   public void setId_tipo_cuenta(Integer id_tipo_cuenta) {
      this.id_tipo_cuenta = id_tipo_cuenta;
   }

   public String getCod_tipo_cuenta() {
      return this.cod_tipo_cuenta;
   }

   public void setCod_tipo_cuenta(String cod_tipo_cuenta) {
      this.cod_tipo_cuenta = cod_tipo_cuenta;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }
}
