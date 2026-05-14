package com.crud.CRUD.Repository;

import com.crud.CRUD.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Users,Long> {

//    List<Users> findAll();
//    Optional<Users> findById(Long id);
//    void deleteById(Long id);
//    Users save(Users users);

    Optional<Users> findByUsername(String username);










    //    List<User> findByUsername(String username);
//    Optional<Users> getById(int id);
//    Optional<Users> getByUsername(String username);
//    List<User> findByemail(String email);
//    Optional<User> findByUsernameAndemail(String username, String email);

//    List<User> findByUsernameAndemail(String username,String email);;


}
