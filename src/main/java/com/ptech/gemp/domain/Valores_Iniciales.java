package com.ptech.gemp.domain;

public class Valores_Iniciales {
   private int id_valores_iniciales;
   private Integer id_empresa;
   private String ano;
   private Double valor_inicial;

   public int getId_valores_iniciales() {
      return this.id_valores_iniciales;
   }

   public void setId_valores_iniciales(int id_valores_iniciales) {
      this.id_valores_iniciales = id_valores_iniciales;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getAno() {
      return this.ano;
   }

   public void setAno(String ano) {
      this.ano = ano;
   }

   public Double getValor_inicial() {
      return this.valor_inicial;
   }

   public void setValor_inicial(Double valor_inicial) {
      this.valor_inicial = valor_inicial;
   }
}
