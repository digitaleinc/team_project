package com.kpilabs.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.kpilabs.project.Models.DefaultUser;
import com.kpilabs.project.Service.UserService;
import com.kpilabs.project.Models.*;
import java.util.Optional;

@Controller
public class UsersController {

  UserService userService;

  @Autowired
  public UsersController(UserService userService){
    this.userService = userService;
  }

  @GetMapping("/users")
    public String user(Model model)
    {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @RequestMapping(value="/user/{id}", method = RequestMethod.GET)
    public String userInfo(@PathVariable int id, Model model)
    {
        Optional<User> gotUser = userService.getUserById(id);
        model.addAttribute("user", gotUser);
        String type = null;
        if(gotUser.isPresent())
        {
            if(gotUser.get() instanceof DefaultUser)
            {
                type = "default";
            }
            if (gotUser.get() instanceof Admin) {
                type = "admin";
            }
        }
        model.addAttribute("typeOfUser", type);

        return "userInfo";
    }
}
