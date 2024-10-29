package com.kpilabs.project.Repository;

import org.springframework.stereotype.Repository;
import com.kpilabs.project.Models.*;
import java.util.*;

@Repository
public class UserRepository{

    List<User> users = new ArrayList<>();
    private static int userAmount = 0;

    public UserRepository()
    {
        users.add(new DefaultUser(userAmount+1, "Bob", "Roberts", "bob2024", "abc123"));
        userAmount++;
        users.add(new DefaultUser(userAmount+1, "Sponge Bob", "Squarepants", "sponge2020", "bikinibottom"));
        userAmount++;
        users.add(new DefaultUser(userAmount+1, "Jane", "Doe", "jd123", "123"));
        userAmount++;
        users.add(new Admin(userAmount+1, "John", "Doe", "admin1", "12345"));
        userAmount++;
    }


    public List<User> findAll()
    {
        return new ArrayList<>(users);
    }

    public void save(User user)
    {
        user.setId(userAmount + 1);
        userAmount++;
        users.add(user);
        System.out.println("Default user saved");
    }

    public void delete(int id)
    {
        if(users.removeIf(user -> user.getId() == id)){
            userAmount--;
            this.restartIdentity();
        }
    }

    public void update(int id, User changedUser){
        this.users.get(id - 1).setName(changedUser.getName());
        this.users.get(id - 1).setSurname(changedUser.getSurname());
        this.users.get(id - 1).setLogin(changedUser.getLogin());
        this.users.get(id - 1).setPassword(changedUser.getPassword());
    }

    public Optional<User> findById(final int id)
    {
        return users.stream()
        .filter(user -> user.getId() == id)
        .findFirst();
    }

    public void giveAdminToPerson(final int id)
    {
        User toBeAdmined = this.findById(id).get();
        Admin adminUser = new Admin();
        adminUser.setId(toBeAdmined.getId());
        adminUser.setLogin(toBeAdmined.getLogin());
        adminUser.setName(toBeAdmined.getName());
        adminUser.setSurname(toBeAdmined.getSurname());
        adminUser.setPassword(toBeAdmined.getPassword());
        this.delete(id);
        this.save(adminUser);
    }

    public void refuseAdminToPerson(final int id){
        User toRefuseAdmin = this.findById(id).get();
        DefaultUser newUser = new DefaultUser();
        newUser.setId(toRefuseAdmin.getId());
        newUser.setLogin(toRefuseAdmin.getLogin());
        newUser.setName(toRefuseAdmin.getName());
        newUser.setSurname(toRefuseAdmin.getSurname());
        newUser.setPassword(toRefuseAdmin.getPassword());
        this.delete(id);
        this.save(newUser);
    }

    private void restartIdentity()
    {
        int counter = 1;
        for(User user : users){
            user.setId(counter);
            counter++;
        }
        userAmount = counter - 1;
    }

}
