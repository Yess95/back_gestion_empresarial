package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Userperfiles;
import com.ptech.gemp.domain.Users;
import com.ptech.gemp.mappers.UserperfilesMapper;
import com.ptech.gemp.mappers.UsersMapper;
import com.ptech.gemp.service.UsersService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("usersService")
public class UsersServiceImpl implements UsersService {
   @Resource(
      name = "usersMapper"
   )
   UsersMapper usersMapper;
   @Resource(
      name = "userperfilesMapper"
   )
   UserperfilesMapper userperfilesMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertUsers(Users users) {
      Integer auxiliar = 0;

      try {
         return this.usersMapper.insertUsers(users);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertUsers. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer verificarUsername(Users users) {
      Integer auxiliar = 0;

      try {
         return this.usersMapper.verificarUsername(users);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " verificarUsername. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<Users> listUltUser() {
      Integer auxiliar = 0;
      new ArrayList();

      try {
         return this.usersMapper.listUltUser();
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listUltUser. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<Users> retornaUsuarios(Users users) {
      new ArrayList();

      try {
         return this.usersMapper.retornaUsuarios(users);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaUsuarios. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Users loginUsers(Users id) {
      new Users();

      try {
         return this.usersMapper.loginUsers(id);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " loginUsers. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminaUsuario(Users users) {
      Integer user = 0;

      try {
         return this.usersMapper.eliminaUsuario(users);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminaUsuario. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarUser(Users users) {
      Integer usu = 0;
      Integer usu1 = 0;
      Userperfiles userperfil = new Userperfiles();
      userperfil.setId_perfiles(users.getIdperfiles());
      userperfil.setId_usuarios(users.getId_usuarios());
      userperfil.setUsername(users.getUsername());

      try {
         usu = this.usersMapper.actualizarUser(users);
         usu1 = this.userperfilesMapper.actualizarUserperfil(userperfil);
         return usu;
      } catch (Exception var6) {
         LOG.error(this.getClass().getSimpleName() + " actualizarUser. ERROR : " + var6.getMessage());
         throw var6;
      }
   }

   @Override
   public Users findUsername(Users e) {
      return this.usersMapper.findByUsername(e.getUsername());
   }

   @Override
   public List<Modulo> retornaModulosPaginasPorPerfil(Users idgestor) {
      return this.usersMapper.retornaModulosPaginasPorPerfil(idgestor);
   }

   @Override
   public Users retornaUsuariosxIdUsuario(Users users) {
      new Users();

      try {
         return this.usersMapper.retornaUsuariosxIdUsuario(users);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " retornaUsuariosxIdUsuario. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
