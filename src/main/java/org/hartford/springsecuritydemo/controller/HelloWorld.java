package org.hartford.springsecuritydemo.controller;

import org.hartford.springsecuritydemo.model.myUser;
import org.hartford.springsecuritydemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class HelloWorld {

    @Autowired
    private UserService userService;
    @GetMapping("/hello")
    public String sayHello(){
        return "Hello";
    }
    @PostMapping("/add")
    public myUser addUser(@RequestBody myUser u){
        return userService.addUser(u);
    }
}
