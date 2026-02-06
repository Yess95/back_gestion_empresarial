package com.ptech.gemp.utils;

import java.util.List;

public class ResultadoJson {
   private List<?> lstLista;
   private int numPaginado;
   private int numPaginaciones;
   private int numRegistros;

   public List<?> getLstLista() {
      return this.lstLista;
   }

   public void setLstLista(List<?> lstLista) {
      this.lstLista = lstLista;
   }

   public int getNumPaginaciones() {
      return this.numPaginaciones;
   }

   public void setNumPaginaciones(int numPaginaciones) {
      this.numPaginaciones = numPaginaciones;
   }

   public int getNumPaginado() {
      return this.numPaginado;
   }

   public void setNumPaginado(int numPaginado) {
      this.numPaginado = numPaginado;
   }

   public int getNumRegistros() {
      return this.numRegistros;
   }

   public void setNumRegistros(int numRegistros) {
      this.numRegistros = numRegistros;
   }
}
