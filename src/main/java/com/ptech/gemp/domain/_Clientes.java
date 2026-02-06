package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class _Clientes extends Pagination {
   private Integer id_cliente;
   private Integer id_empresa;
   private String tipo_doc;
   private String nro_doc;
   private String razon_social;
   private String razon_comercial;
   private String email;
   private String direccion_fiscal;
   private Integer idubigeo;
   private Ubigeo ubigeo;
   private String movil;
   private String fijo;
   private String cuenta_detraccion;
   private String anio;
   private List<__DocumentoGemp> documento;
   private Double total_ventas_anio;
   private Double porcentaje_vta_anual;
   private Sutipodocumento tipodocumento;

   public Sutipodocumento getTipodocumento() {
      return this.tipodocumento;
   }

   public void setTipodocumento(Sutipodocumento tipodocumento) {
      this.tipodocumento = tipodocumento;
   }

   public Double getPorcentaje_vta_anual() {
      return this.porcentaje_vta_anual;
   }

   public void setPorcentaje_vta_anual(Double porcentaje_vta_anual) {
      this.porcentaje_vta_anual = porcentaje_vta_anual;
   }

   public Integer getIdubigeo() {
      return this.idubigeo;
   }

   public void setIdubigeo(Integer idubigeo) {
      this.idubigeo = idubigeo;
   }

   public Ubigeo getUbigeo() {
      return this.ubigeo;
   }

   public void setUbigeo(Ubigeo ubigeo) {
      this.ubigeo = ubigeo;
   }

   public Integer getId_cliente() {
      return this.id_cliente;
   }

   public void setId_cliente(Integer id_cliente) {
      this.id_cliente = id_cliente;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getTipo_doc() {
      return this.tipo_doc;
   }

   public void setTipo_doc(String tipo_doc) {
      this.tipo_doc = tipo_doc;
   }

   public String getNro_doc() {
      return this.nro_doc;
   }

   public void setNro_doc(String nro_doc) {
      this.nro_doc = nro_doc;
   }

   public String getRazon_social() {
      return this.razon_social;
   }

   public void setRazon_social(String razon_social) {
      this.razon_social = razon_social;
   }

   public String getRazon_comercial() {
      return this.razon_comercial;
   }

   public void setRazon_comercial(String razon_comercial) {
      this.razon_comercial = razon_comercial;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getDireccion_fiscal() {
      return this.direccion_fiscal;
   }

   public void setDireccion_fiscal(String direccion_fiscal) {
      this.direccion_fiscal = direccion_fiscal;
   }

   public String getMovil() {
      return this.movil;
   }

   public void setMovil(String movil) {
      this.movil = movil;
   }

   public String getFijo() {
      return this.fijo;
   }

   public void setFijo(String fijo) {
      this.fijo = fijo;
   }

   public String getCuenta_detraccion() {
      return this.cuenta_detraccion;
   }

   public void setCuenta_detraccion(String cuenta_detraccion) {
      this.cuenta_detraccion = cuenta_detraccion;
   }

   public String getAnio() {
      return this.anio;
   }

   public void setAnio(String anio) {
      this.anio = anio;
   }

   public List<__DocumentoGemp> getDocumento() {
      return this.documento;
   }

   public void setDocumento(List<__DocumentoGemp> documento) {
      this.documento = documento;
   }

   public Double getTotal_ventas_anio() {
      return this.total_ventas_anio;
   }

   public void setTotal_ventas_anio(Double total_ventas_anio) {
      this.total_ventas_anio = total_ventas_anio;
   }
}
