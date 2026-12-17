package ru.dmc3105.sprinttestproject.presentation.web.controller.user;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.dmc3105.sprinttestproject.application.services.user.UserService;
import ru.dmc3105.sprinttestproject.presentation.web.request.user.RegisterUserRequest;
import ru.dmc3105.sprinttestproject.presentation.web.request.user.UpdateUserRequest;
import ru.dmc3105.sprinttestproject.presentation.web.response.user.UserResponse;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;

    @GetMapping
    public List<UserResponse> getAllUser() {
        return UserResponse.of(service.getAll());
    }

    @GetMapping("/{id}")
    public UserResponse findUser(@PathVariable Long id) {
        return UserResponse.of(service.getById(id));
    }

    @PostMapping
    public UserResponse createUser(@RequestBody RegisterUserRequest request) {
        var user = service.createUser(request.toCommand());
        return UserResponse.of(user);
    }

    @PutMapping
    public UserResponse updateUser(@RequestBody UpdateUserRequest request) {
        var user = service.updateUser(request.toCommand());
        return UserResponse.of(user);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return Map.of("status", "ok");
    }
}
