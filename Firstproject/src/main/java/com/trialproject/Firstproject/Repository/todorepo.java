package com.trialproject.Firstproject.Repository;

import com.trialproject.Firstproject.Model.todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface todorepo extends JpaRepository<todo , Integer> {


}
