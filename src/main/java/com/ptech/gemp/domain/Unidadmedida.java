package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Unidadmedida extends Pagination {
   private Integer idunidadmedida;
   private String codigo;
   private String descripcion;
   private Integer cantidad;
   private Integer estado;
   private Timestamp fecharegistro;
   private String accion;

   @Override
   public Integer getCantidad() {
      return this.cantidad;
   }

   @Override
   public void setCantidad(Integer cantidad) {
      this.cantidad = cantidad;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIdunidadmedida(Integer idunidadmedida) {
      this.idunidadmedida = idunidadmedida;
   }

   public Integer getIdunidadmedida() {
      return this.idunidadmedida;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }
}
