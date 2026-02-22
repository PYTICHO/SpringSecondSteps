package com.example.second.controller;

import java.util.List;

import com.example.second.repository.User;
import com.example.second.service.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController        // Добавляем эту аннотацию везде к классам, где GET или POST и т.д запросы
@RequestMapping(path = "api/users")
public class UserController {

    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }



    @GetMapping
	public List<User> findAll() {
        return userService.findAll();
	}

    @PostMapping
    public User create(@RequestBody User user) {
        return userService.create(user);
    }

    @DeleteMapping(path = "{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    @PutMapping(path = "{id}")
    public User update(
        @PathVariable Long id,
        @RequestParam(required = false) String email,
        @RequestParam(required = false) String name
    ) {
        return userService.update(id, email, name);
    }

}
