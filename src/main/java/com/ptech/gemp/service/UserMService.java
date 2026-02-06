package com.ptech.gemp.service;

import java.util.List;
import com.ptech.gemp.domain.User;

public interface UserMService {
   Integer insertaUsuario(User var1);

   List<User> retorna();
}
