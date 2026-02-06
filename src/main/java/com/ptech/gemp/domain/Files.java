package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Files {
   private Integer idfile;
   private String descripcion;
   private Integer estado;
   private String ruta;
   private String tabla;
   private Integer size;
   private String nombre;
   private String accion;
   private Timestamp fecharegistro;

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public void setIdfile(Integer idfile) {
      this.idfile = idfile;
   }

   public Integer getIdfile() {
      return this.idfile;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getDescripcion() {
      return this.descripcion;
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

   public void setRuta(String ruta) {
      this.ruta = ruta;
   }

   public String getRuta() {
      return this.ruta;
   }

   public void setTabla(String tabla) {
      this.tabla = tabla;
   }

   public String getTabla() {
      return this.tabla;
   }

   public void setSize(Integer size) {
      this.size = size;
   }

   public Integer getSize() {
      return this.size;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public String getNombre() {
      return this.nombre;
   }
}
