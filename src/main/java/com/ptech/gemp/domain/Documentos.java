package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class Documentos extends _Parametros {
   private Integer iddocumentos;
   private Integer idtipomoneda;
   private Integer idcondicionespago;
   private Integer idclasificadorcostos;
   private Integer idcliente;
   private Double subtotal;
   private Double impuesto;
   private Double descuento;
   private Double total;
   private Integer idseriedocumentos;
   private String comentario;
   private Integer estado;
   private Integer estadotesoreria;
   private Integer estadofiltro;
   private Timestamp fecharegistro;
   private Timestamp fechapago;
   private String fecharegistrostr;
   private Integer diaspago;
   private String fechapagostr;
   private String codigo;
   private String accion;
   private String serie;
   private String glosa;
   private Integer idoordendecompra;
   private String numero;
   private Integer idsutipocomprovantepagodocumento;
   private List<Documentosdetalle> lsDetalle;
   private Integer documentoreferencia;
   private Integer tipodocasociado;
   private Integer idempresa;
   private Integer idcreditoclientes;
   private Integer entregadias;
   private Timestamp fechaentrega;
   private String fechaentregastr;
   private Integer porcentajeanticipo;
   private Double montocancelado;
   private Double subtotalcancelado;
   private Double impuestocancelado;
   private Integer estadosalida;
   private Integer idperiodo;
   private Integer idsutipooperacion;
   private Integer notadebitocredito;
   private Integer tipooperacion;
   private Double tipodecambio;
   private Integer idnotapedido;
   private Integer idordencompra;
   private Integer anio;
   private Integer idcuenta;
   private Integer numnuevo;
   private Integer idproyecto;
   private Integer estadodetraccion;
   private Integer estadopercepcion;
   private Integer estadoretencion;
   private Documentos documentosref;
   private List<Documentos> lsNotasCreditoDebito;
   private Integer idtipoconcepto;
   private _Clientes clientes;
   private Empresa empresa;

   public Integer getEstadoretencion() {
      return this.estadoretencion;
   }

   public void setEstadoretencion(Integer estadoretencion) {
      this.estadoretencion = estadoretencion;
   }

   public Integer getEstadodetraccion() {
      return this.estadodetraccion;
   }

   public void setEstadodetraccion(Integer estadodetraccion) {
      this.estadodetraccion = estadodetraccion;
   }

   public Integer getEstadopercepcion() {
      return this.estadopercepcion;
   }

   public void setEstadopercepcion(Integer estadopercepcion) {
      this.estadopercepcion = estadopercepcion;
   }

   public Integer getIdcuenta() {
      return this.idcuenta;
   }

   public void setIdcuenta(Integer idcuenta) {
      this.idcuenta = idcuenta;
   }

   public Integer getAnio() {
      return this.anio;
   }

   public void setAnio(Integer anio) {
      this.anio = anio;
   }

   public Integer getIdproyecto() {
      return this.idproyecto;
   }

   public void setIdproyecto(Integer idproyecto) {
      this.idproyecto = idproyecto;
   }

   public Integer getIdtipoconcepto() {
      return this.idtipoconcepto;
   }

   public void setIdtipoconcepto(Integer idtipoconcepto) {
      this.idtipoconcepto = idtipoconcepto;
   }

   public Integer getNumnuevo() {
      return this.numnuevo;
   }

   public void setNumnuevo(Integer numnuevo) {
      this.numnuevo = numnuevo;
   }

   public List<Documentos> getLsNotasCreditoDebito() {
      return this.lsNotasCreditoDebito;
   }

   public void setLsNotasCreditoDebito(List<Documentos> lsNotasCreditoDebito) {
      this.lsNotasCreditoDebito = lsNotasCreditoDebito;
   }

   public Documentos getDocumentosref() {
      return this.documentosref;
   }

   public Integer getIdordencompra() {
      return this.idordencompra;
   }

   public void setIdordencompra(Integer idordencompra) {
      this.idordencompra = idordencompra;
   }

   public Integer getIdnotapedido() {
      return this.idnotapedido;
   }

   public void setIdnotapedido(Integer idnotapedido) {
      this.idnotapedido = idnotapedido;
   }

   public void setDocumentosref(Documentos documentosref) {
      this.documentosref = documentosref;
   }

   public Double getTipodecambio() {
      return this.tipodecambio;
   }

   public void setTipodecambio(Double tipodecambio) {
      this.tipodecambio = tipodecambio;
   }

   public Integer getTipooperacion() {
      return this.tipooperacion;
   }

   public void setTipooperacion(Integer tipooperacion) {
      this.tipooperacion = tipooperacion;
   }

   public Integer getNotadebitocredito() {
      return this.notadebitocredito;
   }

   public void setNotadebitocredito(Integer notadebitocredito) {
      this.notadebitocredito = notadebitocredito;
   }

   public Integer getIdsutipooperacion() {
      return this.idsutipooperacion;
   }

   public void setIdsutipooperacion(Integer idsutipooperacion) {
      this.idsutipooperacion = idsutipooperacion;
   }

   public Integer getIdperiodo() {
      return this.idperiodo;
   }

   public void setIdperiodo(Integer idperiodo) {
      this.idperiodo = idperiodo;
   }

   public Integer getEstadosalida() {
      return this.estadosalida;
   }

   public void setEstadosalida(Integer estadosalida) {
      this.estadosalida = estadosalida;
   }

   public Double getSubtotalcancelado() {
      return this.subtotalcancelado;
   }

   public void setSubtotalcancelado(Double subtotalcancelado) {
      this.subtotalcancelado = subtotalcancelado;
   }

   public Double getImpuestocancelado() {
      return this.impuestocancelado;
   }

   public void setImpuestocancelado(Double impuestocancelado) {
      this.impuestocancelado = impuestocancelado;
   }

   public Double getMontocancelado() {
      return this.montocancelado;
   }

   public void setMontocancelado(Double montocancelado) {
      this.montocancelado = montocancelado;
   }

   public Integer getPorcentajeanticipo() {
      return this.porcentajeanticipo;
   }

   public void setPorcentajeanticipo(Integer porcentajeanticipo) {
      this.porcentajeanticipo = porcentajeanticipo;
   }

   public Integer getEstadotesoreria() {
      return this.estadotesoreria;
   }

   public void setEstadotesoreria(Integer estadotesoreria) {
      this.estadotesoreria = estadotesoreria;
   }

   public Integer getIdseriedocumentos() {
      return this.idseriedocumentos;
   }

   public void setIdseriedocumentos(Integer idseriedocumentos) {
      this.idseriedocumentos = idseriedocumentos;
   }

   public Integer getEstadofiltro() {
      return this.estadofiltro;
   }

   public void setEstadofiltro(Integer estadofiltro) {
      this.estadofiltro = estadofiltro;
   }

   public Integer getEntregadias() {
      return this.entregadias;
   }

   public void setEntregadias(Integer entregadias) {
      this.entregadias = entregadias;
   }

   public Timestamp getFechaentrega() {
      return this.fechaentrega;
   }

   public void setFechaentrega(Timestamp fechaentrega) {
      this.fechaentrega = fechaentrega;
   }

   public String getFechaentregastr() {
      return this.fechaentregastr;
   }

   public void setFechaentregastr(String fechaentregastr) {
      this.fechaentregastr = fechaentregastr;
   }

   public Integer getDiaspago() {
      return this.diaspago;
   }

   public Integer getIdcreditoclientes() {
      return this.idcreditoclientes;
   }

   public void setIdcreditoclientes(Integer idcreditoclientes) {
      this.idcreditoclientes = idcreditoclientes;
   }

   public void setDiaspago(Integer diaspago) {
      this.diaspago = diaspago;
   }

   public String getFecharegistrostr() {
      return this.fecharegistrostr;
   }

   public void setFecharegistrostr(String fecharegistrostr) {
      this.fecharegistrostr = fecharegistrostr;
   }

   public String getFechapagostr() {
      return this.fechapagostr;
   }

   public void setFechapagostr(String fechapagostr) {
      this.fechapagostr = fechapagostr;
   }

   public Timestamp getFechapago() {
      return this.fechapago;
   }

   public void setFechapago(Timestamp fechapago) {
      this.fechapago = fechapago;
   }

   public Integer getIdempresa() {
      return this.idempresa;
   }

   public void setIdempresa(Integer idempresa) {
      this.idempresa = idempresa;
   }

   public Integer getTipodocasociado() {
      return this.tipodocasociado;
   }

   public void setTipodocasociado(Integer tipodocasociado) {
      this.tipodocasociado = tipodocasociado;
   }

   public Integer getDocumentoreferencia() {
      return this.documentoreferencia;
   }

   public void setDocumentoreferencia(Integer documentoreferencia) {
      this.documentoreferencia = documentoreferencia;
   }

   public Integer getIdoordendecompra() {
      return this.idoordendecompra;
   }

   public void setIdoordendecompra(Integer idoordendecompra) {
      this.idoordendecompra = idoordendecompra;
   }

   public List<Documentosdetalle> getLsDetalle() {
      return this.lsDetalle;
   }

   public void setLsDetalle(List<Documentosdetalle> lsDetalle) {
      this.lsDetalle = lsDetalle;
   }

   public String getSerie() {
      return this.serie;
   }

   public void setSerie(String serie) {
      this.serie = serie;
   }

   public String getNumero() {
      return this.numero;
   }

   public void setNumero(String numero) {
      this.numero = numero;
   }

   public String getGlosa() {
      return this.glosa;
   }

   public void setGlosa(String glosa) {
      this.glosa = glosa;
   }

   public Integer getIdsutipocomprovantepagodocumento() {
      return this.idsutipocomprovantepagodocumento;
   }

   public void setIdsutipocomprovantepagodocumento(Integer idsutipocomprovantepagodocumento) {
      this.idsutipocomprovantepagodocumento = idsutipocomprovantepagodocumento;
   }

   @Override
   public String getAccion() {
      return this.accion;
   }

   @Override
   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIddocumentos(Integer iddocumentos) {
      this.iddocumentos = iddocumentos;
   }

   public Integer getIddocumentos() {
      return this.iddocumentos;
   }

   public void setIdtipomoneda(Integer idtipomoneda) {
      this.idtipomoneda = idtipomoneda;
   }

   public Integer getIdtipomoneda() {
      return this.idtipomoneda;
   }

   public void setIdcondicionespago(Integer idcondicionespago) {
      this.idcondicionespago = idcondicionespago;
   }

   public Integer getIdcondicionespago() {
      return this.idcondicionespago;
   }

   public void setIdclasificadorcostos(Integer idclasificadorcostos) {
      this.idclasificadorcostos = idclasificadorcostos;
   }

   public Integer getIdclasificadorcostos() {
      return this.idclasificadorcostos;
   }

   public void setIdcliente(Integer idcliente) {
      this.idcliente = idcliente;
   }

   public Integer getIdcliente() {
      return this.idcliente;
   }

   public void setSubtotal(Double subtotal) {
      this.subtotal = subtotal;
   }

   public Double getSubtotal() {
      return this.subtotal;
   }

   public void setImpuesto(Double impuesto) {
      this.impuesto = impuesto;
   }

   public Double getImpuesto() {
      return this.impuesto;
   }

   public void setDescuento(Double descuento) {
      this.descuento = descuento;
   }

   public Double getDescuento() {
      return this.descuento;
   }

   public void setTotal(Double total) {
      this.total = total;
   }

   public Double getTotal() {
      return this.total;
   }

   public void setComentario(String comentario) {
      this.comentario = comentario;
   }

   public String getComentario() {
      return this.comentario;
   }

   @Override
   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   @Override
   public Integer getEstado() {
      return this.estado;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
   }

   @Override
   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   @Override
   public String getCodigo() {
      return this.codigo;
   }

   public Empresa getEmpresa() {
      return this.empresa;
   }

   public void setEmpresa(Empresa empresa) {
      this.empresa = empresa;
   }

   public void setClientes(_Clientes clientes) {
      this.clientes = clientes;
   }

   public _Clientes getClientes() {
      return this.clientes;
   }
}
