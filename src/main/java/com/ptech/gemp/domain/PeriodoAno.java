package com.ptech.gemp.domain;

public class PeriodoAno {
   private Integer id_periodo_año;
   private String desc_periodo_año;
   private String primer_ano;
   private String actual_ano;

   public String getPrimer_ano() {
      return this.primer_ano;
   }

   public void setPrimer_ano(String primer_ano) {
      this.primer_ano = primer_ano;
   }

   public String getActual_ano() {
      return this.actual_ano;
   }

   public void setActual_ano(String actual_ano) {
      this.actual_ano = actual_ano;
   }

   public Integer getId_periodo_año() {
      return this.id_periodo_año;
   }

   public void setId_periodo_año(Integer id_periodo_año) {
      this.id_periodo_año = id_periodo_año;
   }

   public String getDesc_periodo_año() {
      return this.desc_periodo_año;
   }

   public void setDesc_periodo_año(String desc_periodo_año) {
      this.desc_periodo_año = desc_periodo_año;
   }
}
