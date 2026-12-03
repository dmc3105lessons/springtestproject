package ru.dmc3105.sprinttestproject.presentation.web.response.user;

import ru.dmc3105.sprinttestproject.application.view.user.UserView;
import ru.dmc3105.sprinttestproject.domain.model.user.User;

import java.util.List;

public record UserResponse(
        Long id,
        String name,
        int age
) {
    public static UserResponse of(UserView view) {
        return new UserResponse(view.id(), view.name(), view.age());
    }

    public static List<UserResponse> of(List<UserView> views) {
        return views.stream().map(UserResponse::of).toList();
    }
}
