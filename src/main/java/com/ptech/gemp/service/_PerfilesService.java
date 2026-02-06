package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Pagina;
import com.ptech.gemp.domain.Perfiles;

public interface _PerfilesService {
   Integer insertarPerfiles(Perfiles var1);

   List<Perfiles> listarPerfiles();

   List<Pagina> listarPagina(Pagina var1);

   Integer actualizarPerfiles(Perfiles var1);

   Integer eliminarPerfiles(Perfiles var1);

   Integer insertarPerfilesPagina(Pagina var1);

   Integer eliminarPerfilesPagina(Pagina var1);
}
