package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Tipodecambio extends Pagination {
   private Integer idtipocambio;
   private Integer monedaorigen;
   private Integer monedadestino;
   private Double precio;
   private Double compra;
   private Timestamp fecharegistro;
   private Timestamp fechapublicacion;
   private String fechapublicacionStr;
   private String accion;
   private Integer estado;
   private String filtro;
   private String descripcion;
   private Integer idcuenta;
   private Integer tipo;
   private Integer dia;
   private String fecharegistroString;

   public Integer getDia() {
      return this.dia;
   }

   public void setDia(Integer dia) {
      this.dia = dia;
   }

   public String getFechapublicacionStr() {
      return this.fechapublicacionStr;
   }

   public void setFechapublicacionStr(String fechapublicacionStr) {
      this.fechapublicacionStr = fechapublicacionStr;
   }

   public Integer getIdcuenta() {
      return this.idcuenta;
   }

   public void setIdcuenta(Integer idcuenta) {
      this.idcuenta = idcuenta;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getFiltro() {
      return this.filtro;
   }

   public void setFiltro(String filtro) {
      this.filtro = filtro;
   }

   public Double getCompra() {
      return this.compra;
   }

   public void setCompra(Double compra) {
      this.compra = compra;
   }

   public String getFecharegistroString() {
      return this.fecharegistroString;
   }

   public void setFecharegistroString(String fecharegistroString) {
      this.fecharegistroString = fecharegistroString;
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

   public Integer getIdtipocambio() {
      return this.idtipocambio;
   }

   public void setIdtipocambio(Integer idtipocambio) {
      this.idtipocambio = idtipocambio;
   }

   public Integer getMonedaorigen() {
      return this.monedaorigen;
   }

   public void setMonedaorigen(Integer monedaorigen) {
      this.monedaorigen = monedaorigen;
   }

   public Integer getMonedadestino() {
      return this.monedadestino;
   }

   public void setMonedadestino(Integer monedadestino) {
      this.monedadestino = monedadestino;
   }

   public Double getPrecio() {
      return this.precio;
   }

   public void setPrecio(Double precio) {
      this.precio = precio;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFechapublicacion() {
      return this.fechapublicacion;
   }

   public void setFechapublicacion(Timestamp fechapublicacion) {
      this.fechapublicacion = fechapublicacion;
   }

   public Integer getTipo() {
      return this.tipo;
   }

   public void setTipo(Integer tipo) {
      this.tipo = tipo;
   }
}
