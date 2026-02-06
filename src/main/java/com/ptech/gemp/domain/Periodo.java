package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class Periodo extends Pagination {
   private String mes;
   private String periodo_anno;
   private List<String> lsLista;
   private Double[] totalxSemana;
   private Timestamp fechaFiltroPrimeraSem;
   private Timestamp fechaFiltroUltimaSem;
   private String tipo_operacion;

   public String getTipo_operacion() {
      return this.tipo_operacion;
   }

   public void setTipo_operacion(String tipo_operacion) {
      this.tipo_operacion = tipo_operacion;
   }

   public Timestamp getFechaFiltroPrimeraSem() {
      return this.fechaFiltroPrimeraSem;
   }

   public void setFechaFiltroPrimeraSem(Timestamp fechaFiltroPrimeraSem) {
      this.fechaFiltroPrimeraSem = fechaFiltroPrimeraSem;
   }

   public Timestamp getFechaFiltroUltimaSem() {
      return this.fechaFiltroUltimaSem;
   }

   public void setFechaFiltroUltimaSem(Timestamp fechaFiltroUltimaSem) {
      this.fechaFiltroUltimaSem = fechaFiltroUltimaSem;
   }

   public String getMes() {
      return this.mes;
   }

   public void setMes(String mes) {
      this.mes = mes;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public List<String> getLsLista() {
      return this.lsLista;
   }

   public void setLsLista(List<String> lsLista) {
      this.lsLista = lsLista;
   }

   public Double[] getTotalxSemana() {
      return this.totalxSemana;
   }

   public void setTotalxSemana(Double[] totalxSemana) {
      this.totalxSemana = totalxSemana;
   }
}
