package com.kpilabs.project.Service;

import com.kpilabs.project.Models.User;
import com.kpilabs.project.Models.DefaultUser;

import com.kpilabs.project.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.Optional;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(final int id)
    {
        return userRepository.findById(id);
    }

    public void save(User user){
        userRepository.save(user);
    }

    public void update(User user, int id){
        userRepository.update(id, user);
    }

    public void remove(int id){
        userRepository.delete(id);
    }

    public void giveAdminToPerson(int id){
        userRepository.giveAdminToPerson(id);
    }

    public void makeAdminDefault(int id){
        userRepository.refuseAdminToPerson(id);
    }

    @Bean
    @Scope("prototype")
    public DefaultUser createUser() {
        return new DefaultUser(3, "Jack", "Richy", "jakierich1222", "mystrongpassword12");
    }

    /*
     TODO: create admin user
        @Bean
        @Scope("prototype")
        public Admin createAdmin() {
            return new Admin(3, "Jack", "Richy", "jakierich1222", "mystrongpassword12");
        }
    */

}
