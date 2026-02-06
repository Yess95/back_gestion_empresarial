package com.ptech.gemp.domain.theme;

public class Migradoc {
   private String fecha;
   private String serie;
   private String numero;
   private Integer idserie;
   private String ruc;
   private String razonsocial;
   private Integer idproveedor;
   private String glosa;
   private Integer correcto;
   private Integer moneda;
   private Integer idsutipocomprovantepagodocumento;
   private String codigosunat;
   private Double inafecta;
   private Double baseimponible;
   private Double impuesto;
   private Double total;

   public String getCodigosunat() {
      return this.codigosunat;
   }

   public void setCodigosunat(String codigosunat) {
      this.codigosunat = codigosunat;
   }

   public Integer getIdsutipocomprovantepagodocumento() {
      return this.idsutipocomprovantepagodocumento;
   }

   public void setIdsutipocomprovantepagodocumento(Integer idsutipocomprovantepagodocumento) {
      this.idsutipocomprovantepagodocumento = idsutipocomprovantepagodocumento;
   }

   public Integer getMoneda() {
      return this.moneda;
   }

   public void setMoneda(Integer moneda) {
      this.moneda = moneda;
   }

   public Integer getCorrecto() {
      return this.correcto;
   }

   public void setCorrecto(Integer correcto) {
      this.correcto = correcto;
   }

   public String getFecha() {
      return this.fecha;
   }

   public void setFecha(String fecha) {
      this.fecha = fecha;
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

   public Integer getIdserie() {
      return this.idserie;
   }

   public void setIdserie(Integer idserie) {
      this.idserie = idserie;
   }

   public String getRuc() {
      return this.ruc;
   }

   public void setRuc(String ruc) {
      this.ruc = ruc;
   }

   public String getRazonsocial() {
      return this.razonsocial;
   }

   public void setRazonsocial(String razonsocial) {
      this.razonsocial = razonsocial;
   }

   public Integer getIdproveedor() {
      return this.idproveedor;
   }

   public void setIdproveedor(Integer idproveedor) {
      this.idproveedor = idproveedor;
   }

   public String getGlosa() {
      return this.glosa;
   }

   public void setGlosa(String glosa) {
      this.glosa = glosa;
   }

   public Double getInafecta() {
      return this.inafecta;
   }

   public void setInafecta(Double inafecta) {
      this.inafecta = inafecta;
   }

   public Double getBaseimponible() {
      return this.baseimponible;
   }

   public void setBaseimponible(Double baseimponible) {
      this.baseimponible = baseimponible;
   }

   public Double getImpuesto() {
      return this.impuesto;
   }

   public void setImpuesto(Double impuesto) {
      this.impuesto = impuesto;
   }

   public Double getTotal() {
      return this.total;
   }

   public void setTotal(Double total) {
      this.total = total;
   }
}
