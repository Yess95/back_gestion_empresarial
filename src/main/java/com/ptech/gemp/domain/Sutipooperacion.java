package com.ptech.gemp.domain;

public class Sutipooperacion {
   private Integer id_sutipooperacion;
   private String codigosunat;
   private String descripcion;
   private Integer estado;

   public Integer getId_sutipooperacion() {
      return this.id_sutipooperacion;
   }

   public void setId_sutipooperacion(Integer id_sutipooperacion) {
      this.id_sutipooperacion = id_sutipooperacion;
   }

   public String getCodigosunat() {
      return this.codigosunat;
   }

   public void setCodigosunat(String codigosunat) {
      this.codigosunat = codigosunat;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }
}
