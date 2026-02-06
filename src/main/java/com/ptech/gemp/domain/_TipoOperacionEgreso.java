package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _TipoOperacionEgreso {
   public Integer id_tipo_operac_egreso;
   public String desc_tipo_operac;
   public Integer id_empresa;

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public Integer getId_tipo_operac_egreso() {
      return this.id_tipo_operac_egreso;
   }

   public void setId_tipo_operac_egreso(Integer id_tipo_operac_egreso) {
      this.id_tipo_operac_egreso = id_tipo_operac_egreso;
   }

   public String getDesc_tipo_operac() {
      return this.desc_tipo_operac;
   }

   public void setDesc_tipo_operac(String desc_tipo_operac) {
      this.desc_tipo_operac = desc_tipo_operac;
   }
}
