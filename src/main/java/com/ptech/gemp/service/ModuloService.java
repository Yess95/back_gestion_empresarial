package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Modulo;

public interface ModuloService {
   List<Modulo> retornaModulo();

   List<Modulo> retornaModuloTodas();

   List<Modulo> retornaModuloPorEstado(Modulo var1);

   List<Modulo> retornaModuloLikePorNombre(Modulo var1);

   Modulo retornaObjModulo(Modulo var1);

   Integer updateModulo(Modulo var1);

   Integer insertaModulo(Modulo var1);

   Integer eliminaModulo(Modulo var1);
}
