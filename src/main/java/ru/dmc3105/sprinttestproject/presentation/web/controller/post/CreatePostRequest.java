package ru.dmc3105.sprinttestproject.presentation.web.controller.post;

public record CreatePostRequest(
        Long authorId,
        String title

) {
}
