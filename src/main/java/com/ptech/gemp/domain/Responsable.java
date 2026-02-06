package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Responsable extends Pagination {
   private Integer idresponsable;
   private Integer idempleado;
   private String nombre;
   private String email;
   private Integer idclasificadorcostos;
   private Integer estado;
   private String accion;
   private Integer idempresa;
   private Empleado empleado;

   public Integer getIdempresa() {
      return this.idempresa;
   }

   public void setIdempresa(Integer idempresa) {
      this.idempresa = idempresa;
   }

   public Empleado getEmpleado() {
      return this.empleado;
   }

   public void setEmpleado(Empleado empleado) {
      this.empleado = empleado;
   }

   public Integer getIdempleado() {
      return this.idempleado;
   }

   public void setIdempleado(Integer idempleado) {
      this.idempleado = idempleado;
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

   public Integer getIdresponsable() {
      return this.idresponsable;
   }

   public void setIdresponsable(Integer idresponsable) {
      this.idresponsable = idresponsable;
   }

   public String getNombre() {
      return this.nombre;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public Integer getIdclasificadorcostos() {
      return this.idclasificadorcostos;
   }

   public void setIdclasificadorcostos(Integer idclasificadorcostos) {
      this.idclasificadorcostos = idclasificadorcostos;
   }
}
