package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;

@JsonInclude(Include.NON_NULL)
public class __Pagos_documento {
   private Integer id_documento;
   private Integer id_pagos_documento;
   private Double monto_pagado;
   private String moneda;
   private boolean bloqueado;
   private Timestamp fecha_pago;
   private String periodo_anno;
   private Timestamp fechaFiltroPrimeraSem;
   private Timestamp fechaFiltroUltimaSem;
   private Double monto_pagado_total;

   public Double getMonto_pagado_total() {
      return this.monto_pagado_total;
   }

   public void setMonto_pagado_total(Double monto_pagado_total) {
      this.monto_pagado_total = monto_pagado_total;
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

   public String getPeriodo_anno() {
      return this.periodo_anno;
   }

   public void setPeriodo_anno(String periodo_anno) {
      this.periodo_anno = periodo_anno;
   }

   public Integer getId_documento() {
      return this.id_documento;
   }

   public void setId_documento(Integer id_documento) {
      this.id_documento = id_documento;
   }

   public Double getMonto_pagado() {
      return this.monto_pagado;
   }

   public void setMonto_pagado(Double monto_pagado) {
      this.monto_pagado = monto_pagado;
   }

   public String getMoneda() {
      return this.moneda;
   }

   public void setMoneda(String moneda) {
      this.moneda = moneda;
   }

   public boolean isBloqueado() {
      return this.bloqueado;
   }

   public void setBloqueado(boolean bloqueado) {
      this.bloqueado = bloqueado;
   }

   public Timestamp getFecha_pago() {
      return this.fecha_pago;
   }

   public void setFecha_pago(Timestamp fecha_pago) {
      this.fecha_pago = fecha_pago;
   }

   public Integer getId_pagos_documento() {
      return this.id_pagos_documento;
   }

   public void setId_pagos_documento(Integer id_pagos_documento) {
      this.id_pagos_documento = id_pagos_documento;
   }
}
