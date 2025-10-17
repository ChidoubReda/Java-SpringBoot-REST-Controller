package ma.emsi.chidoub.tp_rest.controller;


import ma.emsi.chidoub.tp_rest.model.User;
import ma.emsi.chidoub.tp_rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {

    private UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/{p}")
    public User getUser(@PathVariable("p") int id) {
        User user = userService.getUser(id);
        if(user != null) {
            return user;
        }
        return null;
    }

    @GetMapping("/users" )
    public List<User> getAllUsers() {
        return userService.getUsers();
    }

}
