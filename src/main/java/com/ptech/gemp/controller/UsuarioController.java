package com.ptech.gemp.controller;

import java.util.List;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import com.ptech.gemp.domain.User;
import com.ptech.gemp.service.UserMService;
import com.ptech.gemp.config.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/admin/usuarios"})
public class UsuarioController {
   @Resource(
      name = "userMService"
   )
   private UserMService userMService;
   
   @Autowired
   private JwtTokenProvider jwtTokenProvider;

   @RequestMapping(
      method = {RequestMethod.GET}
   )
   public List<User> retornaUsuarioM(HttpServletRequest httpServletRequest) {
      String authorizationHeader = httpServletRequest.getHeader("Authorization");
      if (authorizationHeader != null) {
         String token = authorizationHeader.replace("Bearer", "").trim();
         if (jwtTokenProvider.validateToken(token)) {
            String username = jwtTokenProvider.getUsernameFromToken(token);
            System.out.println("Usuario autenticado: " + username);
         }
      }

      return this.userMService.retorna();
   }
}
