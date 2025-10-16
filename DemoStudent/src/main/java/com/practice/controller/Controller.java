package com.practice.controller;

import com.practice.model.Users1;
import com.practice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    private UserService service;


    @PostMapping("/users1")
    public ResponseEntity<Users1> add(@RequestBody Users1 user){
        Users1 u1= service.add(user);
        if(u1!=null)
      return  new ResponseEntity<>(user,HttpStatus.OK);
else
    return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);
    }



    @GetMapping("/users1")
    public ResponseEntity<List<Users1>> get(){
    List<Users1> list = service.get();
    if(list!=null)
    return new ResponseEntity<>(list,HttpStatus.OK);
    else
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }


    @GetMapping("/users1/{roll}")
    public ResponseEntity<Users1> findById(@PathVariable int roll){
      Users1 us=  service.findById(roll);
      if(us!=null)
          return new ResponseEntity<>(us,HttpStatus.OK);
      else
          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/users1/{roll}")
    public ResponseEntity<?> delete(@PathVariable int roll){
        Users1 us=service.findById(roll);
        if(us!=null) {
            service.delete(roll);
            List  list=service.get();
            return new ResponseEntity<>(list,HttpStatus.OK);
        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PutMapping("/users1/{roll}")
    public ResponseEntity<Users1> update (@PathVariable int roll,@RequestBody Users1 user){
        Users1 us=service.findById(roll);
        if(us!=null)
        {
            Users1 us1=service.update(user);
            return new ResponseEntity<>(us1,HttpStatus.OK);

        }
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
