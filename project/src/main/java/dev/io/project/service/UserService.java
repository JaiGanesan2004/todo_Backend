package dev.io.project.service;

import dev.io.project.models.User;
import dev.io.project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;

    public User createUser(User user){
        return userRepo.save(user);
    }

    public User getUserById(Long id){
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException());
    }


}
