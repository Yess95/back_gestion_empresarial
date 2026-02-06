package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Tokenslicitaciones {
   private Integer idtokenslicitaciones;
   private Integer idproveedor;
   private Integer duracion;
   private String token;
   private String password;
   private _Clientes clientes;
   private String estado;
   private String estadoproceso;
   private Integer idpresupuesto;
   private Timestamp fecharegistro;
   private Timestamp fechaultimoenvio;

   public Timestamp getFechaultimoenvio() {
      return this.fechaultimoenvio;
   }

   public void setFechaultimoenvio(Timestamp fechaultimoenvio) {
      this.fechaultimoenvio = fechaultimoenvio;
   }

   public String getEstadoproceso() {
      return this.estadoproceso;
   }

   public void setEstadoproceso(String estadoproceso) {
      this.estadoproceso = estadoproceso;
   }

   public _Clientes getClientes() {
      return this.clientes;
   }

   public void setClientes(_Clientes clientes) {
      this.clientes = clientes;
   }

   public Integer getIdtokenslicitaciones() {
      return this.idtokenslicitaciones;
   }

   public void setIdtokenslicitaciones(Integer idtokenslicitaciones) {
      this.idtokenslicitaciones = idtokenslicitaciones;
   }

   public Integer getIdproveedor() {
      return this.idproveedor;
   }

   public void setIdproveedor(Integer idproveedor) {
      this.idproveedor = idproveedor;
   }

   public Integer getDuracion() {
      return this.duracion;
   }

   public void setDuracion(Integer duracion) {
      this.duracion = duracion;
   }

   public String getToken() {
      return this.token;
   }

   public void setToken(String token) {
      this.token = token;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getEstado() {
      return this.estado;
   }

   public void setEstado(String estado) {
      this.estado = estado;
   }

   public Integer getIdpresupuesto() {
      return this.idpresupuesto;
   }

   public void setIdpresupuesto(Integer idpresupuesto) {
      this.idpresupuesto = idpresupuesto;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }
}
