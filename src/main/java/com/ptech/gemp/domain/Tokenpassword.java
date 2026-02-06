package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Tokenpassword {
   private Integer idtokenpassword;
   private Integer idusuario;
   private Timestamp fechahorainicio;
   private Timestamp fechahorafin;
   private String token;
   private String estado;
   private Integer tipo;
   private Timestamp fechaconsumo;
   private Empleado usuario;

   public Integer getTipo() {
      return this.tipo;
   }

   public void setTipo(Integer tipo) {
      this.tipo = tipo;
   }

   public void setIdtokenpassword(Integer idtokenpassword) {
      this.idtokenpassword = idtokenpassword;
   }

   public Integer getIdtokenpassword() {
      return this.idtokenpassword;
   }

   public void setIdusuario(Integer idusuario) {
      this.idusuario = idusuario;
   }

   public Integer getIdusuario() {
      return this.idusuario;
   }

   public void setFechahorainicio(Timestamp fechahorainicio) {
      this.fechahorainicio = fechahorainicio;
   }

   public Timestamp getFechahorainicio() {
      return this.fechahorainicio;
   }

   public void setFechahorafin(Timestamp fechahorafin) {
      this.fechahorafin = fechahorafin;
   }

   public Timestamp getFechahorafin() {
      return this.fechahorafin;
   }

   public void setToken(String token) {
      this.token = token;
   }

   public String getToken() {
      return this.token;
   }

   public void setEstado(String estado) {
      this.estado = estado;
   }

   public String getEstado() {
      return this.estado;
   }

   public Timestamp getFechaconsumo() {
      return this.fechaconsumo;
   }

   public void setFechaconsumo(Timestamp fechaconsumo) {
      this.fechaconsumo = fechaconsumo;
   }

   public void setUsuario(Empleado usuario) {
      this.usuario = usuario;
   }

   public Empleado getUsuario() {
      return this.usuario;
   }
}
