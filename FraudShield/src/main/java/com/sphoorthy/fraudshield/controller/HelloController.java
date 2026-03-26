package com.sphoorthy.fraudshield.controller;

import com.sphoorthy.fraudshield.model.AppInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import com.sphoorthy.fraudshield.model.MessageRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.sphoorthy.fraudshield.model.User;
import java.util.List;
import com.sphoorthy.fraudshield.service.UserService;

@RestController
public class HelloController {

    private final UserService userService;

    public HelloController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, FraudShield is running!";
    }

    @GetMapping("/bye")
    public String sayBye() {
        return "Goodbye from FraudShield!";
    }

    @GetMapping("/status")
    public String status() {
        return "FraudShield backend is active.";
    }

    @GetMapping("/app-info")
    public AppInfo appInfo() {
        return new AppInfo("FraudShield", "Backend is running", "v1", "Sphoorthy");
    }

    @GetMapping("/hello/{name}")
    public String greetUser(@PathVariable String name) {
        return "Hello, " + name + "! Welcome to FraudShield.";
    }

    @GetMapping("/welcome")
    public String welcomeUser(@RequestParam String name) {
        return "Welcome, " + name + "!";
    }

    @PostMapping("/echo")
    public String echoMessage(@RequestBody MessageRequest request) {
        return "You sent: " + request.getMessage();
    }

    @GetMapping("/user")
    public User getUser() {
        return new User(1L, "Sphoorthy", "sphoorthy@example.com");
    }

//    @GetMapping("/users")
//    public List<User> getUsers() {
//        return List.of(
//                new User(1L, "Sphoorthy", "sphoorthy@example.com"),
//                new User(2L, "Anaisha", "anaisha@example.com"),
//                new User(3L, "Vedansh", "vedansh@example.com")
//        );
//    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

//    @PostMapping("/users")
//    public User createUser(@RequestBody User user) {
//        return user;
//    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return userService.addUser(user);
    }

}
