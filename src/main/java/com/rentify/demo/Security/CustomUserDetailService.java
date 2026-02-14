package com.rentify.demo.Security;

import com.rentify.demo.Dao.UserDao;
import com.rentify.demo.Entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailService implements UserDetailsService{

    private UserDao userDao;

    public CustomUserDetailService(UserDao userDao){
        this.userDao=userDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {


       User user=userDao.findByUserName(username)
               .orElseThrow(() ->
                new UsernameNotFoundException("User not found: " + username));


       Set<GrantedAuthority> authorities=user.getRoles()
               .stream()
               .map(role -> new SimpleGrantedAuthority(role.getRole()))
               .collect(Collectors.toSet());


       return new org.springframework.security.core.userdetails.User(
               user.getUserName(),
               user.getPassword(),
               authorities
       );
    }
}
