package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.mappers.ModuloMapper;
import com.ptech.gemp.service.ModuloService;
import org.springframework.stereotype.Service;

@Service("moduloService")
public class ModuloServiceImpl implements ModuloService {
   @Resource(
      name = "moduloMapper"
   )
   ModuloMapper moduloMapper;

   @Override
   public List<Modulo> retornaModulo() {
      new ArrayList();
      return this.moduloMapper.retornaModulo();
   }

   @Override
   public List<Modulo> retornaModuloTodas() {
      new ArrayList();
      return this.moduloMapper.retornaModuloTodas();
   }

   @Override
   public List<Modulo> retornaModuloLikePorNombre(Modulo idmodulo) {
      new ArrayList();
      return this.moduloMapper.retornaModuloLikePorNombre(idmodulo);
   }

   @Override
   public List<Modulo> retornaModuloPorEstado(Modulo idmodulo) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.moduloMapper.retornaCantidadList(idmodulo);
      List<Modulo> lsModulo = this.moduloMapper.retornaModuloPorEstado(idmodulo);
      if (lsModulo != null && lsModulo.size() > 0) {
         ((Modulo)lsModulo.get(0)).setCantidad(pg.getCantidad());
      }

      return lsModulo;
   }

   @Override
   public Modulo retornaObjModulo(Modulo idmodulo) {
      return this.moduloMapper.retornaObjModulo(idmodulo);
   }

   @Override
   public Integer updateModulo(Modulo idmodulo) {
      return this.moduloMapper.updateModulo(idmodulo);
   }

   @Override
   public Integer insertaModulo(Modulo idmodulo) {
      new Modulo();
      Integer cat = 0;

      try {
         return this.moduloMapper.insertaModulo(idmodulo);
      } catch (Exception var8) {
         System.out.println(this.getClass().getSimpleName() + " " + var8.getMessage());
         return cat;
      } finally {
         ;
      }
   }

   @Override
   public Integer eliminaModulo(Modulo idmodulo) {
      return this.moduloMapper.eliminaModulo(idmodulo);
   }
}
