package com.ptech.gemp.domain;

import java.sql.Timestamp;
import java.util.Date;
import java.util.List;

public class __DocumentoGemp {
   private Integer id_documento;
   private Integer id_empresa;
   private String tipo_operacion;
   private double total_percepciones;
   private double total_detracciones;
   private double subtotal_soles;
   private double total_soles;
   private double subtotal_dolares;
   private double total_dolares;
   private double total_igv;
   private Timestamp fecha_documento;
   private String cod_tipo_documento;
   private String cod_moneda;
   private String serie_comprobante;
   private String nro_comprobante;
   private Integer estado_pagado;
   private Double tipo_cambio;
   private String descripcion;
   private Integer id_ingreso;
   private Integer id_egreso;
   private Integer id_cliente;
   private Double monto_detraccion;
   private Double monto_percepcion;
   private Double monto_igv;
   private Timestamp fecha_pago_detraccion;
   private List<__Pagos_documento> lsPagos;
   private Double total_pagado;
   private _Clientes cliente = new _Clientes();
   private Integer id_centro_costo;
   private _Ingreso ingreso;
   private _Egreso egreso;
   private _Centro_Costo_Cuenta centro_costo_cuentas;
   private String periodo_anno;
   private String periodo_mes;
   private Integer id_cuenta;
   private Integer centro_costo_nivel;
   private Date fechaSemanaIni;
   private Date fechaSemanaFin;
   private String tipo_comportamiento;
   private Integer id_tipo_centro_costo;
   private List<__Pagos_documento> lspagos_documentos;
   private _Centro_Costo centro_costo;
   private Timestamp fechaFiltroPrimeraSem;
   private Timestamp fechaFiltroUltimaSem;
   private String descripcion_tipodoc;
   private String anio;

   public String getDescripcion_tipodoc() {
      return this.descripcion_tipodoc;
   }

   public void setDescripcion_tipodoc(String descripcion_tipodoc) {
      this.descripcion_tipodoc = descripcion_tipodoc;
   }

   public double getSubtotal_dolares() {
      return this.subtotal_dolares;
   }

   public void setSubtotal_dolares(double subtotal_dolares) {
      this.subtotal_dolares = subtotal_dolares;
   }

   public double getTotal_dolares() {
      return this.total_dolares;
   }

   public void setTotal_dolares(double total_dolares) {
      this.total_dolares = total_dolares;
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

   public String getPeriodo_mes() {
      return this.periodo_mes;
   }

   public void setPeriodo_mes(String periodo_mes) {
      this.periodo_mes = periodo_mes;
   }

   public List<__Pagos_documento> getLspagos_documentos() {
      return this.lspagos_documentos;
   }

   public void setLspagos_documentos(List<__Pagos_documento> lspagos_documentos) {
      this.lspagos_documentos = lspagos_documentos;
   }

   public Integer getId_tipo_centro_costo() {
      return this.id_tipo_centro_costo;
   }

   public void setId_tipo_centro_costo(Integer id_tipo_centro_costo) {
      this.id_tipo_centro_costo = id_tipo_centro_costo;
   }

   public String getTipo_comportamiento() {
      return this.tipo_comportamiento;
   }

   public void setTipo_comportamiento(String tipo_comportamiento) {
      this.tipo_comportamiento = tipo_comportamiento;
   }

   public Date getFechaSemanaIni() {
      return this.fechaSemanaIni;
   }

   public void setFechaSemanaIni(Date fechaSemanaIni) {
      this.fechaSemanaIni = fechaSemanaIni;
   }

   public Date getFechaSemanaFin() {
      return this.fechaSemanaFin;
   }

   public void setFechaSemanaFin(Date fechaSemanaFin) {
      this.fechaSemanaFin = fechaSemanaFin;
   }

   public Integer getId_cuenta() {
      return this.id_cuenta;
   }

   public void setId_cuenta(Integer id_cuenta) {
      this.id_cuenta = id_cuenta;
   }

   public Integer getCentro_costo_nivel() {
      return this.centro_costo_nivel;
   }

   public void setCentro_costo_nivel(Integer centro_costo_nivel) {
      this.centro_costo_nivel = centro_costo_nivel;
   }

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public _Centro_Costo_Cuenta getCentro_costo_cuentas() {
      return this.centro_costo_cuentas;
   }

   public void setCentro_costo_cuentas(_Centro_Costo_Cuenta centro_costo_cuentas) {
      this.centro_costo_cuentas = centro_costo_cuentas;
   }

   public Integer getId_centro_costo() {
      return this.id_centro_costo;
   }

   public void setId_centro_costo(Integer id_centro_costo) {
      this.id_centro_costo = id_centro_costo;
   }

   public _Ingreso getIngreso() {
      return this.ingreso;
   }

   public void setIngreso(_Ingreso ingreso) {
      this.ingreso = ingreso;
   }

   public _Egreso getEgreso() {
      return this.egreso;
   }

   public void setEgreso(_Egreso egreso) {
      this.egreso = egreso;
   }

   public _Clientes getCliente() {
      return this.cliente;
   }

   public void setCliente(_Clientes cliente) {
      this.cliente = cliente;
   }

   public List<__Pagos_documento> getLsPagos() {
      return this.lsPagos;
   }

   public void setLsPagos(List<__Pagos_documento> lsPagos) {
      this.lsPagos = lsPagos;
   }

   public Double getTotal_pagado() {
      return this.total_pagado;
   }

   public void setTotal_pagado(Double total_pagado) {
      this.total_pagado = total_pagado;
   }

   public Double getMonto_igv() {
      return this.monto_igv;
   }

   public void setMonto_igv(Double monto_igv) {
      this.monto_igv = monto_igv;
   }

   public Double getMonto_detraccion() {
      return this.monto_detraccion;
   }

   public void setMonto_detraccion(Double monto_detraccion) {
      this.monto_detraccion = monto_detraccion;
   }

   public Double getMonto_percepcion() {
      return this.monto_percepcion;
   }

   public void setMonto_percepcion(Double monto_percepcion) {
      this.monto_percepcion = monto_percepcion;
   }

   public Timestamp getFecha_pago_detraccion() {
      return this.fecha_pago_detraccion;
   }

   public void setFecha_pago_detraccion(Timestamp fecha_pago_detraccion) {
      this.fecha_pago_detraccion = fecha_pago_detraccion;
   }

   public Integer getId_documento() {
      return this.id_documento;
   }

   public void setId_documento(Integer id_documento) {
      this.id_documento = id_documento;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getTipo_operacion() {
      return this.tipo_operacion;
   }

   public void setTipo_operacion(String tipo_operacion) {
      this.tipo_operacion = tipo_operacion;
   }

   public double getTotal_percepciones() {
      return this.total_percepciones;
   }

   public void setTotal_percepciones(double total_percepciones) {
      this.total_percepciones = total_percepciones;
   }

   public double getTotal_detracciones() {
      return this.total_detracciones;
   }

   public void setTotal_detracciones(double total_detracciones) {
      this.total_detracciones = total_detracciones;
   }

   public double getSubtotal_soles() {
      return this.subtotal_soles;
   }

   public void setSubtotal_soles(double subtotal_soles) {
      this.subtotal_soles = subtotal_soles;
   }

   public double getTotal_soles() {
      return this.total_soles;
   }

   public void setTotal_soles(double total_soles) {
      this.total_soles = total_soles;
   }

   public double getTotal_igv() {
      return this.total_igv;
   }

   public void setTotal_igv(double total_igv) {
      this.total_igv = total_igv;
   }

   public Timestamp getFecha_documento() {
      return this.fecha_documento;
   }

   public void setFecha_documento(Timestamp fecha_documento) {
      this.fecha_documento = fecha_documento;
   }

   public String getCod_tipo_documento() {
      return this.cod_tipo_documento;
   }

   public void setCod_tipo_documento(String cod_tipo_documento) {
      this.cod_tipo_documento = cod_tipo_documento;
   }

   public String getCod_moneda() {
      return this.cod_moneda;
   }

   public void setCod_moneda(String cod_moneda) {
      this.cod_moneda = cod_moneda;
   }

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

   public Integer getEstado_pagado() {
      return this.estado_pagado;
   }

   public void setEstado_pagado(Integer estado_pagado) {
      this.estado_pagado = estado_pagado;
   }

   public Double getTipo_cambio() {
      return this.tipo_cambio;
   }

   public void setTipo_cambio(Double tipo_cambio) {
      this.tipo_cambio = tipo_cambio;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public Integer getId_ingreso() {
      return this.id_ingreso;
   }

   public void setId_ingreso(Integer id_ingreso) {
      this.id_ingreso = id_ingreso;
   }

   public Integer getId_egreso() {
      return this.id_egreso;
   }

   public void setId_egreso(Integer id_egreso) {
      this.id_egreso = id_egreso;
   }

   public Integer getId_cliente() {
      return this.id_cliente;
   }

   public void setId_cliente(Integer id_cliente) {
      this.id_cliente = id_cliente;
   }

   public _Centro_Costo getCentro_costo() {
      return this.centro_costo;
   }

   public void setCentro_costo(_Centro_Costo centro_costo) {
      this.centro_costo = centro_costo;
   }

   public String getAnio() {
      return this.anio;
   }

   public void setAnio(String anio) {
      this.anio = anio;
   }
}
