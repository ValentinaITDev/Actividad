package com.actividad;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/usuario")
    public UserDTO createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/usuarios")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/usuario/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/params")
    public Map<String, String> getNameFromParams(@RequestParam String nombre, @RequestParam String apellido) {
        String nombreCompleto = nombre + " " + apellido;
        return Map.of("nombreCompleto", nombreCompleto);
    }
}
