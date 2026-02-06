package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Cobro {
   public Integer id_cobro;
   public String descripcion;

   public Integer getId_cobro() {
      return this.id_cobro;
   }

   public void setId_cobro(Integer id_cobro) {
      this.id_cobro = id_cobro;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }
}
