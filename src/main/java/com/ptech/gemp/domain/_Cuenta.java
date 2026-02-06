package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class _Cuenta {
   private Integer id_cuenta;
   private String cod_tipo_cuenta;
   private String descripcion_cuenta;
   private String numero_cuenta;
   private Integer id_empresa;
   private _Company company;
   private List<_Datos_adicionales> lsDatosAdicionales;
   private _Tipo_Centro_Costo tipo_cc;
   private String periodo_anno;
   private Double[] total_mesames;
   private Double[] total_meses;
   private _Centro_Costo_Cuenta centro_costo_cuenta;
   private List<_Centro_Costo_Cuenta> lsCentro_costo_cuenta;
   private _Centro_Costo centro_costo;
   private List<Periodo> lsTotalesPorSemana;

   public List<Periodo> getLsTotalesPorSemana() {
      return this.lsTotalesPorSemana;
   }

   public void setLsTotalesPorSemana(List<Periodo> lsTotalesPorSemana) {
      this.lsTotalesPorSemana = lsTotalesPorSemana;
   }

   public _Centro_Costo getCentro_costo() {
      return this.centro_costo;
   }

   public void setCentro_costo(_Centro_Costo centro_costo) {
      this.centro_costo = centro_costo;
   }

   public List<_Centro_Costo_Cuenta> getLsCentro_costo_cuenta() {
      return this.lsCentro_costo_cuenta;
   }

   public void setLsCentro_costo_cuenta(List<_Centro_Costo_Cuenta> lsCentro_costo_cuenta) {
      this.lsCentro_costo_cuenta = lsCentro_costo_cuenta;
   }

   public _Centro_Costo_Cuenta getCentro_costo_cuenta() {
      return this.centro_costo_cuenta;
   }

   public void setCentro_costo_cuenta(_Centro_Costo_Cuenta centro_costo_cuenta) {
      this.centro_costo_cuenta = centro_costo_cuenta;
   }

   public Double[] getTotal_meses() {
      return this.total_meses;
   }

   public void setTotal_meses(Double[] total_meses) {
      this.total_meses = total_meses;
   }

   public Double[] getTotal_mesames() {
      return this.total_mesames;
   }

   public void setTotal_mesames(Double[] total_mesames) {
      this.total_mesames = total_mesames;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public _Tipo_Centro_Costo getTipo_cc() {
      return this.tipo_cc;
   }

   public void setTipo_cc(_Tipo_Centro_Costo tipo_cc) {
      this.tipo_cc = tipo_cc;
   }

   public String getCod_tipo_cuenta() {
      return this.cod_tipo_cuenta;
   }

   public List<_Datos_adicionales> getLsDatosAdicionales() {
      return this.lsDatosAdicionales;
   }

   public void setLsDatosAdicionales(List<_Datos_adicionales> lsDatosAdicionales) {
      this.lsDatosAdicionales = lsDatosAdicionales;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public String cenCosCuen() {
      return this.cod_tipo_cuenta;
   }

   public void setCod_tipo_cuenta(String cod_tipo_cuenta) {
      this.cod_tipo_cuenta = cod_tipo_cuenta;
   }

   public String getDescripcion_cuenta() {
      return this.descripcion_cuenta;
   }

   public void setDescripcion_cuenta(String descripcion_cuenta) {
      this.descripcion_cuenta = descripcion_cuenta;
   }

   public String getNumero_cuenta() {
      return this.numero_cuenta;
   }

   public void setNumero_cuenta(String numero_cuenta) {
      this.numero_cuenta = numero_cuenta;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public _Company getCompany() {
      return this.company;
   }

   public void setCompany(_Company company) {
      this.company = company;
   }
}
