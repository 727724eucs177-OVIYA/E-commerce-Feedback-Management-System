package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService service;
    
    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user)
    {
        return new ResponseEntity<>(service.addUser(user),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<User>>getAllUsers()
    {
        return new ResponseEntity<>(service.getAllUsers(),HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<User>getUserById(@PathVariable Long id){
        return new ResponseEntity<>(service.getUserById(id),HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(
        @PathVariable Long id,
        @RequestBody User user)
        {
            return new ResponseEntity<>(service.updateUser(id, user),HttpStatus.OK);
        }
    @GetMapping("/role/{role}")
    public ResponseEntity<?>getUsersByRole(@PathVariable String role)
    {
        List<User> users=service.getUsersByRole(role);
        if(users.isEmpty())
        {
            return new ResponseEntity<>("No users found with role: "+role,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(users,HttpStatus.OK);
    }
   @GetMapping("/username/{username}/role/{role}")
   public ResponseEntity<?>getUserByUsernameAndRole(
    @PathVariable String username,
    @PathVariable String role)
    {
        List<User> users=service.getUserByUsernameAndRole(username,role);
        if(users.isEmpty())
        {
            return new ResponseEntity<>("User not found",HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(users,HttpStatus.OK);
    }


    

}
