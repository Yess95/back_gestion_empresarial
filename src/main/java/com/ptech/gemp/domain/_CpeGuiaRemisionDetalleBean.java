package com.ptech.gemp.domain;

public class _CpeGuiaRemisionDetalleBean {
   private int ID_DETALLE;
   private int ID_CABECERA;
   private int ITEM;
   private String UNIDAD_MEDIDA;
   public double CANTIDAD;
   private int ORDER_ITEM;
   private String CODIGO;
   private String DESCRIPCION;

   public int getID_DETALLE() {
      return this.ID_DETALLE;
   }

   public void setID_DETALLE(int ID_DETALLE) {
      this.ID_DETALLE = ID_DETALLE;
   }

   public int getID_CABECERA() {
      return this.ID_CABECERA;
   }

   public void setID_CABECERA(int ID_CABECERA) {
      this.ID_CABECERA = ID_CABECERA;
   }

   public int getITEM() {
      return this.ITEM;
   }

   public void setITEM(int ITEM) {
      this.ITEM = ITEM;
   }

   public String getUNIDAD_MEDIDA() {
      return this.UNIDAD_MEDIDA;
   }

   public void setUNIDAD_MEDIDA(String UNIDAD_MEDIDA) {
      this.UNIDAD_MEDIDA = UNIDAD_MEDIDA;
   }

   public double getCANTIDAD() {
      return this.CANTIDAD;
   }

   public void setCANTIDAD(double CANTIDAD) {
      this.CANTIDAD = CANTIDAD;
   }

   public int getORDER_ITEM() {
      return this.ORDER_ITEM;
   }

   public void setORDER_ITEM(int ORDER_ITEM) {
      this.ORDER_ITEM = ORDER_ITEM;
   }

   public String getCODIGO() {
      return this.CODIGO;
   }

   public void setCODIGO(String CODIGO) {
      this.CODIGO = CODIGO;
   }

   public String getDESCRIPCION() {
      return this.DESCRIPCION;
   }

   public void setDESCRIPCION(String DESCRIPCION) {
      this.DESCRIPCION = DESCRIPCION;
   }
}
