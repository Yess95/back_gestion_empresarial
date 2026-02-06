package com.ptech.gemp.domain;

public class Sutipodocumento {
   private Integer idsutipodocumento;
   private String codigosunat;
   private String descripcion;
   private String longmax;
   private Integer estado;

   public Integer getIdsutipodocumento() {
      return this.idsutipodocumento;
   }

   public void setIdsutipodocumento(Integer idsutipodocumento) {
      this.idsutipodocumento = idsutipodocumento;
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

   public String getLongmax() {
      return this.longmax;
   }

   public void setLongmax(String longmax) {
      this.longmax = longmax;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }
}
