package com.trialproject.User.Repository;

import com.trialproject.User.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Integer> {
}
