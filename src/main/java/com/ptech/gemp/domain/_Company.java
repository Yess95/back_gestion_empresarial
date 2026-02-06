package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Company {
   private Integer id_empresa;
   private String nro_documento_empresa;
   private String tipo_doc_empresa;
   private String nombre_comercial_empresa;
   private String codigo_ubigeo_empresa;
   private String direccion_empresa;
   private String razon_social_empresa;
   private String usuario_sol_empresa;
   private String pass_sol_empresa;
   private String pass_firma_empresa;
   private Integer idubigeo;
   private Integer estado;
   private String logo;
   private String urlimagen;
   private String urlarchivo;
   private String archivo;
   private String urlfirma;
   private Ubigeo ubigeo;
   private String tipo_empresa;
   private boolean empresaProd;
   private _Tipo_Empresa tipo_empresas;
   private boolean habilitado;
   private Integer id_usuarios;
   private String periodo_anno;
   private String tipo_documento;

   public String getTipo_documento() {
      return this.tipo_documento;
   }

   public void setTipo_documento(String tipo_documento) {
      this.tipo_documento = tipo_documento;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public Integer getId_usuarios() {
      return this.id_usuarios;
   }

   public void setId_usuarios(Integer id_usuarios) {
      this.id_usuarios = id_usuarios;
   }

   public boolean getHabilitado() {
      return this.habilitado;
   }

   public void setHabilitado(boolean habilitado) {
      this.habilitado = habilitado;
   }

   public String getTipo_empresa() {
      return this.tipo_empresa;
   }

   public void setTipo_empresa(String tipo_empresa) {
      this.tipo_empresa = tipo_empresa;
   }

   public boolean isEmpresaProd() {
      return this.empresaProd;
   }

   public void setEmpresaProd(boolean empresaProd) {
      this.empresaProd = empresaProd;
   }

   public String getArchivo() {
      return this.archivo;
   }

   public void setArchivo(String archivo) {
      this.archivo = archivo;
   }

   public String getUrlarchivo() {
      return this.urlarchivo;
   }

   public void setUrlarchivo(String urlarchivo) {
      this.urlarchivo = urlarchivo;
   }

   public String getUrlfirma() {
      return this.urlfirma;
   }

   public void setUrlfirma(String urlfirma) {
      this.urlfirma = urlfirma;
   }

   public String getLogo() {
      return this.logo;
   }

   public void setLogo(String logo) {
      this.logo = logo;
   }

   public String getUrlimagen() {
      return this.urlimagen;
   }

   public void setUrlimagen(String urlimagen) {
      this.urlimagen = urlimagen;
   }

   public Ubigeo getUbigeo() {
      return this.ubigeo;
   }

   public void setUbigeo(Ubigeo ubigeo) {
      this.ubigeo = ubigeo;
   }

   public Integer getIdubigeo() {
      return this.idubigeo;
   }

   public void setIdubigeo(Integer idubigeo) {
      this.idubigeo = idubigeo;
   }

   public String getPass_firma_empresa() {
      return this.pass_firma_empresa;
   }

   public void setPass_firma_empresa(String pass_firma_empresa) {
      this.pass_firma_empresa = pass_firma_empresa;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getNro_documento_empresa() {
      return this.nro_documento_empresa;
   }

   public void setNro_documento_empresa(String nro_documento_empresa) {
      this.nro_documento_empresa = nro_documento_empresa;
   }

   public String getTipo_doc_empresa() {
      return this.tipo_doc_empresa;
   }

   public void setTipo_doc_empresa(String tipo_doc_empresa) {
      this.tipo_doc_empresa = tipo_doc_empresa;
   }

   public String getNombre_comercial_empresa() {
      return this.nombre_comercial_empresa;
   }

   public void setNombre_comercial_empresa(String nombre_comercial_empresa) {
      this.nombre_comercial_empresa = nombre_comercial_empresa;
   }

   public String getCodigo_ubigeo_empresa() {
      return this.codigo_ubigeo_empresa;
   }

   public void setCodigo_ubigeo_empresa(String codigo_ubigeo_empresa) {
      this.codigo_ubigeo_empresa = codigo_ubigeo_empresa;
   }

   public String getDireccion_empresa() {
      return this.direccion_empresa;
   }

   public void setDireccion_empresa(String direccion_empresa) {
      this.direccion_empresa = direccion_empresa;
   }

   public String getRazon_social_empresa() {
      return this.razon_social_empresa;
   }

   public void setRazon_social_empresa(String razon_social_empresa) {
      this.razon_social_empresa = razon_social_empresa;
   }

   public String getUsuario_sol_empresa() {
      return this.usuario_sol_empresa;
   }

   public void setUsuario_sol_empresa(String usuario_sol_empresa) {
      this.usuario_sol_empresa = usuario_sol_empresa;
   }

   public String getPass_sol_empresa() {
      return this.pass_sol_empresa;
   }

   public void setPass_sol_empresa(String pass_sol_empresa) {
      this.pass_sol_empresa = pass_sol_empresa;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public _Tipo_Empresa getTipo_empresas() {
      return this.tipo_empresas;
   }

   public void setTipo_empresas(_Tipo_Empresa tipo_empresas) {
      this.tipo_empresas = tipo_empresas;
   }
}
