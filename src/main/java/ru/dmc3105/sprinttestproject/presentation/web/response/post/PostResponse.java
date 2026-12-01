package ru.dmc3105.sprinttestproject.presentation.web.response.post;

import ru.dmc3105.sprinttestproject.domain.model.Post;
import ru.dmc3105.sprinttestproject.presentation.web.response.user.UserResponse;

public record PostResponse(
        Long id,
        String title,
        UserResponse author
) {
    public static PostResponse of(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                UserResponse.of(post.getAuthor())
        );
    }
}
