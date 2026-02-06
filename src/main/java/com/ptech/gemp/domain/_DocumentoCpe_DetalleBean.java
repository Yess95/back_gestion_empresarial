package com.ptech.gemp.domain;

public class _DocumentoCpe_DetalleBean {
   private int item;
   private String unidad_medida;
   private double cantidad;
   private double precio;
   private double importe;
   private String precio_tipo_codigo;
   private double igv;
   private double isc;
   private String cod_tipo_operacion;
   private String codigo;
   private String descripcion;
   private double precio_sin_impuesto;
   private String cod_sunat;
   private Integer id_documento;
   private Integer id_detalle_documento;
   private double total_inafecta;
   private Integer id_empresa;

   public Integer getId_detalle_documento() {
      return this.id_detalle_documento;
   }

   public void setId_detalle_documento(Integer id_detalle_documento) {
      this.id_detalle_documento = id_detalle_documento;
   }

   public double getTotal_inafecta() {
      return this.total_inafecta;
   }

   public void setTotal_inafecta(double total_inafecta) {
      this.total_inafecta = total_inafecta;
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

   public void setCod_sunat(String cod_sunat) {
      this.cod_sunat = cod_sunat;
   }

   public int getItem() {
      return this.item;
   }

   public void setItem(int item) {
      this.item = item;
   }

   public String getUnidad_medida() {
      return this.unidad_medida;
   }

   public void setUnidad_medida(String unidad_medida) {
      this.unidad_medida = unidad_medida;
   }

   public double getCantidad() {
      return this.cantidad;
   }

   public void setCantidad(double cantidad) {
      this.cantidad = cantidad;
   }

   public double getPrecio() {
      return this.precio;
   }

   public void setPrecio(double precio) {
      this.precio = precio;
   }

   public double getImporte() {
      return this.importe;
   }

   public void setImporte(double importe) {
      this.importe = importe;
   }

   public String getPrecio_tipo_codigo() {
      return this.precio_tipo_codigo;
   }

   public void setPrecio_tipo_codigo(String precio_tipo_codigo) {
      this.precio_tipo_codigo = precio_tipo_codigo;
   }

   public double getIgv() {
      return this.igv;
   }

   public void setIgv(double igv) {
      this.igv = igv;
   }

   public double getIsc() {
      return this.isc;
   }

   public void setIsc(double isc) {
      this.isc = isc;
   }

   public String getCod_tipo_operacion() {
      return this.cod_tipo_operacion;
   }

   public void setCod_tipo_operacion(String cod_tipo_operacion) {
      this.cod_tipo_operacion = cod_tipo_operacion;
   }

   public String getCodigo() {
      return this.codigo;
   }

   public void setCodigo(String codigo) {
      this.codigo = codigo;
   }

   public String getDescripcion() {
      return this.descripcion;
   }

   public void setDescripcion(String descripcion) {
      this.descripcion = descripcion;
   }

   public double getPrecio_sin_impuesto() {
      return this.precio_sin_impuesto;
   }

   public void setPrecio_sin_impuesto(double precio_sin_impuesto) {
      this.precio_sin_impuesto = precio_sin_impuesto;
   }

   public String getCod_sunat() {
      return this.cod_sunat;
   }
}
