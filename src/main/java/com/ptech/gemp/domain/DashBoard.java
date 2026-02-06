package com.ptech.gemp.domain;

import java.util.List;

public class DashBoard {
   private String periodo_anno;
   private Integer id_empresa;
   private List<String> lsnombres_cc;
   private List<Double> lsporcentaje_acumulado;
   private List<String> ls_colores_rgba;
   private List<Double> lsporcentaje;
   private List<String> lsnombres;
   private String nombre;
   private List<Double[]> lsTotal_gastos_mes;

   public String getNombre() {
      return this.nombre;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public List<Double> getLsporcentaje() {
      return this.lsporcentaje;
   }

   public void setLsporcentaje(List<Double> lsporcentaje) {
      this.lsporcentaje = lsporcentaje;
   }

   public List<String> getLsnombres() {
      return this.lsnombres;
   }

   public void setLsnombres(List<String> lsnombres) {
      this.lsnombres = lsnombres;
   }

   public List<Double[]> getLsTotal_gastos_mes() {
      return this.lsTotal_gastos_mes;
   }

   public void setLsTotal_gastos_mes(List<Double[]> lsTotal_gastos_mes) {
      this.lsTotal_gastos_mes = lsTotal_gastos_mes;
   }

   public List<String> getLsnombres_cc() {
      return this.lsnombres_cc;
   }

   public void setLsnombres_cc(List<String> lsnombres_cc) {
      this.lsnombres_cc = lsnombres_cc;
   }

   public List<Double> getLsporcentaje_acumulado() {
      return this.lsporcentaje_acumulado;
   }

   public void setLsporcentaje_acumulado(List<Double> lsporcentaje_acumulado) {
      this.lsporcentaje_acumulado = lsporcentaje_acumulado;
   }

   public List<String> getLs_colores_rgba() {
      return this.ls_colores_rgba;
   }

   public void setLs_colores_rgba(List<String> ls_colores_rgba) {
      this.ls_colores_rgba = ls_colores_rgba;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }
}
