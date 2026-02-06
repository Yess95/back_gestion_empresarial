package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class Documentosdetalle {
   private Integer iddocumentosdetalle;
   private Integer iddocumentos;
   private Integer idordenguia;
   private Integer idconcepto;
   private String guiacodigo;
   private String guiaserie;
   private String producto;
   private Integer idunidadmedida;
   private String nameUnidad;
   private Double costounitario;
   private Double importe;
   private Double impuesto;
   private Double subtotal;
   private Timestamp fecharegistro;
   private Integer cantidad;
   private Integer cantidadfacturada;
   private Integer cantidadguiada;
   private String accion;
   private Integer estado;
   private Integer estadoguiado;
   private Integer idclasificadorcostos;
   private String nameCCostos;
   private Integer idordencompradetalle;
   private Integer comodineliminado;
   private Integer idoordendecompra;
   private Integer idordenguiadetalle;
   private Integer idnotapedidodetalle;
   private Integer cantidadaguiarofacturar;
   private Integer afectoinafecto;
   private Integer conceptoincluyeigv;
   private Integer diasentrega;
   private Documentos documentos;
   private Unidadmedida unidadmedida;

   public Integer getDiasentrega() {
      return this.diasentrega;
   }

   public void setDiasentrega(Integer diasentrega) {
      this.diasentrega = diasentrega;
   }

   public Integer getConceptoincluyeigv() {
      return this.conceptoincluyeigv;
   }

   public void setConceptoincluyeigv(Integer conceptoincluyeigv) {
      this.conceptoincluyeigv = conceptoincluyeigv;
   }

   public Integer getIdnotapedidodetalle() {
      return this.idnotapedidodetalle;
   }

   public void setIdnotapedidodetalle(Integer idnotapedidodetalle) {
      this.idnotapedidodetalle = idnotapedidodetalle;
   }

   public Double getSubtotal() {
      return this.subtotal;
   }

   public void setSubtotal(Double subtotal) {
      this.subtotal = subtotal;
   }

   public Double getImpuesto() {
      return this.impuesto;
   }

   public void setImpuesto(Double impuesto) {
      this.impuesto = impuesto;
   }

   public Integer getAfectoinafecto() {
      return this.afectoinafecto;
   }

   public void setAfectoinafecto(Integer afectoinafecto) {
      this.afectoinafecto = afectoinafecto;
   }

   public Integer getCantidadguiada() {
      return this.cantidadguiada;
   }

   public void setCantidadguiada(Integer cantidadguiada) {
      this.cantidadguiada = cantidadguiada;
   }

   public Integer getEstadoguiado() {
      return this.estadoguiado;
   }

   public void setEstadoguiado(Integer estadoguiado) {
      this.estadoguiado = estadoguiado;
   }

   public Integer getCantidadaguiarofacturar() {
      return this.cantidadaguiarofacturar;
   }

   public void setCantidadaguiarofacturar(Integer cantidadaguiarofacturar) {
      this.cantidadaguiarofacturar = cantidadaguiarofacturar;
   }

   public Documentos getDocumentos() {
      return this.documentos;
   }

   public void setDocumentos(Documentos documentos) {
      this.documentos = documentos;
   }

   public Integer getCantidadfacturada() {
      return this.cantidadfacturada;
   }

   public void setCantidadfacturada(Integer cantidadfacturada) {
      this.cantidadfacturada = cantidadfacturada;
   }

   public Integer getIdordenguiadetalle() {
      return this.idordenguiadetalle;
   }

   public void setIdordenguiadetalle(Integer idordenguiadetalle) {
      this.idordenguiadetalle = idordenguiadetalle;
   }

   public String getGuiacodigo() {
      return this.guiacodigo;
   }

   public void setGuiacodigo(String guiacodigo) {
      this.guiacodigo = guiacodigo;
   }

   public String getGuiaserie() {
      return this.guiaserie;
   }

   public void setGuiaserie(String guiaserie) {
      this.guiaserie = guiaserie;
   }

   public Integer getIdordenguia() {
      return this.idordenguia;
   }

   public void setIdordenguia(Integer idordenguia) {
      this.idordenguia = idordenguia;
   }

   public Integer getIdoordendecompra() {
      return this.idoordendecompra;
   }

   public void setIdoordendecompra(Integer idoordendecompra) {
      this.idoordendecompra = idoordendecompra;
   }

   public Integer getComodineliminado() {
      return this.comodineliminado;
   }

   public void setComodineliminado(Integer comodineliminado) {
      this.comodineliminado = comodineliminado;
   }

   public Integer getIdordencompradetalle() {
      return this.idordencompradetalle;
   }

   public void setIdordencompradetalle(Integer idordencompradetalle) {
      this.idordencompradetalle = idordencompradetalle;
   }

   public Integer getIdclasificadorcostos() {
      return this.idclasificadorcostos;
   }

   public void setIdclasificadorcostos(Integer idclasificadorcostos) {
      this.idclasificadorcostos = idclasificadorcostos;
   }

   public String getNameCCostos() {
      return this.nameCCostos;
   }

   public void setNameCCostos(String nameCCostos) {
      this.nameCCostos = nameCCostos;
   }

   public String getNameUnidad() {
      return this.nameUnidad;
   }

   public void setNameUnidad(String nameUnidad) {
      this.nameUnidad = nameUnidad;
   }

   public String getProducto() {
      return this.producto;
   }

   public void setProducto(String producto) {
      this.producto = producto;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIddocumentosdetalle(Integer iddocumentosdetalle) {
      this.iddocumentosdetalle = iddocumentosdetalle;
   }

   public Integer getIddocumentosdetalle() {
      return this.iddocumentosdetalle;
   }

   public void setIddocumentos(Integer iddocumentos) {
      this.iddocumentos = iddocumentos;
   }

   public Integer getIddocumentos() {
      return this.iddocumentos;
   }

   public void setIdconcepto(Integer idconcepto) {
      this.idconcepto = idconcepto;
   }

   public Integer getIdconcepto() {
      return this.idconcepto;
   }

   public void setIdunidadmedida(Integer idunidadmedida) {
      this.idunidadmedida = idunidadmedida;
   }

   public Integer getIdunidadmedida() {
      return this.idunidadmedida;
   }

   public void setCostounitario(Double costounitario) {
      this.costounitario = costounitario;
   }

   public Double getCostounitario() {
      return this.costounitario;
   }

   public void setImporte(Double importe) {
      this.importe = importe;
   }

   public Double getImporte() {
      return this.importe;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   public void setCantidad(Integer cantidad) {
      this.cantidad = cantidad;
   }

   public Integer getCantidad() {
      return this.cantidad;
   }

   public void setFacturas(Documentos documentos) {
      this.documentos = documentos;
   }

   public Documentos getFacturas() {
      return this.documentos;
   }

   public void setUnidadmedida(Unidadmedida unidadmedida) {
      this.unidadmedida = unidadmedida;
   }

   public Unidadmedida getUnidadmedida() {
      return this.unidadmedida;
   }
}
