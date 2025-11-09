package com.trialproject.User.Service;

import com.trialproject.User.Model.User;
import com.trialproject.User.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepo userrepo;
    @Autowired
    KafkaTemplate<String ,String> kafkatemplate;


    public List<User> getuser() {
        return userrepo.findAll();
    }

    public Optional<User> getuserbyid(int id) {
        return userrepo.findById(id);
    }

    public User addUserService(User user) {
        return userrepo.save(user);
    }

    public boolean getuserbyidkafka(int id) {
        this.kafkatemplate.send("test-topic", "amit1");
        return true;
    }
}
