package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class Empleadoperfiles {
   private Integer idempleadoperfiles;
   private Integer idperfiles;
   private Integer idempleado;
   private List<Empresa> lsEmpresasmarcadas;
   private Integer estado;
   private String accion;
   private Empleado empleado;
   private Perfiles perfiles;

   public void setIdempleadoperfiles(Integer idempleadoperfiles) {
      this.idempleadoperfiles = idempleadoperfiles;
   }

   public Integer getIdempleadoperfiles() {
      return this.idempleadoperfiles;
   }

   public void setIdperfiles(Integer idperfiles) {
      this.idperfiles = idperfiles;
   }

   public Integer getIdperfiles() {
      return this.idperfiles;
   }

   public void setIdempleado(Integer idempleado) {
      this.idempleado = idempleado;
   }

   public Integer getIdempleado() {
      return this.idempleado;
   }

   public List<Empresa> getLsEmpresasmarcadas() {
      return this.lsEmpresasmarcadas;
   }

   public void setLsEmpresasmarcadas(List<Empresa> lsEmpresasmarcadas) {
      this.lsEmpresasmarcadas = lsEmpresasmarcadas;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setEmpleado(Empleado empleado) {
      this.empleado = empleado;
   }

   public Empleado getEmpleado() {
      return this.empleado;
   }

   public void setPerfiles(Perfiles perfiles) {
      this.perfiles = perfiles;
   }

   public Perfiles getPerfiles() {
      return this.perfiles;
   }
}
