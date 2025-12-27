package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    public User addUser(User user)
    {
        return repo.save(user);
    }
    public List<User>getAllUsers()
    {
        return repo.findAll();
    }
    public User getUserById(long id)
    {
        return repo.findById(id).orElse(null);
    }
    
    public User updateUser(long id,User user)
    {
        User existing=repo.findById(id).orElse(null);
        if(existing != null)
        {
            existing.setUserName(user.getUserName());
            existing.setEmail(user.getEmail());
            existing.setRole(user.getRole());
            return repo.save(existing);
        }
        return null;
    }
    public List<User>getUsersByRole(String role)
    {
        return repo.findByRole(role);
    }
    public List<User>getUserByUsernameAndRole(String username,String role)
    {
        return repo.findByUserNameAndRole(username, role);
    }
        

}
