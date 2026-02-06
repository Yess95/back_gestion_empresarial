package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _TipoDocumento extends Pagination {
   public Integer idsutipodocumento;
   public String codigosunat;
   public String descripcion;
   public Integer estado;

   public Integer getIdsutipodocumento() {
      return this.idsutipodocumento;
   }

   public void setIdsutipodocumento(Integer idsutipodocumento) {
      this.idsutipodocumento = idsutipodocumento;
   }

   public String getCodigosunat() {
      return this.codigosunat;
   }

   public void setCodigosunat(String codigosunat) {
      this.codigosunat = codigosunat;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }
}
