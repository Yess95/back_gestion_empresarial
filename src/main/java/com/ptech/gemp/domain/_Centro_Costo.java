package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class _Centro_Costo extends Pagination {
   private Integer id_centro_costo;
   private Integer id_tipo_centro_costo;
   private List<_Centro_Costo_Cuenta> lsCuentaIngreso;
   private List<_Centro_Costo_Cuenta> lsCuentaEgreso;
   private String descripcion;
   private String nombre;
   private Integer niveles;
   private Integer id_empresa;
   private List<_Centro_Costo> lscentro_costo2;
   private Integer id_centro_costo_2;
   private List<_Centro_Costo> lscentro_costo3;
   private Integer id_centro_costo_3;
   private List<_Centro_Costo> lscentro_costo4;
   private Integer id_centro_costo_4;
   private boolean ultimoNivel = false;
   private Double[] total_meses;
   private List<__DocumentoGemp> lsDocumentoGemp;
   private Double[] total_mesames;
   private Double[] total_gastos_mes;
   private _Cuenta cuenta;
   private Integer filtro_tipo_centro_de_costo1;
   private Integer filtro_tipo_centro_de_costo2;
   private Integer filtro_tipo_centro_de_costo3;
   private Integer filtro_tipo_centro_de_costo4;
   private Integer filtro_tipo_centro_de_costo5;
   private Integer filtro_tipo_centro_de_costo6;
   private Integer filtro_tipo_centro_de_costo7;
   private String tipoComportamiento;
   private String periodo_anno;
   private _Centro_Costo_Cuenta centro_costos_cuentas;
   private _Tipo_Centro_Costo tipoCentroCosto;
   private Integer nivelesPadre;
   private String cod_tipo_cuenta;
   private Boolean existe;
   private String codigo_tipo_cc;
   private String codigo_flujo;
   private List<Periodo> lsPeriodos;
   private Integer id_cuenta;
   private List<_Cuenta> lsCuentas;
   private Integer id_centro_costo_nvlsuperior;
   private List<_Cuenta> lscuenta;
   private Integer longi_entre_cc4;
   private Integer longi_entre_cc3;
   private Integer longi_entre_cc2;
   private Double[] total_mesames_hijos;
   private List<Double[]> porcentaje_cc;
   private Double acumulado;
   private Integer can_pag;
   private Integer ind_pag;

   public Integer getCan_pag() {
      return this.can_pag;
   }

   public void setCan_pag(Integer can_pag) {
      this.can_pag = can_pag;
   }

   public Integer getInd_pag() {
      return this.ind_pag;
   }

   public void setInd_pag(Integer ind_pag) {
      this.ind_pag = ind_pag;
   }

   public Double getAcumulado() {
      return this.acumulado;
   }

   public void setAcumulado(Double acumulado) {
      this.acumulado = acumulado;
   }

   public Double[] getTotal_gastos_mes() {
      return this.total_gastos_mes;
   }

   public void setTotal_gastos_mes(Double[] total_gastos_mes) {
      this.total_gastos_mes = total_gastos_mes;
   }

   public List<Double[]> getPorcentaje_cc() {
      return this.porcentaje_cc;
   }

   public void setPorcentaje_cc(List<Double[]> porcentaje_cc) {
      this.porcentaje_cc = porcentaje_cc;
   }

   public Double[] getTotal_mesames_hijos() {
      return this.total_mesames_hijos;
   }

   public void setTotal_mesames_hijos(Double[] total_mesames_hijos) {
      this.total_mesames_hijos = total_mesames_hijos;
   }

   public List<_Cuenta> getLscuenta() {
      return this.lscuenta;
   }

   public void setLscuenta(List<_Cuenta> lscuenta) {
      this.lscuenta = lscuenta;
   }

   public Integer getLongi_entre_cc4() {
      return this.longi_entre_cc4;
   }

   public void setLongi_entre_cc4(Integer longi_entre_cc4) {
      this.longi_entre_cc4 = longi_entre_cc4;
   }

   public Integer getLongi_entre_cc3() {
      return this.longi_entre_cc3;
   }

   public void setLongi_entre_cc3(Integer longi_entre_cc3) {
      this.longi_entre_cc3 = longi_entre_cc3;
   }

   public Integer getLongi_entre_cc2() {
      return this.longi_entre_cc2;
   }

   public void setLongi_entre_cc2(Integer longi_entre_cc2) {
      this.longi_entre_cc2 = longi_entre_cc2;
   }

   public Integer getId_centro_costo_nvlsuperior() {
      return this.id_centro_costo_nvlsuperior;
   }

   public void setId_centro_costo_nvlsuperior(Integer id_centro_costo_nvlsuperior) {
      this.id_centro_costo_nvlsuperior = id_centro_costo_nvlsuperior;
   }

   public String getCodigo_tipo_cc() {
      return this.codigo_tipo_cc;
   }

   public void setCodigo_tipo_cc(String codigo_tipo_cc) {
      this.codigo_tipo_cc = codigo_tipo_cc;
   }

   public List<_Cuenta> getLsCuentas() {
      return this.lsCuentas;
   }

   public void setLsCuentas(List<_Cuenta> lsCuentas) {
      this.lsCuentas = lsCuentas;
   }

   public List<Periodo> getLsPeriodos() {
      return this.lsPeriodos;
   }

   public void setLsPeriodos(List<Periodo> lsPeriodos) {
      this.lsPeriodos = lsPeriodos;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public String getCodigo_flujo() {
      return this.codigo_flujo;
   }

   public void setCodigo_flujo(String codigo_flujo) {
      this.codigo_flujo = codigo_flujo;
   }

   public List<_Centro_Costo_Cuenta> getLsCuentaIngreso() {
      return this.lsCuentaIngreso;
   }

   public void setLsCuentaIngreso(List<_Centro_Costo_Cuenta> lsCuentaIngreso) {
      this.lsCuentaIngreso = lsCuentaIngreso;
   }

   public List<_Centro_Costo_Cuenta> getLsCuentaEgreso() {
      return this.lsCuentaEgreso;
   }

   public void setLsCuentaEgreso(List<_Centro_Costo_Cuenta> lsCuentaEgreso) {
      this.lsCuentaEgreso = lsCuentaEgreso;
   }

   public _Centro_Costo_Cuenta getCentro_costos_cuentas() {
      return this.centro_costos_cuentas;
   }

   public void setCentro_costos_cuentas(_Centro_Costo_Cuenta centro_costos_cuentas) {
      this.centro_costos_cuentas = centro_costos_cuentas;
   }

   public Boolean getExiste() {
      return this.existe;
   }

   public void setExiste(Boolean existe) {
      this.existe = existe;
   }

   public String getCod_tipo_cuenta() {
      return this.cod_tipo_cuenta;
   }

   public void setCod_tipo_cuenta(String cod_tipo_cuenta) {
      this.cod_tipo_cuenta = cod_tipo_cuenta;
   }

   public Integer getNivelesPadre() {
      return this.nivelesPadre;
   }

   public void setNivelesPadre(Integer nivelesPadre) {
      this.nivelesPadre = nivelesPadre;
   }

   public boolean isUltimoNivel() {
      return this.ultimoNivel;
   }

   public void setUltimoNivel(boolean ultimoNivel) {
      this.ultimoNivel = ultimoNivel;
   }

   public Double[] getTotal_meses() {
      return this.total_meses;
   }

   public void setTotal_meses(Double[] total_meses) {
      this.total_meses = total_meses;
   }

   public List<__DocumentoGemp> getLsDocumentoGemp() {
      return this.lsDocumentoGemp;
   }

   public void setLsDocumentoGemp(List<__DocumentoGemp> lsDocumentoGemp) {
      this.lsDocumentoGemp = lsDocumentoGemp;
   }

   public Double[] getTotal_mesames() {
      return this.total_mesames;
   }

   public void setTotal_mesames(Double[] total_mesames) {
      this.total_mesames = total_mesames;
   }

   public _Cuenta getCuenta() {
      return this.cuenta;
   }

   public void setCuenta(_Cuenta cuenta) {
      this.cuenta = cuenta;
   }

   public Integer getFiltro_tipo_centro_de_costo1() {
      return this.filtro_tipo_centro_de_costo1;
   }

   public void setFiltro_tipo_centro_de_costo1(Integer filtro_tipo_centro_de_costo1) {
      this.filtro_tipo_centro_de_costo1 = filtro_tipo_centro_de_costo1;
   }

   public Integer getFiltro_tipo_centro_de_costo2() {
      return this.filtro_tipo_centro_de_costo2;
   }

   public void setFiltro_tipo_centro_de_costo2(Integer filtro_tipo_centro_de_costo2) {
      this.filtro_tipo_centro_de_costo2 = filtro_tipo_centro_de_costo2;
   }

   public Integer getFiltro_tipo_centro_de_costo3() {
      return this.filtro_tipo_centro_de_costo3;
   }

   public void setFiltro_tipo_centro_de_costo3(Integer filtro_tipo_centro_de_costo3) {
      this.filtro_tipo_centro_de_costo3 = filtro_tipo_centro_de_costo3;
   }

   public Integer getFiltro_tipo_centro_de_costo4() {
      return this.filtro_tipo_centro_de_costo4;
   }

   public void setFiltro_tipo_centro_de_costo4(Integer filtro_tipo_centro_de_costo4) {
      this.filtro_tipo_centro_de_costo4 = filtro_tipo_centro_de_costo4;
   }

   public Integer getFiltro_tipo_centro_de_costo5() {
      return this.filtro_tipo_centro_de_costo5;
   }

   public void setFiltro_tipo_centro_de_costo5(Integer filtro_tipo_centro_de_costo5) {
      this.filtro_tipo_centro_de_costo5 = filtro_tipo_centro_de_costo5;
   }

   public Integer getFiltro_tipo_centro_de_costo6() {
      return this.filtro_tipo_centro_de_costo6;
   }

   public void setFiltro_tipo_centro_de_costo6(Integer filtro_tipo_centro_de_costo6) {
      this.filtro_tipo_centro_de_costo6 = filtro_tipo_centro_de_costo6;
   }

   public Integer getFiltro_tipo_centro_de_costo7() {
      return this.filtro_tipo_centro_de_costo7;
   }

   public void setFiltro_tipo_centro_de_costo7(Integer filtro_tipo_centro_de_costo7) {
      this.filtro_tipo_centro_de_costo7 = filtro_tipo_centro_de_costo7;
   }

   public String getTipoComportamiento() {
      return this.tipoComportamiento;
   }

   public void setTipoComportamiento(String tipoComportamiento) {
      this.tipoComportamiento = tipoComportamiento;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public _Tipo_Centro_Costo getTipoCentroCosto() {
      return this.tipoCentroCosto;
   }

   public void setTipoCentroCosto(_Tipo_Centro_Costo tipoCentroCosto) {
      this.tipoCentroCosto = tipoCentroCosto;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public Integer getId_tipo_centro_costo() {
      return this.id_tipo_centro_costo;
   }

   public void setId_tipo_centro_costo(Integer id_tipo_centro_costo) {
      this.id_tipo_centro_costo = id_tipo_centro_costo;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public String getNombre() {
      return this.nombre;
   }

   public void setNombre(String nombre) {
      this.nombre = nombre;
   }

   public Integer getNiveles() {
      return this.niveles;
   }

   public void setNiveles(Integer niveles) {
      this.niveles = niveles;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public List<_Centro_Costo> getLscentro_costo2() {
      return this.lscentro_costo2;
   }

   public void setLscentro_costo2(List<_Centro_Costo> lscentro_costo2) {
      this.lscentro_costo2 = lscentro_costo2;
   }

   public List<_Centro_Costo> getLscentro_costo3() {
      return this.lscentro_costo3;
   }

   public void setLscentro_costo3(List<_Centro_Costo> lscentro_costo3) {
      this.lscentro_costo3 = lscentro_costo3;
   }

   public List<_Centro_Costo> getLscentro_costo4() {
      return this.lscentro_costo4;
   }

   public void setLscentro_costo4(List<_Centro_Costo> lscentro_costo4) {
      this.lscentro_costo4 = lscentro_costo4;
   }

   public Integer getId_centro_costo_2() {
      return this.id_centro_costo_2;
   }

   public void setId_centro_costo_2(Integer id_centro_costo_2) {
      this.id_centro_costo_2 = id_centro_costo_2;
   }

   public Integer getId_centro_costo_3() {
      return this.id_centro_costo_3;
   }

   public void setId_centro_costo_3(Integer id_centro_costo_3) {
      this.id_centro_costo_3 = id_centro_costo_3;
   }

   public Integer getId_centro_costo_4() {
      return this.id_centro_costo_4;
   }

   public void setId_centro_costo_4(Integer id_centro_costo_4) {
      this.id_centro_costo_4 = id_centro_costo_4;
   }
}
