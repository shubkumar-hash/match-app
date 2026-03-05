package com.example.match_app.controller;

import com.example.match_app.model.User;
import com.example.match_app.model.dto.MatchRequest;
import com.example.match_app.model.dto.MatchResponse;
import com.example.match_app.model.dto.UserRequest;
import com.example.match_app.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users")
    public User createUser(@RequestBody UserRequest request) {
        return userService.createUser(request.getName(), request.getInterests());
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/match")
    public MatchResponse matchUsers(@RequestBody MatchRequest request) {
        double percentage = userService.calculateMatch(
                request.getUserId1(),
                request.getUserId2()
        );
        return new MatchResponse(percentage);
    }
}
