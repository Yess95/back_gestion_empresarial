package com.ptech.gemp.domain;

public class ClienteRuc {
   private boolean success;
   private String error;
   private String nombre_o_razon_social;
   private String estado_del_contribuyente;
   private String direccion;
   private String departamento;
   private String provincia;
   private String distrito;
   private String condicion_de_domicilio;

   public boolean isSuccess() {
      return this.success;
   }

   public void setSuccess(boolean success) {
      this.success = success;
   }

   public String getError() {
      return this.error;
   }

   public void setError(String error) {
      this.error = error;
   }

   public String getNombre_o_razon_social() {
      return this.nombre_o_razon_social;
   }

   public void setNombre_o_razon_social(String nombre_o_razon_social) {
      this.nombre_o_razon_social = nombre_o_razon_social;
   }

   public String getEstado_del_contribuyente() {
      return this.estado_del_contribuyente;
   }

   public void setEstado_del_contribuyente(String estado_del_contribuyente) {
      this.estado_del_contribuyente = estado_del_contribuyente;
   }

   public String getDireccion() {
      return this.direccion;
   }

   public void setDireccion(String direccion) {
      this.direccion = direccion;
   }

   public String getDepartamento() {
      return this.departamento;
   }

   public void setDepartamento(String departamento) {
      this.departamento = departamento;
   }

   public String getProvincia() {
      return this.provincia;
   }

   public void setProvincia(String provincia) {
      this.provincia = provincia;
   }

   public String getDistrito() {
      return this.distrito;
   }

   public void setDistrito(String distrito) {
      this.distrito = distrito;
   }

   public String getCondicion_de_domicilio() {
      return this.condicion_de_domicilio;
   }

   public void setCondicion_de_domicilio(String condicion_de_domicilio) {
      this.condicion_de_domicilio = condicion_de_domicilio;
   }
}
