package com.ptech.gemp.domain;

import java.sql.Date;
import java.sql.Timestamp;

public class FechaPago {
   private int id_fecha_pago;
   private int id_operacion;
   private Timestamp fecha_estimada;
   private int estado;
   private Timestamp fecha_operacion;
   private String operacion;
   private Date fecha_estimada_dat;
   private Double monto_cancelado;

   public Double getMonto_cancelado() {
      return this.monto_cancelado;
   }

   public void setMonto_cancelado(Double monto_cancelado) {
      this.monto_cancelado = monto_cancelado;
   }

   public Date getFecha_estimada_dat() {
      return this.fecha_estimada_dat;
   }

   public void setFecha_estimada_dat(Date fecha_estimada_dat) {
      this.fecha_estimada_dat = fecha_estimada_dat;
   }

   public String getOperacion() {
      return this.operacion;
   }

   public void setOperacion(String operacion) {
      this.operacion = operacion;
   }

   public int getId_fecha_pago() {
      return this.id_fecha_pago;
   }

   public void setId_fecha_pago(int id_fecha_pago) {
      this.id_fecha_pago = id_fecha_pago;
   }

   public int getId_operacion() {
      return this.id_operacion;
   }

   public void setId_operacion(int id_operacion) {
      this.id_operacion = id_operacion;
   }

   public int getEstado() {
      return this.estado;
   }

   public void setEstado(int estado) {
      this.estado = estado;
   }

   public Timestamp getFecha_estimada() {
      return this.fecha_estimada;
   }

   public void setFecha_estimada(Timestamp fecha_estimada) {
      this.fecha_estimada = fecha_estimada;
   }

   public Timestamp getFecha_operacion() {
      return this.fecha_operacion;
   }

   public void setFecha_operacion(Timestamp fecha_operacion) {
      this.fecha_operacion = fecha_operacion;
   }
}
