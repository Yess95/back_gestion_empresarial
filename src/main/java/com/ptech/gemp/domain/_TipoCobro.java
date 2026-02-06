package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _TipoCobro {
   public Integer id_tipo_cobro;
   public String descripcion;
   public Integer id_empresa;

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public Integer getId_tipo_cobro() {
      return this.id_tipo_cobro;
   }

   public void setId_tipo_cobro(Integer id_tipo_cobro) {
      this.id_tipo_cobro = id_tipo_cobro;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }
}
