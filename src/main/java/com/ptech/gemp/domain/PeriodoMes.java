package com.ptech.gemp.domain;

public class PeriodoMes {
   private Integer id_periodo_mes;
   private String cod_pdo_mes;
   private String desc_periodo_mes;
   private String abrv_periodo_mes;

   public Integer getId_periodo_mes() {
      return this.id_periodo_mes;
   }

   public void setId_periodo_mes(Integer id_periodo_mes) {
      this.id_periodo_mes = id_periodo_mes;
   }

   public String getCod_pdo_mes() {
      return this.cod_pdo_mes;
   }

   public void setCod_pdo_mes(String cod_pdo_mes) {
      this.cod_pdo_mes = cod_pdo_mes;
   }

   public String getDesc_periodo_mes() {
      return this.desc_periodo_mes;
   }

   public void setDesc_periodo_mes(String desc_periodo_mes) {
      this.desc_periodo_mes = desc_periodo_mes;
   }

   public String getAbrv_periodo_mes() {
      return this.abrv_periodo_mes;
   }

   public void setAbrv_periodo_mes(String abrv_periodo_mes) {
      this.abrv_periodo_mes = abrv_periodo_mes;
   }
}
