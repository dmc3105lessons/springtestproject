package ru.dmc3105.sprinttestproject.presentation.web.response.user;

import ru.dmc3105.sprinttestproject.domain.model.user.User;

public record UserResponse(
        Long id,
        String name,
        int age
) {
    public static UserResponse of(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getAge());
    }
}
