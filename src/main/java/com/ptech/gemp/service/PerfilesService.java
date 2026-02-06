package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Perfiles;

public interface PerfilesService {
   List<Perfiles> retornaPerfiles();

   List<Perfiles> retornaPerfilesTodas();

   List<Perfiles> retornaPerfilesPorEstado(Perfiles var1);

   List<Perfiles> retornaPerfilesLikePorNombre(Perfiles var1);

   List<Pagina> retornaPaginasMapPorPerfil(Perfiles var1);

   List<Modulo> retornaPaginasMapPorPerfilAgrupado(Perfiles var1);

   Perfiles retornaObjPerfiles(Perfiles var1);

   Integer updatePerfiles(Perfiles var1);

   Integer insertaPerfiles(Perfiles var1);

   Integer eliminaPerfiles(Perfiles var1);
}
