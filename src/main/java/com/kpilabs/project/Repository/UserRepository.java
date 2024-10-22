package com.kpilabs.project.Repository;

import org.springframework.stereotype.Repository;
import com.kpilabs.project.Models.*;
import java.util.*;

@Repository
public class UserRepository{

    List<User> users = new ArrayList<>();

    public UserRepository()
    {
        users.add(new DefaultUser(1, "Bob", "Roberts", "bob2024", "abc123"));
        users.add(new DefaultUser(2, "Sponge Bob", "Squarepants", "sponge2020", "bikinibottom"));
        users.add(new DefaultUser(3, "Jane", "Doe", "jd123", "123"));
        users.add(new Admin(4, "John", "Doe", "admin1", "12345"));
    }

    public List<User> findAll()
    {
        return new ArrayList<>(users);
    }

    public void save(User user)
    {
        users.add(user);
        System.out.println("Default user saved");
    }

    public void delete(int id)
    {
        users.removeIf(user -> user.getId() == id);
    }


    public Optional<User> findById(final int id)
    {
        return users.stream()
        .filter(user -> user.getId() == id)
        .findFirst();
    }

}
