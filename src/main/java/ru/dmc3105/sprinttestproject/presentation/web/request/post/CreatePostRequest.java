package ru.dmc3105.sprinttestproject.presentation.web.request.post;

import java.util.List;

public record CreatePostRequest(
        Long authorId,
        String title,
        List<String> tags

) {
}
