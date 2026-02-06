package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Local extends Pagination {
   private Integer id;
   private String nombre;
   private Double latitud;
   private Double longitud;
   private String direccion;
   private Integer radio_tolerancia;
   private Integer tolerancia_entrada_minutos;
   private Integer tolerancia_salida_minutos;
   private Integer estado;
   private String accion;
   private String ip;
   private Integer idempresa;
   private Empresa empresa;

   public Integer getIdempresa() {
      return this.idempresa;
   }

   public void setIdempresa(Integer idempresa) {
      this.idempresa = idempresa;
   }

   public Empresa getEmpresa() {
      return this.empresa;
   }

   public void setEmpresa(Empresa empresa) {
      this.empresa = empresa;
   }

   public String getIp() {
      return this.ip;
   }

   public void setIp(String ip) {
      this.ip = ip;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setId(Integer id) {
      this.id = id;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Integer getId() {
      return this.id;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public String getNombre() {
      return this.nombre;
   }

   public void setLatitud(Double latitud) {
      this.latitud = latitud;
   }

   public Double getLatitud() {
      return this.latitud;
   }

   public void setLongitud(Double longitud) {
      this.longitud = longitud;
   }

   public Double getLongitud() {
      return this.longitud;
   }

   public void setDireccion(String direccion) {
      this.direccion = direccion;
   }

   public String getDireccion() {
      return this.direccion;
   }

   public void setRadio_tolerancia(Integer radio_tolerancia) {
      this.radio_tolerancia = radio_tolerancia;
   }

   public Integer getRadio_tolerancia() {
      return this.radio_tolerancia;
   }

   public void setTolerancia_entrada_minutos(Integer tolerancia_entrada_minutos) {
      this.tolerancia_entrada_minutos = tolerancia_entrada_minutos;
   }

   public Integer getTolerancia_entrada_minutos() {
      return this.tolerancia_entrada_minutos;
   }

   public void setTolerancia_salida_minutos(Integer tolerancia_salida_minutos) {
      this.tolerancia_salida_minutos = tolerancia_salida_minutos;
   }

   public Integer getTolerancia_salida_minutos() {
      return this.tolerancia_salida_minutos;
   }
}
