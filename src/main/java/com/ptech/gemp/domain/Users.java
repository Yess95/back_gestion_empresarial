package com.ptech.gemp.domain;

public class Users {
   private String name;
   private String password;
   private String email;
   private String username;
   private Integer id_usuarios;
   private Integer estado;
   private Userperfiles userperfiles;
   private String accion;
   private Integer idperfiles;
   private Integer id_empresa;
   private _Company company;
   private Perfiles perfiles;
   private String cod_empresa;
   private String role;
   private boolean perfil_admin;

   public boolean isPerfil_admin() {
      return this.perfil_admin;
   }

   public void setPerfil_admin(boolean perfil_admin) {
      this.perfil_admin = perfil_admin;
   }

   public Perfiles getPerfil() {
      return this.perfiles;
   }

   public void setPerfil(Perfiles perfiles) {
      this.perfiles = perfiles;
   }

   public String getRole() {
      return this.role;
   }

   public void setRole(String role) {
      this.role = role;
   }

   public String getEmail() {
      return this.email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public _Company getCompany() {
      return this.company;
   }

   public void setCompany(_Company company) {
      this.company = company;
   }

   public String getCod_empresa() {
      return this.cod_empresa;
   }

   public void setCod_empresa(String cod_empresa) {
      this.cod_empresa = cod_empresa;
   }

   public String getPassword() {
      return this.password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public Integer getId_usuarios() {
      return this.id_usuarios;
   }

   public void setId_usuarios(Integer id_usuarios) {
      this.id_usuarios = id_usuarios;
   }

   public Integer getEstado() {
      return this.estado;
   }

   public void setEstado(Integer estado) {
      this.estado = estado;
   }

   public Userperfiles getUserperfiles() {
      return this.userperfiles;
   }

   public void setUserperfiles(Userperfiles userperfiles) {
      this.userperfiles = userperfiles;
   }

   public Perfiles getPerfiles() {
      return this.perfiles;
   }

   public void setPerfiles(Perfiles perfiles) {
      this.perfiles = perfiles;
   }

   public String getAccion() {
      return this.accion;
   }

   public void setAccion(String accion) {
      this.accion = accion;
   }

   public Integer getIdperfiles() {
      return this.idperfiles;
   }

   public void setIdperfiles(Integer idperfiles) {
      this.idperfiles = idperfiles;
   }

   public Integer getId_empresa() {
      return this.id_empresa;
   }

   public void setId_empresa(Integer id_empresa) {
      this.id_empresa = id_empresa;
   }
}
