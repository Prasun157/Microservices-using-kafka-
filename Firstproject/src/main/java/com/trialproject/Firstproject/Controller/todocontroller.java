package com.trialproject.Firstproject.Controller;


import com.trialproject.Firstproject.Model.User;
import com.trialproject.Firstproject.Model.todo;
import com.trialproject.Firstproject.Repository.todorepo;
import com.trialproject.Firstproject.Service.UserInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

@RestController
public class todocontroller {

    @Autowired
    todorepo repo;

    @Autowired
    UserInterface userinterface;

    @GetMapping("/show")
    public ResponseEntity<?> showtodo(){

        return ResponseEntity.ok(repo.findAll());
    }
    @PostMapping("/add")
    public ResponseEntity<?> Add(@RequestBody todo Todo){


    return new ResponseEntity<>( repo.save(Todo), HttpStatus.CREATED);
//        return ResponseEntity.created().body();
    }

    @PutMapping("/taskdone/{taskid}")
    public ResponseEntity<?> TaskDone(@PathVariable Integer taskid , @RequestParam Integer id ){

        User user = userinterface.getUserById(id).getBody().get();
        todo task = repo.getById(taskid);

        if(user!=null && user.getPremium() == true){
            task.setStatus(true);
            repo.save(task);
            return new ResponseEntity<>("Done" , HttpStatus.OK);


        }



        return new ResponseEntity<>( "Failed ", HttpStatus.UNAUTHORIZED);




    }




}
