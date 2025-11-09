package com.trialproject.Firstproject.Service;


import com.trialproject.Firstproject.Model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(name = "User" , url = "http://localhost:8090")
public interface UserInterface {


    @GetMapping("/users/{id}")
    public ResponseEntity<Optional<User>> getUserById(@PathVariable int id);


}
