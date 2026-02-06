package com.ptech.gemp.service.impl;

import java.util.ArrayList;
import java.util.List;
import jakarta.annotation.Resource;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Pagination;
import com.ptech.gemp.domain.Perfiles;
import com.ptech.gemp.mappers.PaginaMapper;
import com.ptech.gemp.service.PaginaService;
import org.springframework.stereotype.Service;

@Service("paginaService")
public class PaginaServiceImpl implements PaginaService {
   @Resource(
      name = "paginaMapper"
   )
   PaginaMapper paginaMapper;

   @Override
   public List<Pagina> retornaPagina() {
      new ArrayList();
      return this.paginaMapper.retornaPagina();
   }

   @Override
   public List<Pagina> retornaPaginaTodas() {
      new ArrayList();
      return this.paginaMapper.retornaPaginaTodas();
   }

   @Override
   public List<Pagina> retornaPaginaLikePorNombre(Pagina idpagina) {
      new ArrayList();
      return this.paginaMapper.retornaPaginaLikePorNombre(idpagina);
   }

   @Override
   public List<Pagina> retornaPaginaPorEstado(Pagina idpagina) {
      new ArrayList();
      new Pagination();
      Pagination pg = this.paginaMapper.retornaCantidadList(idpagina);
      List<Pagina> lsPagina = this.paginaMapper.retornaPaginaPorEstado(idpagina);
      if (lsPagina != null && lsPagina.size() > 0) {
         ((Pagina)lsPagina.get(0)).setCantidad(pg.getCantidad());
      }

      return lsPagina;
   }

   @Override
   public Pagina retornaObjPagina(Pagina idpagina) {
      return this.paginaMapper.retornaObjPagina(idpagina);
   }

   @Override
   public Integer updatePagina(Pagina idpagina) {
      return this.paginaMapper.updatePagina(idpagina);
   }

   @Override
   public Integer insertaPagina(Pagina idpagina) {
      return this.paginaMapper.insertaPagina(idpagina);
   }

   @Override
   public Integer eliminaPagina(Pagina idpagina) {
      return this.paginaMapper.eliminaPagina(idpagina);
   }

   @Override
   public List<Pagina> retornaPaginasMapPorPerfil(Perfiles p) {
      return this.paginaMapper.retornaPaginasMapPorPerfil(p);
   }
}
