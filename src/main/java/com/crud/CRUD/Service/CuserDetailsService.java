package com.crud.CRUD.Service;

import com.crud.CRUD.Model.UserPrincipal;
import com.crud.CRUD.Model.Users;

import com.crud.CRUD.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CuserDetailsService implements UserDetailsService {

    @Autowired
    public UserRepo repo;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return new UserPrincipal(user);


    }
}
