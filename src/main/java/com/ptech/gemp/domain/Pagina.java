package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Pagina extends Pagination {
   private Integer idpagina;
   private Integer idmodulo;
   private String descripcion;
   private String url;
   private String parametros;
   private String icono;
   private Integer estado;
   private String accion;
   private String nameModulo;
   private Integer siperfil;
   private Integer id_perfiles;
   private Modulo modulo;
   private Integer idagrupadormodulos;
   private Integer idperfilespaginas;
   private String descripcionmodulo;

   public Integer getIdagrupadormodulos() {
      return this.idagrupadormodulos;
   }

   public void setIdagrupadormodulos(Integer idagrupadormodulos) {
      this.idagrupadormodulos = idagrupadormodulos;
   }

   public String getNameModulo() {
      return this.nameModulo;
   }

   public void setNameModulo(String nameModulo) {
      this.nameModulo = nameModulo;
   }

   public Integer getSiperfil() {
      return this.siperfil;
   }

   public void setSiperfil(Integer siperfil) {
      this.siperfil = siperfil;
   }

   public Integer getId_perfiles() {
      return this.id_perfiles;
   }

   public void setId_perfiles(Integer id_perfiles) {
      this.id_perfiles = id_perfiles;
   }

   public void setIdpagina(Integer idpagina) {
      this.idpagina = idpagina;
   }

   public Integer getIdpagina() {
      return this.idpagina;
   }

   public void setIdmodulo(Integer idmodulo) {
      this.idmodulo = idmodulo;
   }

   public Integer getIdmodulo() {
      return this.idmodulo;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setUrl(String url) {
      this.url = url;
   }

   public String getUrl() {
      return this.url;
   }

   public void setParametros(String parametros) {
      this.parametros = parametros;
   }

   public String getParametros() {
      return this.parametros;
   }

   public void setIcono(String icono) {
      this.icono = icono;
   }

   public String getIcono() {
      return this.icono;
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

   public void setModulo(Modulo modulo) {
      this.modulo = modulo;
   }

   public Modulo getModulo() {
      return this.modulo;
   }

   public Integer getIdperfilespaginas() {
      return this.idperfilespaginas;
   }

   public void setIdperfilespaginas(Integer idperfilespaginas) {
      this.idperfilespaginas = idperfilespaginas;
   }

   public String getDescripcionmodulo() {
      return this.descripcionmodulo;
   }

   public void setDescripcionmodulo(String descripcionmodulo) {
      this.descripcionmodulo = descripcionmodulo;
   }
}
