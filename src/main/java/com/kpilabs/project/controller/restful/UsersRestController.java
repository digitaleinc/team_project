package com.kpilabs.project.controller.restful;


import com.kpilabs.project.Models.DefaultUser;
import com.kpilabs.project.Models.User;
import com.kpilabs.project.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    @Operation(summary = "Create new user in database", description = "Method provides ability of creation new user")
    @PostMapping("/rest/users/")
    public User postUser(
            @Parameter(description = "Name of new user", required = true)
            @RequestParam @RequestBody String name,
            @Parameter(description = "Surname of new user", required = true)
            @RequestParam @RequestBody String surname,
            @Parameter(description = "Login of new user", required = true)
            @RequestParam @RequestBody String login,
            @Parameter(description = "Password of new user", required = true)
            @RequestParam @RequestBody String password) {
        DefaultUser user = new DefaultUser();
        user.setName(name);
        user.setSurname(surname);
        user.setLogin(login);
        user.setPassword(password);
        this.userService.save(user);
        return user;
    }


    @Operation(summary = "Change existing user", description = "Method provides functionality to change existing in database user.")
    @PatchMapping("/rest/users")
    public User patchUser(
            @Parameter(description = "Id of user you want to edit", required = true)
            @RequestParam @RequestBody int id,
            @Parameter(description = "New name of user", required = false)
            @RequestParam @RequestBody String name,
            @Parameter(description = "New surname of user", required = false)
            @RequestParam @RequestBody String surname,
            @Parameter(description = "New login of user", required = false)
            @RequestParam @RequestBody String login,
            @Parameter(description = "New password of user", required = false)
            @RequestParam @RequestBody String password){
        User user = userService.getUserById(id).orElse(null);
        if(user == null){
            return user;
        }

        if(!name.isEmpty()||(!name.equals(user.getName()))){
            user.setName(name);
        }
        if(!surname.isEmpty()||(!surname.equals(user.getSurname()))){
            user.setSurname(surname);
        }
        if(!login.isEmpty()||(!login.equals(user.getLogin()))){
            user.setLogin(login);
        }
        if(!password.isEmpty()||(!password.equals(user.getPassword()))){
            user.setPassword(password);
        }

        userService.update(user, id);
        return user;
    }
}
