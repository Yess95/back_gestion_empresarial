package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Auditoria extends Pagination {
   private Integer idauditoria;
   private String mensaje;
   private String tabla;
   private String accion;
   private Integer idregistro;
   private Timestamp fecharegistro;
   private String fecharegistrostr;
   private Timestamp fechafiltro;
   private String fechafiltrostr;
   private String idempleado;
   private String metodo;
   private String nempleado;
   private Integer estado;
   private Empleado empleado;

   public Integer getIdauditoria() {
      return this.idauditoria;
   }

   public void setIdauditoria(Integer idauditoria) {
      this.idauditoria = idauditoria;
   }

   public String getMensaje() {
      return this.mensaje;
   }

   public void setMensaje(String mensaje) {
      this.mensaje = mensaje;
   }

   public String getTabla() {
      return this.tabla;
   }

   public void setTabla(String tabla) {
      this.tabla = tabla;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public Integer getIdregistro() {
      return this.idregistro;
   }

   public void setIdregistro(Integer idregistro) {
      this.idregistro = idregistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public String getFecharegistrostr() {
      return this.fecharegistrostr;
   }

   public void setFecharegistrostr(String fecharegistrostr) {
      this.fecharegistrostr = fecharegistrostr;
   }

   public Timestamp getFechafiltro() {
      return this.fechafiltro;
   }

   public void setFechafiltro(Timestamp fechafiltro) {
      this.fechafiltro = fechafiltro;
   }

   public String getFechafiltrostr() {
      return this.fechafiltrostr;
   }

   public void setFechafiltrostr(String fechafiltrostr) {
      this.fechafiltrostr = fechafiltrostr;
   }

   public String getIdempleado() {
      return this.idempleado;
   }

   public void setIdempleado(String idempleado) {
      this.idempleado = idempleado;
   }

   public String getMetodo() {
      return this.metodo;
   }

   public void setMetodo(String metodo) {
      this.metodo = metodo;
   }

   public String getNempleado() {
      return this.nempleado;
   }

   public void setNempleado(String nempleado) {
      this.nempleado = nempleado;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Empleado getEmpleado() {
      return this.empleado;
   }

   public void setEmpleado(Empleado empleado) {
      this.empleado = empleado;
   }
}
