package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Ubigeo {
   private Integer idubigeo;
   private String departamento;
   private String provincia;
   private String distrito;
   private Integer estado;
   private String accion;
   private String codigo;

   public String getCodigo() {
      return this.codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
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

   public void setIdubigeo(Integer idubigeo) {
      this.idubigeo = idubigeo;
   }

   public Integer getIdubigeo() {
      return this.idubigeo;
   }

   public void setDepartamento(String departamento) {
      this.departamento = departamento;
   }

   public String getDepartamento() {
      return this.departamento;
   }

   public void setProvincia(String provincia) {
      this.provincia = provincia;
   }

   public String getProvincia() {
      return this.provincia;
   }

   public void setDistrito(String distrito) {
      this.distrito = distrito;
   }

   public String getDistrito() {
      return this.distrito;
   }
}
