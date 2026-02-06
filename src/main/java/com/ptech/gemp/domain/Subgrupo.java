package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Subgrupo extends Pagination {
   private Integer idsubgrupo;
   private Integer idgrupo;
   private String codigo;
   private String descripcion;
   private Integer estado;
   private Timestamp fecharegistro;
   private String accion;
   private Integer idempresa;

   public Integer getIdempresa() {
      return this.idempresa;
   }

   public void setIdempresa(Integer idempresa) {
      this.idempresa = idempresa;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIdsubgrupo(Integer idsubgrupo) {
      this.idsubgrupo = idsubgrupo;
   }

   public Integer getIdsubgrupo() {
      return this.idsubgrupo;
   }

   public void setIdgrupo(Integer idgrupo) {
      this.idgrupo = idgrupo;
   }

   public Integer getIdgrupo() {
      return this.idgrupo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }
}
