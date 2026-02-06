package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class _Ingreso extends Pagination {
   private Integer id_ingreso;
   private Integer id_empresa;
   private __DocumentoGemp documento;
   private String cuenta_ingreso;
   private String tipo_cobro;
   private String cobro;
   private String cuenta_numero;
   private Timestamp fecha_estimada_cobro;
   private Timestamp fecha_real_cobro;
   private String descripcion;
   private Integer id_centro_costo;
   private List<FechaPago> lsFechasEstimadas;
   private Date fecha_real_cobro_dat;
   private Date fecha_estimada_cobro_dat;
   private Integer dias_pendientes;
   private Timestamp primera_fecha_programada;
   private Double monto_dolares;
   private Integer can_pag;
   private Integer ind_pag;
   private Integer total_registros;
   private String razon_social;
   private String serie_comprobante;
   private String nro_comprobante;

   public String getSerie_comprobante() {
      return this.serie_comprobante;
   }

   public void setSerie_comprobante(String serie_comprobante) {
      this.serie_comprobante = serie_comprobante;
   }

   public String getNro_comprobante() {
      return this.nro_comprobante;
   }

   public void setNro_comprobante(String nro_comprobante) {
      this.nro_comprobante = nro_comprobante;
   }

   public String getRazon_social() {
      return this.razon_social;
   }

   public void setRazon_social(String razon_social) {
      this.razon_social = razon_social;
   }

   public Integer getTotal_registros() {
      return this.total_registros;
   }

   public void setTotal_registros(Integer total_registros) {
      this.total_registros = total_registros;
   }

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

   public Double getMonto_dolares() {
      return this.monto_dolares;
   }

   public void setMonto_dolares(Double monto_dolares) {
      this.monto_dolares = monto_dolares;
   }

   public Timestamp getPrimera_fecha_programada() {
      return this.primera_fecha_programada;
   }

   public void setPrimera_fecha_programada(Timestamp primera_fecha_programada) {
      this.primera_fecha_programada = primera_fecha_programada;
   }

   public Integer getDias_pendientes() {
      return this.dias_pendientes;
   }

   public void setDias_pendientes(Integer dias_pendientes) {
      this.dias_pendientes = dias_pendientes;
   }

   public Date getFecha_estimada_cobro_dat() {
      return this.fecha_estimada_cobro_dat;
   }

   public void setFecha_estimada_cobro_dat(Date fecha_estimada_cobro_dat) {
      this.fecha_estimada_cobro_dat = fecha_estimada_cobro_dat;
   }

   public Date getFecha_real_cobro_dat() {
      return this.fecha_real_cobro_dat;
   }

   public void setFecha_real_cobro_dat(Date fecha_real_cobro_dat) {
      this.fecha_real_cobro_dat = fecha_real_cobro_dat;
   }

   public List<FechaPago> getLsFechasEstimadas() {
      return this.lsFechasEstimadas;
   }

   public void setLsFechasEstimadas(List<FechaPago> lsFechasEstimadas) {
      this.lsFechasEstimadas = lsFechasEstimadas;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public String getCuenta_ingreso() {
      return this.cuenta_ingreso;
   }

   public void setCuenta_ingreso(String cuenta_ingreso) {
      this.cuenta_ingreso = cuenta_ingreso;
   }

   public String getTipo_cobro() {
      return this.tipo_cobro;
   }

   public void setTipo_cobro(String tipo_cobro) {
      this.tipo_cobro = tipo_cobro;
   }

   public String getCobro() {
      return this.cobro;
   }

   public void setCobro(String cobro) {
      this.cobro = cobro;
   }

   public String getCuenta_numero() {
      return this.cuenta_numero;
   }

   public void setCuenta_numero(String cuenta_numero) {
      this.cuenta_numero = cuenta_numero;
   }

   public Timestamp getFecha_estimada_cobro() {
      return this.fecha_estimada_cobro;
   }

   public void setFecha_estimada_cobro(Timestamp fecha_estimada_cobro) {
      this.fecha_estimada_cobro = fecha_estimada_cobro;
   }

   public Timestamp getFecha_real_cobro() {
      return this.fecha_real_cobro;
   }

   public void setFecha_real_cobro(Timestamp fecha_real_cobro) {
      this.fecha_real_cobro = fecha_real_cobro;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public __DocumentoGemp getDocumento() {
      return this.documento;
   }

   public void setDocumento(__DocumentoGemp documento) {
      this.documento = documento;
   }

   public Integer getId_ingreso() {
      return this.id_ingreso;
   }

   public void setId_ingreso(Integer id_ingreso) {
      this.id_ingreso = id_ingreso;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }
}
