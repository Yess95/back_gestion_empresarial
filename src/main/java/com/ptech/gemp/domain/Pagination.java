package com.ptech.gemp.domain;

public class Pagination {
   private Integer offset;
   private Integer limit;
   private Integer cantidad;

   public Integer getOffset() {
      return this.offset;
   }

   public void setOffset(Integer offset) {
      this.offset = offset;
   }

   public Integer getLimit() {
      return this.limit;
   }

   public void setLimit(Integer limit) {
      this.limit = limit;
   }

   public Integer getCantidad() {
      return this.cantidad;
   }

   public void setCantidad(Integer cantidad) {
      this.cantidad = cantidad;
   }
}
