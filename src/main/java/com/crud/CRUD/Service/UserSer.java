package com.crud.CRUD.Service;


import com.crud.CRUD.Model.Users;
import com.crud.CRUD.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.stereotype.Service;


import java.util.List;


@Service
@RequiredArgsConstructor

public class UserSer {

//    @Autowired
    private final UserRepo userRepo;
    @Autowired
    private AuthenticationManager authenticationManager;
//    @Autowired
//    private UserRepo repo;
    @Autowired
    private JWTService jwtService;
//    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);


    public Users addUsers(Users users) {
        return userRepo.save(users);

    }

    public Users updateUser(Long id, Users users) {
        Users u1 = getById(id);
//        u1.setId(users.getId());
        u1.setUsername(users.getUsername());
        u1.setEmail(users.getEmail());
        u1.setAge(users.getAge());
        u1.setContactNo(users.getContactNo());
        u1.setDepartment(users.getDepartment());
        u1.setGender(users.getGender());

        return userRepo.save(u1);


    }

    public void deleteUser(Long id) {

        userRepo.deleteById(id);
    }

    public Users getById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<Users> getinfo() {

        return userRepo.findAll();
    }



}
