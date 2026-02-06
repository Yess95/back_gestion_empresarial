package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(Include.NON_NULL)
public class _Log extends Pagination {
   private Integer id_log;
   private String mensage;

   public Integer getId_log() {
      return this.id_log;
   }

   public void setId_log(Integer id_log) {
      this.id_log = id_log;
   }

   public String getMensage() {
      return this.mensage;
   }

   public void setMensage(String mensage) {
      this.mensage = mensage;
   }
}
