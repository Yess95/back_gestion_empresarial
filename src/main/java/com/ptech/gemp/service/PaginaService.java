package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Perfiles;

public interface PaginaService {
   List<Pagina> retornaPagina();

   List<Pagina> retornaPaginaTodas();

   List<Pagina> retornaPaginaPorEstado(Pagina var1);

   List<Pagina> retornaPaginaLikePorNombre(Pagina var1);

   List<Pagina> retornaPaginasMapPorPerfil(Perfiles var1);

   Pagina retornaObjPagina(Pagina var1);

   Integer updatePagina(Pagina var1);

   Integer insertaPagina(Pagina var1);

   Integer eliminaPagina(Pagina var1);
}
