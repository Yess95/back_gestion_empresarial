package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class Emailorden {
   Integer idCentrodecosotos;
   String nombreCentrodecostos;
   String productoDetalle;
   List<Responsable> responsable;
   String orden;

   public void agregarlista(Responsable a) {
      this.responsable.add(a);
   }

   public List<Responsable> getResponsable() {
      return this.responsable;
   }

   public void setResponsable(List<Responsable> responsable) {
      this.responsable = responsable;
   }

   public String getOrden() {
      return this.orden;
   }

   public void setOrden(String orden) {
      this.orden = orden;
   }

   public Integer getIdCentrodecosotos() {
      return this.idCentrodecosotos;
   }

   public void setIdCentrodecosotos(Integer idCentrodecosotos) {
      this.idCentrodecosotos = idCentrodecosotos;
   }

   public String getNombreCentrodecostos() {
      return this.nombreCentrodecostos;
   }

   public void setNombreCentrodecostos(String nombreCentrodecostos) {
      this.nombreCentrodecostos = nombreCentrodecostos;
   }

   public String getProductoDetalle() {
      return this.productoDetalle;
   }

   public void setProductoDetalle(String productoDetalle) {
      this.productoDetalle = productoDetalle;
   }
}
