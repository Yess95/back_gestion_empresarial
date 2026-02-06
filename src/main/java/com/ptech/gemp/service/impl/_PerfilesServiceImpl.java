package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Perfiles;
import com.ptech.gemp.mappers.PerfilesMapper;
import com.ptech.gemp.service._PerfilesService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service("perfilService")
public class _PerfilesServiceImpl implements _PerfilesService {
   @Resource(
      name = "perfilesMapper"
   )
   PerfilesMapper perfilesMapper;
   private static final Logger LOG = LoggerFactory.getLogger(Exception.class);

   @Override
   public Integer insertarPerfiles(Perfiles perfiles) {
      Integer auxiliar = 0;

      try {
         return this.perfilesMapper.insertarPerfiles(perfiles);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarPerfiles. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer insertarPerfilesPagina(Pagina pagina) {
      Integer auxiliar = 0;

      try {
         return this.perfilesMapper.insertarPerfilesPagina(pagina);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " insertarPerfilesPagina. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public List<Perfiles> listarPerfiles() {
      new ArrayList();

      try {
         return this.perfilesMapper.listPerfiles();
      } catch (Exception var3) {
         LOG.error(this.getClass().getSimpleName() + " listarPerfiles. ERROR : " + var3.getMessage());
         throw var3;
      }
   }

   @Override
   public List<Pagina> listarPagina(Pagina idpagina) {
      new ArrayList();

      try {
         return this.perfilesMapper.listPaginas(idpagina);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " listarPagina. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer actualizarPerfiles(Perfiles id_perfiles) {
      Integer update = 0;

      try {
         return this.perfilesMapper.updatePerfiles(id_perfiles);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " actualizarPerfiles. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarPerfiles(Perfiles id_perfiles) {
      Integer delete = 0;

      try {
         return this.perfilesMapper.eliminaPerfiles(id_perfiles);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarPerfiles. ERROR : " + var4.getMessage());
         throw var4;
      }
   }

   @Override
   public Integer eliminarPerfilesPagina(Pagina id_perfilespagina) {
      Integer delete = 0;

      try {
         return this.perfilesMapper.eliminaPerfilesPagina(id_perfilespagina);
      } catch (Exception var4) {
         LOG.error(this.getClass().getSimpleName() + " eliminarPerfilesPagina. ERROR : " + var4.getMessage());
         throw var4;
      }
   }
}
