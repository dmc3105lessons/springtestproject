package ru.dmc3105.sprinttestproject.application.view.user;

import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.presentation.web.response.user.UserResponse;

import java.util.List;

public record UserView (
        Long id,
        String name,
        int age
) {
    public static UserView of(User user) {
        return new UserView(user.getId(), user.getName(), user.getAge());
    }
    public static List<UserView> of(List<User> users) {
        return users.stream().map(UserView::of).toList();
    }
}
