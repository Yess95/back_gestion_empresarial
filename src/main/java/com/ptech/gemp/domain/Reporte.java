package com.ptech.gemp.domain;

public class Reporte {
   private Integer iddocumento;
   private String tipo_comprobante;
   private Integer id_empresa;
   private String periodo_anno;

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }

   public String getTipo_comprobante() {
      return this.tipo_comprobante;
   }

   public void setTipo_comprobante(String tipo_comprobante) {
      this.tipo_comprobante = tipo_comprobante;
   }

   public Integer getIddocumento() {
      return this.iddocumento;
   }

   public void setIddocumento(Integer iddocumento) {
      this.iddocumento = iddocumento;
   }
}
