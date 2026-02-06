package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Date;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Permisos extends Pagination {
   private Integer idpermisos;
   private Integer idempleado;
   private Integer idmotivopermiso;
   private String descripcion;
   private Integer estado;
   private Date fechapermiso;
   private Timestamp fecharegistro;
   private String accion;
   private Integer aprobado;
   private Timestamp fechaaprobacion;
   private Integer usuario;
   private String comentarioaprobacion;
   private Empleado empleado;

   public String getComentarioaprobacion() {
      return this.comentarioaprobacion;
   }

   public void setComentarioaprobacion(String comentarioaprobacion) {
      this.comentarioaprobacion = comentarioaprobacion;
   }

   public Integer getAprobado() {
      return this.aprobado;
   }

   public void setAprobado(Integer aprobado) {
      this.aprobado = aprobado;
   }

   public Timestamp getFechaaprobacion() {
      return this.fechaaprobacion;
   }

   public void setFechaaprobacion(Timestamp fechaaprobacion) {
      this.fechaaprobacion = fechaaprobacion;
   }

   public Integer getUsuario() {
      return this.usuario;
   }

   public void setUsuario(Integer usuario) {
      this.usuario = usuario;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIdpermisos(Integer idpermisos) {
      this.idpermisos = idpermisos;
   }

   public Integer getIdpermisos() {
      return this.idpermisos;
   }

   public void setIdempleado(Integer idempleado) {
      this.idempleado = idempleado;
   }

   public Integer getIdempleado() {
      return this.idempleado;
   }

   public void setIdmotivopermiso(Integer idmotivopermiso) {
      this.idmotivopermiso = idmotivopermiso;
   }

   public Integer getIdmotivopermiso() {
      return this.idmotivopermiso;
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

   public Date getFechapermiso() {
      return this.fechapermiso;
   }

   public void setFechapermiso(Date fechapermiso) {
      this.fechapermiso = fechapermiso;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setEmpleado(Empleado empleado) {
      this.empleado = empleado;
   }

   public Empleado getEmpleado() {
      return this.empleado;
   }
}
