package com.ptech.gemp.domain;

import java.sql.Timestamp;
import java.util.List;

public class _DocumentoCpe {
   private Integer id_documento;
   private Integer id_empresa;
   private String tipo_operacion;
   private double total_percepciones;
   private double total_detracciones;
   private double subtotal_soles;
   private double total_soles;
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
   private double total_gravadas;
   private double total_inafecta;
   private double total_exoneradas;
   private double total_gratuitas;
   private double total_bonificaciones;
   private double total_descuento;
   private double por_igv;
   private double total_isc;
   private double total_otr_imp;
   private double total;
   private double sub_total;
   private String total_letras;
   private String nro_guia_remision;
   private Timestamp fecha_vto;
   private String nro_documento_cliente;
   private String razon_social_cliente;
   private String tipo_documento_cliente;
   private String cod_ubigeo_cliente;
   private String departamento_cliente;
   private String provincia_cliente;
   private String distrito_cliente;
   private String ciudad_cliente;
   private String cod_pais_cliente;
   private String nro_documento_empresa;
   private String nombre_comercial_empresa;
   private String nro_doc_cliente;
   private String tipo_documento_empresa;
   private String nombre_comercial_cliente;
   private String codigo_ubigeo_empresa;
   private String direccion_empresa;
   private String departamento_empresa;
   private String provincia_empresa;
   private String distrito_empresa;
   private String codigo_pais_empresa;
   private String razon_social_empresa;
   private int tipo_proceso;
   private String cod_guia_remision;
   private String nro_otr_comprobante;
   private String cod_otr_comprobante;
   private String tipo_comprobante_modifica;
   private String nro_documento_modifica;
   private String cod_tipo_motivo;
   private String descipcion_motivo;
   private String fecha_referencia;
   private String fecha_baja;
   private String motivo_baja;
   private String nota_guia;
   private String cod_motivo_traslado;
   private String descipcion_motivo_traslado;
   private String cod_und_peso_bruto;
   public double peso_bruto;
   private int total_bultos;
   private String cod_modalidad_traslado;
   private String fecha_inicio_traslado;
   private String nro_documento_transportista;
   private String razon_social_transportista;
   private String tipo_documento_transportista;
   private String placa_vehiculo;
   private String cod_tipo_doc_chofer;
   private String nro_doc_chofer;
   private String placa_carreta;
   private String cod_ubigeo_destino;
   private String direccion_destino;
   private String cod_ubigeo_origen;
   private String direccion_origen;
   private String guia_referencia_anu;
   private String cod_tipo_guia_refanu;
   private String fecha_registro;
   private int id_cliente_cpe;
   private String cod_ubigeo_empresa;
   private String zona_urbanizacion_empresa;
   private String cod_pais_empresa;
   private String tipo_documento_proveedor;
   private String nro_documento_proveedor;
   private String nombre_comercial_proveedor;
   private String direccion_proveedor;
   private String cod_ubigeo_proveedor;
   private String zona_urbanizacion_proveedor;
   private String ciudad_proveedor;
   private String departamento_proveedor;
   private String provincia_proveedor;
   private String distrito_proveedor;
   private String pais_proveedor;
   private String razon_social_proveedor;
   private String tipo_retencion;
   private double porcentaje_retencion;
   private String nota;
   private String moneda;
   private double total_retencion;
   private double neto_retencion;
   private String cod_respuesta_sunat;
   private String descripcion_sunat;
   private String hash_cpe;
   private String hash_cdr;
   private int tipo;
   private String correo;
   List<_DocumentoCpe_DetalleBean> detalle;
   private String ruc_empresaEmisora;
   private String userSol_empresaEmisora;
   private String passSol_empresaEmisora;
   private String passFirma_empresaEmisora;
   List<_CpeGuiaRemisionDetalleBean> detalle_Guia;
   private String observacion;
   private Integer estado;
   private _Clientes clientes;
   private String dirDocumentoEmpresaEmisora;
   private _Company company;
   private Integer id_usuario;
   private Double porcentaje_descuento;
   private String asunto;

   public Integer getId_egreso() {
      return this.id_egreso;
   }

   public void setId_egreso(Integer id_egreso) {
      this.id_egreso = id_egreso;
   }

   public Integer getId_ingreso() {
      return this.id_ingreso;
   }

   public void setId_ingreso(Integer id_ingreso) {
      this.id_ingreso = id_ingreso;
   }

   public String getMotivo_baja() {
      return this.motivo_baja;
   }

   public void setMotivo_baja(String motivo_baja) {
      this.motivo_baja = motivo_baja;
   }

   public Integer getId_documento() {
      return this.id_documento;
   }

   public void setId_documento(Integer id_documento) {
      this.id_documento = id_documento;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getFecha_registro() {
      return this.fecha_registro;
   }

   public void setFecha_registro(String fecha_registro) {
      this.fecha_registro = fecha_registro;
   }

   public int getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(int id_empresa) {
      this.id_empresa = id_empresa;
   }

   public int getId_cliente_cpe() {
      return this.id_cliente_cpe;
   }

   public void setId_cliente_cpe(int id_cliente_cpe) {
      this.id_cliente_cpe = id_cliente_cpe;
   }

   public String getCod_ubigeo_empresa() {
      return this.cod_ubigeo_empresa;
   }

   public void setCod_ubigeo_empresa(String cod_ubigeo_empresa) {
      this.cod_ubigeo_empresa = cod_ubigeo_empresa;
   }

   public String getZona_urbanizacion_empresa() {
      return this.zona_urbanizacion_empresa;
   }

   public void setZona_urbanizacion_empresa(String zona_urbanizacion_empresa) {
      this.zona_urbanizacion_empresa = zona_urbanizacion_empresa;
   }

   public String getCod_pais_empresa() {
      return this.cod_pais_empresa;
   }

   public void setCod_pais_empresa(String cod_pais_empresa) {
      this.cod_pais_empresa = cod_pais_empresa;
   }

   public String getTipo_documento_proveedor() {
      return this.tipo_documento_proveedor;
   }

   public void setTipo_documento_proveedor(String tipo_documento_proveedor) {
      this.tipo_documento_proveedor = tipo_documento_proveedor;
   }

   public String getNro_documento_proveedor() {
      return this.nro_documento_proveedor;
   }

   public void setNro_documento_proveedor(String nro_documento_proveedor) {
      this.nro_documento_proveedor = nro_documento_proveedor;
   }

   public String getNombre_comercial_proveedor() {
      return this.nombre_comercial_proveedor;
   }

   public void setNombre_comercial_proveedor(String nombre_comercial_proveedor) {
      this.nombre_comercial_proveedor = nombre_comercial_proveedor;
   }

   public String getDireccion_proveedor() {
      return this.direccion_proveedor;
   }

   public void setDireccion_proveedor(String direccion_proveedor) {
      this.direccion_proveedor = direccion_proveedor;
   }

   public String getCod_ubigeo_proveedor() {
      return this.cod_ubigeo_proveedor;
   }

   public void setCod_ubigeo_proveedor(String cod_ubigeo_proveedor) {
      this.cod_ubigeo_proveedor = cod_ubigeo_proveedor;
   }

   public String getZona_urbanizacion_proveedor() {
      return this.zona_urbanizacion_proveedor;
   }

   public void setZona_urbanizacion_proveedor(String zona_urbanizacion_proveedor) {
      this.zona_urbanizacion_proveedor = zona_urbanizacion_proveedor;
   }

   public String getCiudad_proveedor() {
      return this.ciudad_proveedor;
   }

   public void setCiudad_proveedor(String ciudad_proveedor) {
      this.ciudad_proveedor = ciudad_proveedor;
   }

   public String getDepartamento_proveedor() {
      return this.departamento_proveedor;
   }

   public void setDepartamento_proveedor(String departamento_proveedor) {
      this.departamento_proveedor = departamento_proveedor;
   }

   public String getProvincia_proveedor() {
      return this.provincia_proveedor;
   }

   public void setProvincia_proveedor(String provincia_proveedor) {
      this.provincia_proveedor = provincia_proveedor;
   }

   public String getDistrito_proveedor() {
      return this.distrito_proveedor;
   }

   public void setDistrito_proveedor(String distrito_proveedor) {
      this.distrito_proveedor = distrito_proveedor;
   }

   public String getPais_proveedor() {
      return this.pais_proveedor;
   }

   public void setPais_proveedor(String pais_proveedor) {
      this.pais_proveedor = pais_proveedor;
   }

   public String getRazon_social_proveedor() {
      return this.razon_social_proveedor;
   }

   public void setRazon_social_proveedor(String razon_social_proveedor) {
      this.razon_social_proveedor = razon_social_proveedor;
   }

   public String getTipo_retencion() {
      return this.tipo_retencion;
   }

   public void setTipo_retencion(String tipo_retencion) {
      this.tipo_retencion = tipo_retencion;
   }

   public double getPorcentaje_retencion() {
      return this.porcentaje_retencion;
   }

   public void setPorcentaje_retencion(double porcentaje_retencion) {
      this.porcentaje_retencion = porcentaje_retencion;
   }

   public String getNota() {
      return this.nota;
   }

   public void setNota(String nota) {
      this.nota = nota;
   }

   public String getMoneda() {
      return this.moneda;
   }

   public void setMoneda(String moneda) {
      this.moneda = moneda;
   }

   public double getTotal_retencion() {
      return this.total_retencion;
   }

   public void setTotal_retencion(double total_retencion) {
      this.total_retencion = total_retencion;
   }

   public double getNeto_retencion() {
      return this.neto_retencion;
   }

   public void setNeto_retencion(double neto_retencion) {
      this.neto_retencion = neto_retencion;
   }

   public String getCod_respuesta_sunat() {
      return this.cod_respuesta_sunat;
   }

   public void setCod_respuesta_sunat(String cod_respuesta_sunat) {
      this.cod_respuesta_sunat = cod_respuesta_sunat;
   }

   public String getDescripcion_sunat() {
      return this.descripcion_sunat;
   }

   public void setDescripcion_sunat(String descripcion_sunat) {
      this.descripcion_sunat = descripcion_sunat;
   }

   public String getHash_cpe() {
      return this.hash_cpe;
   }

   public void setHash_cpe(String hash_cpe) {
      this.hash_cpe = hash_cpe;
   }

   public String getHash_cdr() {
      return this.hash_cdr;
   }

   public void setHash_cdr(String hash_cdr) {
      this.hash_cdr = hash_cdr;
   }

   public int getTipo() {
      return this.tipo;
   }

   public void setTipo(int tipo) {
      this.tipo = tipo;
   }

   public String getCorreo() {
      return this.correo;
   }

   public void setCorreo(String correo) {
      this.correo = correo;
   }

   public String getGuia_referencia_anu() {
      return this.guia_referencia_anu;
   }

   public void setGuia_referencia_anu(String guia_referencia_anu) {
      this.guia_referencia_anu = guia_referencia_anu;
   }

   public String getCod_tipo_guia_refanu() {
      return this.cod_tipo_guia_refanu;
   }

   public void setCod_tipo_guia_refanu(String cod_tipo_guia_refanu) {
      this.cod_tipo_guia_refanu = cod_tipo_guia_refanu;
   }

   public String getCod_modalidad_traslado() {
      return this.cod_modalidad_traslado;
   }

   public void setCod_modalidad_traslado(String cod_modalidad_traslado) {
      this.cod_modalidad_traslado = cod_modalidad_traslado;
   }

   public String getFecha_inicio_traslado() {
      return this.fecha_inicio_traslado;
   }

   public void setFecha_inicio_traslado(String fecha_inicio_traslado) {
      this.fecha_inicio_traslado = fecha_inicio_traslado;
   }

   public String getNro_documento_transportista() {
      return this.nro_documento_transportista;
   }

   public void setNro_documento_transportista(String nro_documento_transportista) {
      this.nro_documento_transportista = nro_documento_transportista;
   }

   public String getRazon_social_transportista() {
      return this.razon_social_transportista;
   }

   public void setRazon_social_transportista(String razon_social_transportista) {
      this.razon_social_transportista = razon_social_transportista;
   }

   public String getTipo_documento_transportista() {
      return this.tipo_documento_transportista;
   }

   public void setTipo_documento_transportista(String tipo_documento_transportista) {
      this.tipo_documento_transportista = tipo_documento_transportista;
   }

   public String getPlaca_vehiculo() {
      return this.placa_vehiculo;
   }

   public void setPlaca_vehiculo(String placa_vehiculo) {
      this.placa_vehiculo = placa_vehiculo;
   }

   public String getCod_tipo_doc_chofer() {
      return this.cod_tipo_doc_chofer;
   }

   public void setCod_tipo_doc_chofer(String cod_tipo_doc_chofer) {
      this.cod_tipo_doc_chofer = cod_tipo_doc_chofer;
   }

   public String getNro_doc_chofer() {
      return this.nro_doc_chofer;
   }

   public void setNro_doc_chofer(String nro_doc_chofer) {
      this.nro_doc_chofer = nro_doc_chofer;
   }

   public String getPlaca_carreta() {
      return this.placa_carreta;
   }

   public void setPlaca_carreta(String placa_carreta) {
      this.placa_carreta = placa_carreta;
   }

   public String getCod_ubigeo_destino() {
      return this.cod_ubigeo_destino;
   }

   public void setCod_ubigeo_destino(String cod_ubigeo_destino) {
      this.cod_ubigeo_destino = cod_ubigeo_destino;
   }

   public String getDireccion_destino() {
      return this.direccion_destino;
   }

   public void setDireccion_destino(String direccion_destino) {
      this.direccion_destino = direccion_destino;
   }

   public String getCod_ubigeo_origen() {
      return this.cod_ubigeo_origen;
   }

   public void setCod_ubigeo_origen(String cod_ubigeo_origen) {
      this.cod_ubigeo_origen = cod_ubigeo_origen;
   }

   public String getDireccion_origen() {
      return this.direccion_origen;
   }

   public void setDireccion_origen(String direccion_origen) {
      this.direccion_origen = direccion_origen;
   }

   public String getCod_motivo_traslado() {
      return this.cod_motivo_traslado;
   }

   public void setCod_motivo_traslado(String cod_motivo_traslado) {
      this.cod_motivo_traslado = cod_motivo_traslado;
   }

   public String getDescipcion_motivo_traslado() {
      return this.descipcion_motivo_traslado;
   }

   public void setDescipcion_motivo_traslado(String descipcion_motivo_traslado) {
      this.descipcion_motivo_traslado = descipcion_motivo_traslado;
   }

   public String getCod_und_peso_bruto() {
      return this.cod_und_peso_bruto;
   }

   public void setCod_und_peso_bruto(String cod_und_peso_bruto) {
      this.cod_und_peso_bruto = cod_und_peso_bruto;
   }

   public double getPeso_bruto() {
      return this.peso_bruto;
   }

   public void setPeso_bruto(double peso_bruto) {
      this.peso_bruto = peso_bruto;
   }

   public int getTotal_bultos() {
      return this.total_bultos;
   }

   public void setTotal_bultos(int total_bultos) {
      this.total_bultos = total_bultos;
   }

   public String getNota_guia() {
      return this.nota_guia;
   }

   public void setNota_guia(String nota_guia) {
      this.nota_guia = nota_guia;
   }

   public String getCod_pais_cliente() {
      return this.cod_pais_cliente;
   }

   public void setCod_pais_cliente(String cod_pais_cliente) {
      this.cod_pais_cliente = cod_pais_cliente;
   }

   public String getNro_documento_empresa() {
      return this.nro_documento_empresa;
   }

   public void setNro_documento_empresa(String nro_documento_empresa) {
      this.nro_documento_empresa = nro_documento_empresa;
   }

   public String getNombre_comercial_empresa() {
      return this.nombre_comercial_empresa;
   }

   public void setNombre_comercial_empresa(String nombre_comercial_empresa) {
      this.nombre_comercial_empresa = nombre_comercial_empresa;
   }

   public String getTipo_operacion() {
      return this.tipo_operacion;
   }

   public void setTipo_operacion(String tipo_operacion) {
      this.tipo_operacion = tipo_operacion;
   }

   public double getTotal_gravadas() {
      return this.total_gravadas;
   }

   public void setTotal_gravadas(double total_gravadas) {
      this.total_gravadas = total_gravadas;
   }

   public double getTotal_inafecta() {
      return this.total_inafecta;
   }

   public void setTotal_inafecta(double total_inafecta) {
      this.total_inafecta = total_inafecta;
   }

   public double getTotal_exoneradas() {
      return this.total_exoneradas;
   }

   public void setTotal_exoneradas(double total_exoneradas) {
      this.total_exoneradas = total_exoneradas;
   }

   public double getTotal_gratuitas() {
      return this.total_gratuitas;
   }

   public void setTotal_gratuitas(double total_gratuitas) {
      this.total_gratuitas = total_gratuitas;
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

   public double getTotal_bonificaciones() {
      return this.total_bonificaciones;
   }

   public void setTotal_bonificaciones(double total_bonificaciones) {
      this.total_bonificaciones = total_bonificaciones;
   }

   public double getTotal_descuento() {
      return this.total_descuento;
   }

   public void setTotal_descuento(double total_descuento) {
      this.total_descuento = total_descuento;
   }

   public double getSub_total() {
      return this.sub_total;
   }

   public void setSub_total(double sub_total) {
      this.sub_total = sub_total;
   }

   public double getPor_igv() {
      return this.por_igv;
   }

   public void setPor_igv(double por_igv) {
      this.por_igv = por_igv;
   }

   public double getTotal_igv() {
      return this.total_igv;
   }

   public void setTotal_igv(double total_igv) {
      this.total_igv = total_igv;
   }

   public double getTotal_isc() {
      return this.total_isc;
   }

   public void setTotal_isc(double total_isc) {
      this.total_isc = total_isc;
   }

   public double getTotal_otr_imp() {
      return this.total_otr_imp;
   }

   public void setTotal_otr_imp(double total_otr_imp) {
      this.total_otr_imp = total_otr_imp;
   }

   public double getTotal() {
      return this.total;
   }

   public void setTotal(double total) {
      this.total = total;
   }

   public String getTotal_letras() {
      return this.total_letras;
   }

   public void setTotal_letras(String total_letras) {
      this.total_letras = total_letras;
   }

   public String getNro_guia_remision() {
      return this.nro_guia_remision;
   }

   public void setNro_guia_remision(String nro_guia_remision) {
      this.nro_guia_remision = nro_guia_remision;
   }

   public Timestamp getFecha_documento() {
      return this.fecha_documento;
   }

   public void setFecha_documento(Timestamp fecha_documento) {
      this.fecha_documento = fecha_documento;
   }

   public Timestamp getFecha_vto() {
      return this.fecha_vto;
   }

   public void setFecha_vto(Timestamp fecha_vto) {
      this.fecha_vto = fecha_vto;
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

   public String getNro_documento_cliente() {
      return this.nro_documento_cliente;
   }

   public void setNro_documento_cliente(String nro_documento_cliente) {
      this.nro_documento_cliente = nro_documento_cliente;
   }

   public String getRazon_social_cliente() {
      return this.razon_social_cliente;
   }

   public void setRazon_social_cliente(String razon_social_cliente) {
      this.razon_social_cliente = razon_social_cliente;
   }

   public String getTipo_documento_cliente() {
      return this.tipo_documento_cliente;
   }

   public void setTipo_documento_cliente(String tipo_documento_cliente) {
      this.tipo_documento_cliente = tipo_documento_cliente;
   }

   public String getCod_ubigeo_cliente() {
      return this.cod_ubigeo_cliente;
   }

   public void setCod_ubigeo_cliente(String cod_ubigeo_cliente) {
      this.cod_ubigeo_cliente = cod_ubigeo_cliente;
   }

   public String getDepartamento_cliente() {
      return this.departamento_cliente;
   }

   public void setDepartamento_cliente(String departamento_cliente) {
      this.departamento_cliente = departamento_cliente;
   }

   public String getProvincia_cliente() {
      return this.provincia_cliente;
   }

   public void setProvincia_cliente(String provincia_cliente) {
      this.provincia_cliente = provincia_cliente;
   }

   public String getDistrito_cliente() {
      return this.distrito_cliente;
   }

   public void setDistrito_cliente(String distrito_cliente) {
      this.distrito_cliente = distrito_cliente;
   }

   public String getCiudad_cliente() {
      return this.ciudad_cliente;
   }

   public void setCiudad_cliente(String ciudad_cliente) {
      this.ciudad_cliente = ciudad_cliente;
   }

   public String getNro_doc_cliente() {
      return this.nro_doc_cliente;
   }

   public void setNro_doc_cliente(String nro_doc_cliente) {
      this.nro_doc_cliente = nro_doc_cliente;
   }

   public String getTipo_documento_empresa() {
      return this.tipo_documento_empresa;
   }

   public void setTipo_documento_empresa(String tipo_documento_empresa) {
      this.tipo_documento_empresa = tipo_documento_empresa;
   }

   public String getNombre_comercial_cliente() {
      return this.nombre_comercial_cliente;
   }

   public void setNombre_comercial_cliente(String nombre_comercial_cliente) {
      this.nombre_comercial_cliente = nombre_comercial_cliente;
   }

   public String getCodigo_ubigeo_empresa() {
      return this.codigo_ubigeo_empresa;
   }

   public void setCodigo_ubigeo_empresa(String codigo_ubigeo_empresa) {
      this.codigo_ubigeo_empresa = codigo_ubigeo_empresa;
   }

   public String getDireccion_empresa() {
      return this.direccion_empresa;
   }

   public void setDireccion_empresa(String direccion_empresa) {
      this.direccion_empresa = direccion_empresa;
   }

   public String getDepartamento_empresa() {
      return this.departamento_empresa;
   }

   public void setDepartamento_empresa(String departamento_empresa) {
      this.departamento_empresa = departamento_empresa;
   }

   public String getProvincia_empresa() {
      return this.provincia_empresa;
   }

   public void setProvincia_empresa(String provincia_empresa) {
      this.provincia_empresa = provincia_empresa;
   }

   public String getDistrito_empresa() {
      return this.distrito_empresa;
   }

   public void setDistrito_empresa(String distrito_empresa) {
      this.distrito_empresa = distrito_empresa;
   }

   public String getCodigo_pais_empresa() {
      return this.codigo_pais_empresa;
   }

   public void setCodigo_pais_empresa(String codigo_pais_empresa) {
      this.codigo_pais_empresa = codigo_pais_empresa;
   }

   public String getRazon_social_empresa() {
      return this.razon_social_empresa;
   }

   public void setRazon_social_empresa(String razon_social_empresa) {
      this.razon_social_empresa = razon_social_empresa;
   }

   public int getTipo_proceso() {
      return this.tipo_proceso;
   }

   public void setTipo_proceso(int tipo_proceso) {
      this.tipo_proceso = tipo_proceso;
   }

   public String getCod_guia_remision() {
      return this.cod_guia_remision;
   }

   public void setCod_guia_remision(String cod_guia_remision) {
      this.cod_guia_remision = cod_guia_remision;
   }

   public String getNro_otr_comprobante() {
      return this.nro_otr_comprobante;
   }

   public void setNro_otr_comprobante(String nro_otr_comprobante) {
      this.nro_otr_comprobante = nro_otr_comprobante;
   }

   public String getCod_otr_comprobante() {
      return this.cod_otr_comprobante;
   }

   public void setCod_otr_comprobante(String cod_otr_comprobante) {
      this.cod_otr_comprobante = cod_otr_comprobante;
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

   public String getTipo_comprobante_modifica() {
      return this.tipo_comprobante_modifica;
   }

   public void setTipo_comprobante_modifica(String tipo_comprobante_modifica) {
      this.tipo_comprobante_modifica = tipo_comprobante_modifica;
   }

   public String getNro_documento_modifica() {
      return this.nro_documento_modifica;
   }

   public void setNro_documento_modifica(String nro_documento_modifica) {
      this.nro_documento_modifica = nro_documento_modifica;
   }

   public String getCod_tipo_motivo() {
      return this.cod_tipo_motivo;
   }

   public void setCod_tipo_motivo(String cod_tipo_motivo) {
      this.cod_tipo_motivo = cod_tipo_motivo;
   }

   public String getDescipcion_motivo() {
      return this.descipcion_motivo;
   }

   public void setDescipcion_motivo(String descipcion_motivo) {
      this.descipcion_motivo = descipcion_motivo;
   }

   public String getFecha_referencia() {
      return this.fecha_referencia;
   }

   public void setFecha_referencia(String fecha_referencia) {
      this.fecha_referencia = fecha_referencia;
   }

   public String getFecha_baja() {
      return this.fecha_baja;
   }

   public void setFecha_baja(String fecha_baja) {
      this.fecha_baja = fecha_baja;
   }

   public List<_DocumentoCpe_DetalleBean> getDetalle() {
      return this.detalle;
   }

   public void setDetalle(List<_DocumentoCpe_DetalleBean> detalle) {
      this.detalle = detalle;
   }

   public String getRuc_empresaEmisora() {
      return this.ruc_empresaEmisora;
   }

   public void setRuc_empresaEmisora(String ruc_empresaEmisora) {
      this.ruc_empresaEmisora = ruc_empresaEmisora;
   }

   public String getUserSol_empresaEmisora() {
      return this.userSol_empresaEmisora;
   }

   public void setUserSol_empresaEmisora(String userSol_empresaEmisora) {
      this.userSol_empresaEmisora = userSol_empresaEmisora;
   }

   public String getPassSol_empresaEmisora() {
      return this.passSol_empresaEmisora;
   }

   public void setPassSol_empresaEmisora(String passSol_empresaEmisora) {
      this.passSol_empresaEmisora = passSol_empresaEmisora;
   }

   public String getPassFirma_empresaEmisora() {
      return this.passFirma_empresaEmisora;
   }

   public void setPassFirma_empresaEmisora(String passFirma_empresaEmisora) {
      this.passFirma_empresaEmisora = passFirma_empresaEmisora;
   }

   public Double getPorcentaje_descuento() {
      return this.porcentaje_descuento;
   }

   public void setPorcentaje_descuento(Double porcentaje_descuento) {
      this.porcentaje_descuento = porcentaje_descuento;
   }

   public Integer getId_usuario() {
      return this.id_usuario;
   }

   public void setId_usuario(Integer id_usuario) {
      this.id_usuario = id_usuario;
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

   public _Company getCompany() {
      return this.company;
   }

   public void setCompany(_Company company) {
      this.company = company;
   }

   public String getDirDocumentoEmpresaEmisora() {
      return this.dirDocumentoEmpresaEmisora;
   }

   public void setDirDocumentoEmpresaEmisora(String dirDocumentoEmpresaEmisora) {
      this.dirDocumentoEmpresaEmisora = dirDocumentoEmpresaEmisora;
   }

   public _Clientes getClientes() {
      return this.clientes;
   }

   public void setClientes(_Clientes clientes) {
      this.clientes = clientes;
   }

   public String getAsunto() {
      return this.asunto;
   }

   public void setAsunto(String asunto) {
      this.asunto = asunto;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getObservacion() {
      return this.observacion;
   }

   public void setObservacion(String observacion) {
      this.observacion = observacion;
   }

   public List<_CpeGuiaRemisionDetalleBean> getDetalle_Guia() {
      return this.detalle_Guia;
   }

   public void setDetalle_Guia(List<_CpeGuiaRemisionDetalleBean> detalle_Guia) {
      this.detalle_Guia = detalle_Guia;
   }
}
