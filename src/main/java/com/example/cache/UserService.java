package com.example.cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;



@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    @Cacheable(value = "users", key = "#id")
    public User getUserById(Long id) {
        System.out.println("Fetch from db " + id);
        return userRepository.findById(id).orElse(null);
    }


    @CachePut(value = "users", key = "#user.id")
    public User updateUser(User user) {
        System.out.println("Update user DB and cache " + user.getId());
        return userRepository.save(user);
    }


    @CacheEvict(value = "users", key = "#id")
    public void deleteUser(Long id) {
        System.out.println("Delete user from DB and cache " + id);
        userRepository.deleteById(id);
    }


}