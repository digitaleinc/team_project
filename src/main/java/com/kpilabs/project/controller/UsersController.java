package com.kpilabs.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.kpilabs.project.Models.DefaultUser;
import com.kpilabs.project.Service.UserService;
import com.kpilabs.project.Models.*;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UsersController {

  UserService userService;

  @Autowired
  public UsersController(UserService userService){
    this.userService = userService;
  }

    @GetMapping("/all")
    public String user(Model model)
    {
        model.addAttribute("users", userService.getAllUsers());
        return "users";
    }

    @RequestMapping(value="/{id}", method = RequestMethod.GET)
    public String userInfo(@PathVariable int id, Model model) {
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

    @GetMapping("/new")
    public String createNewUser(Model model)
    {
        model.addAttribute("user", new DefaultUser());
        return "user_new";
    }

    @PostMapping("/")
    public String postNewUser(@ModelAttribute("user") DefaultUser user)
    {
        userService.save(user);
        return "redirect:/users/all";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable int id, Model model)
    {
        model.addAttribute("user", userService.getUserById(id));
        return "user_edit";
    }

    @PatchMapping("/{id}")
    public String updateUser(@PathVariable int id, @ModelAttribute("user") DefaultUser user)
    {
        this.userService.update(user, id);
        return "redirect:/users/" + id;
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id){
      this.userService.remove(id);
      return "redirect:/users/all";
    }

    @PatchMapping("/makeadmin/{id}")
    public String makeAdmin(@PathVariable int id)
    {
        this.userService.giveAdminToPerson(id);
        return "redirect:/users/all";
    }

    @PatchMapping("/makeuser/{id}")
    public String makeDefaultUser(@PathVariable int id)
    {
        this.userService.makeAdminDefault(id);
        return "redirect:/users/all";
    }
}
