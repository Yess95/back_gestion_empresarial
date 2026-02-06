package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Perfilespaginas {
   private Integer idperfilespaginas;
   private Integer id_perfiles;
   private Integer idpagina;
   private Integer estado;
   private String accion;
   private Integer idagrupadormodulos;
   private Pagina pagina;
   private Perfiles perfiles;

   public Integer getIdagrupadormodulos() {
      return this.idagrupadormodulos;
   }

   public void setIdagrupadormodulos(Integer idagrupadormodulos) {
      this.idagrupadormodulos = idagrupadormodulos;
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

   public void setIdperfilespaginas(Integer idperfilespaginas) {
      this.idperfilespaginas = idperfilespaginas;
   }

   public Integer getIdperfilespaginas() {
      return this.idperfilespaginas;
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

   public void setPagina(Pagina pagina) {
      this.pagina = pagina;
   }

   public Pagina getPagina() {
      return this.pagina;
   }

   public void setPerfiles(Perfiles perfiles) {
      this.perfiles = perfiles;
   }

   public Perfiles getPerfiles() {
      return this.perfiles;
   }
}
