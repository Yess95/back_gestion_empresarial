package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Perfiles extends Pagination {
   private Integer id_perfiles;
   private String nombres;
   private Integer estado;
   private String accion;

   public Integer getId_perfiles() {
      return this.id_perfiles;
   }

   public void setId_perfiles(Integer id_perfiles) {
      this.id_perfiles = id_perfiles;
   }

   public void setNombres(String nombres) {
      this.nombres = nombres;
   }

   public String getNombres() {
      return this.nombres;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }
}
