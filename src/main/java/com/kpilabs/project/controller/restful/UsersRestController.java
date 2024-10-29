package com.kpilabs.project.controller.restful;


import com.kpilabs.project.Models.User;
import com.kpilabs.project.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Tag(name="Users", description = "The controller which provides access of an admin user to all of the users available in the system")
public class UsersRestController {

    UserService userService;

    @Autowired
    public UsersRestController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/rest/users")
    @Operation(summary = "Receive all users", description = "Method provides all the information relevant about current users in the system")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @Operation(summary = "Receive the instance", description = "Method provides the information about user received by the passed id.")
    @GetMapping("/rest/users/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id).orElse(null);
    }
}
