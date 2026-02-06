package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class _Tipo_Empresa {
   private Integer id_tipo_empresa;
   private String descripcion;
   private char cod_tipo_empresa;
   private List<_Tipo_Centro_Costo_Empresa> tipo_centro_costo_empresa;

   public Integer getId_tipo_empresa() {
      return this.id_tipo_empresa;
   }

   public void setId_tipo_empresa(Integer id_tipo_empresa) {
      this.id_tipo_empresa = id_tipo_empresa;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public char getCod_tipo_empresa() {
      return this.cod_tipo_empresa;
   }

   public void setCod_tipo_empresa(char cod_tipo_empresa) {
      this.cod_tipo_empresa = cod_tipo_empresa;
   }

   public List<_Tipo_Centro_Costo_Empresa> getTipo_centro_costo_empresa() {
      return this.tipo_centro_costo_empresa;
   }

   public void setTipo_centro_costo_empresa(List<_Tipo_Centro_Costo_Empresa> tipo_centro_costo_empresa) {
      this.tipo_centro_costo_empresa = tipo_centro_costo_empresa;
   }
}
