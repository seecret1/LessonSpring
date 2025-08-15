package com.github.seecret.spring_web_example.web.controller;

import com.github.seecret.spring_web_example.model.User;
import com.github.seecret.spring_web_example.service.UserService;
import com.github.seecret.spring_web_example.web.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers(
            @RequestHeader(name = "X-Need-Size", defaultValue = "false")
            Boolean needSize
    ) {
        List<UserDto> users = userService.findAll()
                .stream()
                .map(this::toDto)
                .toList();

        if (needSize) {
            HttpHeaders headers = new HttpHeaders();
            headers.add("X-User-List-Size",
                    String.valueOf(users.size()));

            return new ResponseEntity<>(users, headers, HttpStatus.OK);
        }

        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserByID(@PathVariable String id) {
        var user = userService.findById(id);
        return ResponseEntity.ok(toDto(user));
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto user) {
        var createUser = userService.create(toEntity(user));
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(createUser));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable String id, @RequestBody UserDto user) {
        var updateUser = userService.update(id, toEntity(user));
        return ResponseEntity.ok(toDto(updateUser));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private UserDto toDto(User user) {
        return new UserDto(user.getId(), user.getName(), user.getAge());
    }

    private User toEntity(UserDto userDto) {
        return new User(userDto.getId(), userDto.getName(), userDto.getAge());
    }
}
