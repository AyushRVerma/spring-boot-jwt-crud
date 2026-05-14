package com.crud.CRUD.Controller;



import com.crud.CRUD.Model.Users;
import com.crud.CRUD.Service.AuthenticationService;
import com.crud.CRUD.Service.UserSer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/org")
@RequiredArgsConstructor
public class Usercon {

//    @Autowired
    private final UserSer userservice;
    private final AuthenticationService authservice;

//@PostMapping("/add" )
//    public ResponseEntity<Users> addUsers(@Valid @RequestBody Users users){
//
//    Users Add = userservice.addUsers(users);
//    return ResponseEntity.status(HttpStatus.CREATED).body(Add);
//}
    @PostMapping("/register")
    public ResponseEntity<Users> register(@Valid @RequestBody Users user){

        return ResponseEntity.status(HttpStatus.CREATED).body(authservice.register(user));
    }

@GetMapping("/info")
 public ResponseEntity<List<Users>> getinfo(){

    List<Users> Uinfo = userservice.getinfo();
    if(userservice.getinfo().isEmpty()){
        return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(Uinfo);
}

@GetMapping("/info/{id}")
public ResponseEntity<Users> getById(@PathVariable Long id){

    return ResponseEntity.ok(userservice.getById(id));
}

@PutMapping("/update/{id}")
    public ResponseEntity<Users> updateUser(@PathVariable Long id , @Valid @RequestBody Users users ){
      return ResponseEntity.ok( userservice.updateUser(id, users));
}

@DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){

    userservice.deleteUser(id);
    return ResponseEntity.noContent().build();
}


    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Users user){

        return ResponseEntity.ok(authservice.verify(user));
    }


}
