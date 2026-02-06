package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.Modulo;
import com.ptech.gemp.domain.Users;

public interface UsersService {
   Integer insertUsers(Users var1);

   Integer verificarUsername(Users var1);

   List<Users> listUltUser();

   List<Users> retornaUsuarios(Users var1);

   Users retornaUsuariosxIdUsuario(Users var1);

   Integer eliminaUsuario(Users var1);

   Integer actualizarUser(Users var1);

   Users findUsername(Users var1);

   List<Modulo> retornaModulosPaginasPorPerfil(Users var1);

   Users loginUsers(Users var1);
}
