package ru.dmc3105.sprinttestproject.request;

public record UpdateUserRequest(
        Long id,
        String name,
        int age
) {
}