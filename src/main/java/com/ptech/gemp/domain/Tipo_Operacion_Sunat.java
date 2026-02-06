package com.ptech.gemp.domain;

public class Tipo_Operacion_Sunat {
   private Integer id_tipo_operacion_sunat;
   private String descripcion;
   private String codigo;

   public Integer getId_tipo_operacion_sunat() {
      return this.id_tipo_operacion_sunat;
   }

   public void setId_tipo_operacion_sunat(Integer id_tipo_operacion_sunat) {
      this.id_tipo_operacion_sunat = id_tipo_operacion_sunat;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }
}
