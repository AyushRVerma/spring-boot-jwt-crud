package com.crud.CRUD.Service;


import com.crud.CRUD.Model.UserPrincipal;
import com.crud.CRUD.Model.Users;

import com.crud.CRUD.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    @Autowired
private UserRepo userRepo;
    @Autowired
private AuthenticationManager authenticationManager;
    @Autowired
private JWTService jwtService;
    @Autowired
    private UserSer userservice;

//    @Autowired
//   private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder() ;
//
//    public AuthenticationService(BCryptPasswordEncoder encoder) {
//        this.encoder = encoder;

//    }
private final PasswordEncoder encoder;

    public AuthenticationService(PasswordEncoder encoder) {
        this.encoder = encoder;
    }

    public Users register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
//        System.out.println(encoder.encode("ayu"));
        return userRepo.save(user);
    }

    public String verify(Users user) {
        Authentication authentication =
                authenticationManager.authenticate
                        (new UsernamePasswordAuthenticationToken
                                (user.getUsername(), user.getPassword()));

        if (authentication.isAuthenticated()) {
            Users fullUser = userRepo.findByUsername(user.getUsername()).orElseThrow();
            UserPrincipal principal = new UserPrincipal(fullUser);
            return jwtService.generateToken(principal);

        }
        return "failure";
    }

}
