package ru.dmc3105.sprinttestproject.presentation.web.response.post;

import ru.dmc3105.sprinttestproject.application.view.user.UserView;
import ru.dmc3105.sprinttestproject.domain.model.post.Post;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.presentation.web.response.user.UserResponse;

import java.util.List;

public record PostResponse(
        Long id,
        String title,
        UserResponse author,
        List<String> tags
) {
    public static PostResponse of(Post post) {
        return new PostResponse(
                post.getId(),
                post.getTitle(),
                UserResponse.of(UserView.of(post.getAuthor())),
                post.getTags().stream().map(Tag::getName).toList()
        );
    }
}
