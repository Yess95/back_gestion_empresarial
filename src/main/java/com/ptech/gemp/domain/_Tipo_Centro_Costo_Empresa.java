package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Tipo_Centro_Costo_Empresa {
   private Integer id_tipo_centro_costo_empresa;
   private Integer id_tipo_empresa;
   private _Tipo_Centro_Costo tipo_centro_costo;

   public Integer getId_tipo_centro_costo_empresa() {
      return this.id_tipo_centro_costo_empresa;
   }

   public void setId_tipo_centro_costo_empresa(Integer id_tipo_centro_costo_empresa) {
      this.id_tipo_centro_costo_empresa = id_tipo_centro_costo_empresa;
   }

   public Integer getId_tipo_empresa() {
      return this.id_tipo_empresa;
   }

   public void setId_tipo_empresa(Integer id_tipo_empresa) {
      this.id_tipo_empresa = id_tipo_empresa;
   }

   public _Tipo_Centro_Costo getTipo_centro_costo() {
      return this.tipo_centro_costo;
   }

   public void setTipo_centro_costo(_Tipo_Centro_Costo tipo_centro_costo) {
      this.tipo_centro_costo = tipo_centro_costo;
   }
}
