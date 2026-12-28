package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import web.model.User;
import web.service.user.UserService;
import web.service.user.UserServiceImpl;

import javax.servlet.ServletRequest;
import javax.validation.Valid;


@Controller
@RequestMapping("/users")
public class UsersController {

    private UserService userService;

    @Autowired
    public UsersController(UserService userServiceImp) {
        this.userService = userServiceImp;
    }

    @GetMapping()
    public String getAllUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "users/allUsersPage";
    }

    @GetMapping("/user")
    public String getUserById(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "users/userPage";
    }

    @GetMapping("/new")
    public String newUser(@ModelAttribute("user") User user) {
        return "users/newUserForm";
    }

    @PostMapping
    public String createUser(@ModelAttribute("user") @Valid User user,
                             BindingResult bindingResult) {
        if(bindingResult.hasErrors()) return "users/newUserForm";


        userService.save(user);
        return "redirect:/users";
    }

    @GetMapping("/edit")
    public String editForm(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "users/editUserForm";
    }

    @PostMapping("/edit")
    public String updateUser(@ModelAttribute("user") @Valid User user,
                             BindingResult bindingResult) {
        if(bindingResult.hasErrors()) return "users/editUserForm";

        userService.update(user);
        return "redirect:/users/user?id=" + user.getId();
    }

    @GetMapping("/delete")
    public String tryDeleteUser(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "users/tryDeleteUserForm";
    }

    @PostMapping("/delete")
    public String confirmDeleteUser(@RequestParam("id") int id) {
        userService.delete(id);
        return "redirect:/users";
    }

}
