package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _TipoOperacionIngreso {
   public Integer id_tipo_operac_ingreso;
   public String desc_tipo_operac;
   public Integer id_empresa;

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public Integer getId_tipo_operac_ingreso() {
      return this.id_tipo_operac_ingreso;
   }

   public void setId_tipo_operac_ingreso(Integer id_tipo_operac_ingreso) {
      this.id_tipo_operac_ingreso = id_tipo_operac_ingreso;
   }

   public String getDesc_tipo_operac() {
      return this.desc_tipo_operac;
   }

   public void setDesc_tipo_operac(String desc_tipo_operac) {
      this.desc_tipo_operac = desc_tipo_operac;
   }
}
