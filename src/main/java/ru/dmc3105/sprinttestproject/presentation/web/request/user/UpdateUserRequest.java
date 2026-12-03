package ru.dmc3105.sprinttestproject.presentation.web.request.user;

import ru.dmc3105.sprinttestproject.application.command.UpdateUserCommand;

public record UpdateUserRequest(
        Long id,
        String name,
        int age
) {
    public UpdateUserCommand toCommand()
    {
        return new UpdateUserCommand(id, name, age);
    }
}