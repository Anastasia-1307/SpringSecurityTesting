package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.UserDto;
import org.example.exception.UserNotFound;
import org.example.mapper.UserMapper;
import org.example.model.ERole;
import org.example.model.UserModel;
import org.example.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public UserDto registerUser(@RequestParam String username,
                                @RequestParam String email,
                                @RequestParam String password,
                                @RequestParam Set<ERole> roles) {

        UserModel saved = userService.registerUser(username, email, password, roles);
        return UserMapper.toDTO(saved);
    }

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{username}")
    public UserDto getUserByUsername(@PathVariable String username) {

        UserModel user = userService.getUserByUsername(username);
        if (user == null) {
            throw new UserNotFound("User-ul " + username + " nu există");
        }

        return UserMapper.toDTO(user);
    }
}
