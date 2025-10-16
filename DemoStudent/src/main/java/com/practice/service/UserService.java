package com.practice.service;

import com.practice.model.Users1;
import com.practice.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;



    public List<Users1> get() {
       return  repo.findAll();
    }

    public Users1 findById(int roll) {
        return repo.findById(roll).orElse(null);
    }

    public void delete(int roll) {
        repo.deleteById(roll);
    }

    public Users1 add(Users1 user) {
         return repo.save(user);
    }

    public Users1 update(Users1 user) {
        return repo.save(user);
    }
}
