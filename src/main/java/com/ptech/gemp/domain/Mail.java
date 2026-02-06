package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Mail {
   private String email;
   private Integer iddoc;
   private Integer valint;
   private Integer vigencia;
   private String msg;
   private String subject;
   private String codigo;
   private String extra;
   private _Clientes clientes;
   private String fecha;

   public Integer getVigencia() {
      return this.vigencia;
   }

   public void setVigencia(Integer vigencia) {
      this.vigencia = vigencia;
   }

   public String getFecha() {
      return this.fecha;
   }

   public void setFecha(String fecha) {
      this.fecha = fecha;
   }

   public _Clientes getClientes() {
      return this.clientes;
   }

   public void setClientes(_Clientes clientes) {
      this.clientes = clientes;
   }

   public String getExtra() {
      return this.extra;
   }

   public void setExtra(String extra) {
      this.extra = extra;
   }

   public String getSubject() {
      return this.subject;
   }

   public void setSubject(String subject) {
      this.subject = subject;
   }

   public Integer getValint() {
      return this.valint;
   }

   public void setValint(Integer valint) {
      this.valint = valint;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public Integer getIddoc() {
      return this.iddoc;
   }

   public void setIddoc(Integer iddoc) {
      this.iddoc = iddoc;
   }

   public String getMsg() {
      return this.msg;
   }

   public void setMsg(String msg) {
      this.msg = msg;
   }
}
