package com.ptech.gemp.service;

import java.util.Arrays;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ptech.gemp.domain.Users;
import com.ptech.gemp.mappers.UsersMapper;

import jakarta.annotation.Resource;

@Service
@Transactional
public class UserService implements UserDetailsService {
   @Resource(
      name = "usersMapper"
   )
   private UsersMapper usersMapper;

   @Override
   public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {
      Users users = this.usersMapper.findByUsername(s);
      if (users == null) {
         throw new UsernameNotFoundException("User doesn't exist!");
      } else {
         UserDetails f = new User(users.getUsername(), users.getPassword(), Arrays.asList(new SimpleGrantedAuthority(users.getRole())));
         return f;
      }
   }
}
