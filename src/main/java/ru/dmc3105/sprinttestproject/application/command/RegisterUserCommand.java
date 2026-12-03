package ru.dmc3105.sprinttestproject.application.command;

public record RegisterUserCommand (
        String name,
        int age
) {

}
