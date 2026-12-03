package ru.dmc3105.sprinttestproject.presentation.web.request.user;

import ru.dmc3105.sprinttestproject.application.command.RegisterUserCommand;

public record RegisterUserRequest(
        String name,
        int age
) {
    public RegisterUserCommand toCommand () {
        return new RegisterUserCommand(name, age);
    }
}
