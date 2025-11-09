package com.trialproject.User.Controller;

import com.trialproject.User.Model.User;
import com.trialproject.User.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class userControler {

    @Autowired
    UserService userservice;


    @GetMapping("/users")
    public ResponseEntity<?> getUsers(){

        return new ResponseEntity<>(userservice.getuser() , HttpStatus.OK);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<Optional<User>> getUserById(@PathVariable int id){
        return new ResponseEntity<>(userservice.getuserbyid(id) , HttpStatus.OK);
    }

    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@RequestBody User user){

        return new ResponseEntity<>(userservice.addUserService(user) , HttpStatus.CREATED);
    }

    @GetMapping("/users_kafka/{id}")
    public ResponseEntity<?> getUserByIdkafka(@PathVariable int id){
        return new ResponseEntity<>(userservice.getuserbyidkafka(id) , HttpStatus.OK);
    }








}
