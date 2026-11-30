package ru.dmc3105.sprinttestproject.controller;

import org.springframework.web.bind.annotation.*;
import ru.dmc3105.sprinttestproject.data.JpaUserRepository;
import ru.dmc3105.sprinttestproject.data.UserRepository;
import ru.dmc3105.sprinttestproject.model.User;
import ru.dmc3105.sprinttestproject.request.RegisterUserRequest;
import ru.dmc3105.sprinttestproject.request.UpdateUserRequest;
import ru.dmc3105.sprinttestproject.response.UserResponse;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<UserResponse> getAllUser() {
        return repository.getAll().stream().map(UserResponse::of).toList();
    }

    @GetMapping("/{id}")
    public UserResponse findUser(@PathVariable Long id) {
        return UserResponse.of(repository.getById(id));
    }

    @PostMapping
    public UserResponse createUser(@RequestBody RegisterUserRequest request) {
        var user = User.builder()
                .name(request.name())
                .age(request.age())
                .build();

        repository.save(user);
        return UserResponse.of(user);
    }

    @PutMapping
    public UserResponse updateUser(@RequestBody UpdateUserRequest request) {
        var userToUpdate = repository.getById(request.id());
        userToUpdate.setName(request.name());
        userToUpdate.setAge(request.age());
        repository.save(userToUpdate);
        return UserResponse.of(userToUpdate);
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id) {
        var user = repository.getById(id);
        repository.delete(user);
        return Map.of("status", "ok");
    }
}
