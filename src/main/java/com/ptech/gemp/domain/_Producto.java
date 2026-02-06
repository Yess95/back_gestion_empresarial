package com.ptech.gemp.domain;

public class _Producto {
   private Integer id_producto;
   private Integer id_empresa;
   private String codigo_producto_interno;
   private String nombre_producto;
   private String codigo_sunat;
   private String igv_afecto;
   private String descripcion;
   private Double valor_precio_venta;
   private Double valor_precio_compra;
   private Integer estado;

   public Integer getId_producto() {
      return this.id_producto;
   }

   public void setId_producto(Integer id_producto) {
      this.id_producto = id_producto;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getCodigo_producto_interno() {
      return this.codigo_producto_interno;
   }

   public void setCodigo_producto_interno(String codigo_producto_interno) {
      this.codigo_producto_interno = codigo_producto_interno;
   }

   public String getNombre_producto() {
      return this.nombre_producto;
   }

   public void setNombre_producto(String nombre_producto) {
      this.nombre_producto = nombre_producto;
   }

   public String getCodigo_sunat() {
      return this.codigo_sunat;
   }

   public void setCodigo_sunat(String codigo_sunat) {
      this.codigo_sunat = codigo_sunat;
   }

   public String getIgv_afecto() {
      return this.igv_afecto;
   }

   public void setIgv_afecto(String igv_afecto) {
      this.igv_afecto = igv_afecto;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public Double getValor_precio_venta() {
      return this.valor_precio_venta;
   }

   public void setValor_precio_venta(Double valor_precio_venta) {
      this.valor_precio_venta = valor_precio_venta;
   }

   public Double getValor_precio_compra() {
      return this.valor_precio_compra;
   }

   public void setValor_precio_compra(Double valor_precio_compra) {
      this.valor_precio_compra = valor_precio_compra;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }
}
