package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Perfilespaginas;

public interface PerfilespaginasService {
   List<Perfilespaginas> retornaPerfilespaginas();

   List<Perfilespaginas> retornaPerfilespaginasTodas();

   List<Perfilespaginas> retornaPerfilespaginasPorEstado(Perfilespaginas var1);

   List<Perfilespaginas> retornaPerfilespaginasPorPerfil(Perfilespaginas var1);

   List<Perfilespaginas> retornaPerfilespaginasLikePorNombre(Perfilespaginas var1);

   Perfilespaginas retornaObjPerfilespaginasPorIdPerIdPagina(Perfilespaginas var1);

   Perfilespaginas retornaObjPerfilespaginas(Perfilespaginas var1);

   Integer updatePerfilespaginas(Perfilespaginas var1);

   Integer insertaPerfilespaginas(Perfilespaginas var1);

   Integer insertaPerfilespaginaslist(List<Perfilespaginas> var1);

   Integer eliminaPerfilespaginas(Perfilespaginas var1);
}
