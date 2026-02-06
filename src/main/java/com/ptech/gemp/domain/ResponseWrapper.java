package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;
import com.ptech.gemp.domain.theme.Migradoc;

@JsonInclude(Include.NON_NULL)
public class ResponseWrapper {
   Object defaultObj;
   List<Object> aaData;
   List<_Clientes> lsclientes;
   List<Migradoc> lsMigradocs;
   private Integer estado;
   private String msg;
   private String token;
   private String page;
   private Integer cantidad;
   private Documentos documento;
   private String pass;
   private Boolean ok;
   private String tipodeCambio;
   private byte[] file;
   private Integer id_empresa;
   private String periodo_anno;
   private String file_nombre;

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public String getFile_nombre() {
      return this.file_nombre;
   }

   public void setFile_nombre(String file_nombre) {
      this.file_nombre = file_nombre;
   }

   public String getTipodeCambio() {
      return this.tipodeCambio;
   }

   public byte[] getFile() {
      return this.file;
   }

   public void setFile(byte[] file) {
      this.file = file;
   }

   public void setTipodeCambio(String tipodeCambio) {
      this.tipodeCambio = tipodeCambio;
   }

   public Boolean getOk() {
      return this.ok;
   }

   public void setOk(Boolean ok) {
      this.ok = ok;
   }

   public String getPass() {
      return this.pass;
   }

   public void setPass(String pass) {
      this.pass = pass;
   }

   public Documentos getDocumento() {
      return this.documento;
   }

   public void setDocumento(Documentos documento) {
      this.documento = documento;
   }

   public List<Migradoc> getLsMigradocs() {
      return this.lsMigradocs;
   }

   public void setLsMigradocs(List<Migradoc> lsMigradocs) {
      this.lsMigradocs = lsMigradocs;
   }

   public Integer getCantidad() {
      return this.cantidad;
   }

   public void setCantidad(Integer cantidad) {
      this.cantidad = cantidad;
   }

   public List<_Clientes> getLsclientes() {
      return this.lsclientes;
   }

   public void setLsclientes(List<_Clientes> lsclientes) {
      this.lsclientes = lsclientes;
   }

   public String getPage() {
      return this.page;
   }

   public void setPage(String page) {
      this.page = page;
   }

   public String getToken() {
      return this.token;
   }

   public void setToken(String token) {
      this.token = token;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getMsg() {
      return this.msg;
   }

   public void setMsg(String msg) {
      this.msg = msg;
   }

   public Object getDefaultObj() {
      return this.defaultObj;
   }

   public void setDefaultObj(Object defaultObj) {
      this.defaultObj = defaultObj;
   }

   public List<Object> getAaData() {
      return this.aaData;
   }

   public void setAaData(List<Object> aaData) {
      this.aaData = aaData;
   }

   public void getAaData(List<Documentos> c) {
      throw new UnsupportedOperationException("Not supported yet.");
   }
}
