package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Porcentaje_Venta extends Pagination {
   private Integer id_porcentaje_venta;
   private Integer id_centro_costo;
   private Integer niveles;
   private Double porcentaje;

   public Integer getId_porcentaje_venta() {
      return this.id_porcentaje_venta;
   }

   public void setId_porcentaje_venta(Integer id_porcentaje_venta) {
      this.id_porcentaje_venta = id_porcentaje_venta;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public Integer getNiveles() {
      return this.niveles;
   }

   public void setNiveles(Integer niveles) {
      this.niveles = niveles;
   }

   public Double getPorcentaje() {
      return this.porcentaje;
   }

   public void setPorcentaje(Double porcentaje) {
      this.porcentaje = porcentaje;
   }
}
