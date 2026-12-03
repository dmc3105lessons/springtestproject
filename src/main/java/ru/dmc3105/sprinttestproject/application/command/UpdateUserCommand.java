package ru.dmc3105.sprinttestproject.application.command;

public record UpdateUserCommand(
        Long id,
        String name,
        int age
) {

}
