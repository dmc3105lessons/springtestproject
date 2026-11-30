package ru.dmc3105.sprinttestproject.response;

import ru.dmc3105.sprinttestproject.model.User;

public record UserResponse(
        Long id,
        String name,
        int age
) {
    public static UserResponse of(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getAge());
    }
}
