package ru.dmc3105.sprinttestproject.presentation.web.request.user;

public record UpdateUserRequest(
        Long id,
        String name,
        int age
) {
}