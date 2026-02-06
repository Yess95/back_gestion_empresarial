package com.ptech.gemp.domain;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.sql.Timestamp;
import java.util.List;

@JsonInclude(Include.NON_NULL)
public class Empresa extends Pagination {
   private Integer idempresa;
   private String razonsocial;
   private String ruc;
   private String direccioncomercial;
   private Integer estado;
   private Timestamp fecharegistro;
   private String accion;
   private Empleado empleado;
   private Integer idcuenta;
   private String telefono;
   private String email;
   private String website;
   private String nombrecomercial;
   private String urlimagen;
   private String logo;
   private String celular;
   private Integer idubigeo;
   private Ubigeo ubigeo;
   private Integer idsuactividadcomercial;
   private Integer idtipomoneda;
   private Integer idsuregimenempresa;
   private Integer idempresamatriz;
   private Integer idmatriz;
   private List<Empresa> lsEmpresa;
   private List<Empleado> lsEmpleado;
   private String anexo;

   public String getAnexo() {
      return this.anexo;
   }

   public void setAnexo(String anexo) {
      this.anexo = anexo;
   }

   public String getNombrecomercial() {
      return this.nombrecomercial;
   }

   public void setNombrecomercial(String nombrecomercial) {
      this.nombrecomercial = nombrecomercial;
   }

   public String getCelular() {
      return this.celular;
   }

   public void setCelular(String celular) {
      this.celular = celular;
   }

   public List<Empresa> getLsEmpresa() {
      return this.lsEmpresa;
   }

   public void setLsEmpresa(List<Empresa> lsEmpresa) {
      this.lsEmpresa = lsEmpresa;
   }

   public List<Empleado> getLsEmpleado() {
      return this.lsEmpleado;
   }

   public void setLsEmpleado(List<Empleado> lsEmpleado) {
      this.lsEmpleado = lsEmpleado;
   }

   public Integer getIdsuactividadcomercial() {
      return this.idsuactividadcomercial;
   }

   public void setIdsuactividadcomercial(Integer idsuactividadcomercial) {
      this.idsuactividadcomercial = idsuactividadcomercial;
   }

   public Integer getIdtipomoneda() {
      return this.idtipomoneda;
   }

   public void setIdtipomoneda(Integer idtipomoneda) {
      this.idtipomoneda = idtipomoneda;
   }

   public Integer getIdsuregimenempresa() {
      return this.idsuregimenempresa;
   }

   public void setIdsuregimenempresa(Integer idsuregimenempresa) {
      this.idsuregimenempresa = idsuregimenempresa;
   }

   public String getLogo() {
      return this.logo;
   }

   public void setLogo(String logo) {
      this.logo = logo;
   }

   public String getUrlimagen() {
      return this.urlimagen;
   }

   public void setUrlimagen(String urlimagen) {
      this.urlimagen = urlimagen;
   }

   public String getTelefono() {
      return this.telefono;
   }

   public void setTelefono(String telefono) {
      this.telefono = telefono;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public String getWebsite() {
      return this.website;
   }

   public void setWebsite(String website) {
      this.website = website;
   }

   public Integer getIdcuenta() {
      return this.idcuenta;
   }

   public void setIdcuenta(Integer idcuenta) {
      this.idcuenta = idcuenta;
   }

   public Empleado getEmpleado() {
      return this.empleado;
   }

   public void setEmpleado(Empleado empleado) {
      this.empleado = empleado;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public void setIdempresa(Integer idempresa) {
      this.idempresa = idempresa;
   }

   public Integer getIdempresa() {
      return this.idempresa;
   }

   public void setRazonsocial(String razonsocial) {
      this.razonsocial = razonsocial;
   }

   public String getRazonsocial() {
      return this.razonsocial;
   }

   public void setRuc(String ruc) {
      this.ruc = ruc;
   }

   public String getRuc() {
      return this.ruc;
   }

   public void setDireccioncomercial(String direccioncomercial) {
      this.direccioncomercial = direccioncomercial;
   }

   public String getDireccioncomercial() {
      return this.direccioncomercial;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setFecharegistro(Timestamp fecharegistro) {
      this.fecharegistro = fecharegistro;
   }

   public Timestamp getFecharegistro() {
      return this.fecharegistro;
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

   public Integer getIdmatriz() {
      return this.idmatriz;
   }

   public void setIdmatriz(Integer idmatriz) {
      this.idmatriz = idmatriz;
   }

   public Integer getIdempresamatriz() {
      return this.idempresamatriz;
   }

   public void setIdempresamatriz(Integer idempresamatriz) {
      this.idempresamatriz = idempresamatriz;
   }
}
