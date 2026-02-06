package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class Fileconceptos {
   private Integer idfileconceptos;
   private Integer principal;
   private Integer idfile;
   private Integer idconceptos;
   private Integer estado;
   private Files files;

   public void setIdfileconceptos(Integer idfileconceptos) {
      this.idfileconceptos = idfileconceptos;
   }

   public Integer getIdfileconceptos() {
      return this.idfileconceptos;
   }

   public void setPrincipal(Integer principal) {
      this.principal = principal;
   }

   public Integer getPrincipal() {
      return this.principal;
   }

   public void setIdfile(Integer idfile) {
      this.idfile = idfile;
   }

   public Integer getIdfile() {
      return this.idfile;
   }

   public void setIdconceptos(Integer idconceptos) {
      this.idconceptos = idconceptos;
   }

   public Integer getIdconceptos() {
      return this.idconceptos;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setFiles(Files files) {
      this.files = files;
   }

   public Files getFiles() {
      return this.files;
   }
}
