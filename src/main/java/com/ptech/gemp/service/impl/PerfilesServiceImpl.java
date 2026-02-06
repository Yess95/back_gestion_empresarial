package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain.Perfiles;
import com.ptech.gemp.mappers.PerfilesMapper;
import com.ptech.gemp.service.PerfilesService;
import org.springframework.stereotype.Service;

@Service("perfilesService")
public class PerfilesServiceImpl implements PerfilesService {
   @Resource(
      name = "perfilesMapper"
   )
   PerfilesMapper perfilesMapper;

   @Override
   public List<Perfiles> retornaPerfiles() {
      new ArrayList();
      return this.perfilesMapper.retornaPerfiles();
   }

   @Override
   public List<Modulo> retornaPaginasMapPorPerfilAgrupado(Perfiles p) {
      return this.perfilesMapper.retornaPaginasMapPorPerfilAgrupado(p);
   }

   @Override
   public List<Pagina> retornaPaginasMapPorPerfil(Perfiles p) {
      return this.perfilesMapper.retornaPaginasMapPorPerfil(p);
   }

   @Override
   public List<Perfiles> retornaPerfilesTodas() {
      new ArrayList();
      return this.perfilesMapper.retornaPerfilesTodas();
   }

   @Override
   public List<Perfiles> retornaPerfilesLikePorNombre(Perfiles idperfiles) {
      new ArrayList();
      return this.perfilesMapper.retornaPerfilesLikePorNombre(idperfiles);
   }

   @Override
   public List<Perfiles> retornaPerfilesPorEstado(Perfiles idperfiles) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.perfilesMapper.retornaCantidadList(idperfiles);
      List<Perfiles> lsPerfiles = this.perfilesMapper.retornaPerfilesPorEstado(idperfiles);
      if (lsPerfiles != null && lsPerfiles.size() > 0) {
         ((Perfiles)lsPerfiles.get(0)).setCantidad(pg.getCantidad());
      }

      return lsPerfiles;
   }

   @Override
   public Perfiles retornaObjPerfiles(Perfiles idperfiles) {
      return this.perfilesMapper.retornaObjPerfiles(idperfiles);
   }

   @Override
   public Integer updatePerfiles(Perfiles idperfiles) {
      return this.perfilesMapper.updatePerfiles(idperfiles);
   }

   @Override
   public Integer insertaPerfiles(Perfiles idperfiles) {
      return this.perfilesMapper.insertaPerfiles(idperfiles);
   }

   @Override
   public Integer eliminaPerfiles(Perfiles idperfiles) {
      return this.perfilesMapper.eliminaPerfiles(idperfiles);
   }
}
