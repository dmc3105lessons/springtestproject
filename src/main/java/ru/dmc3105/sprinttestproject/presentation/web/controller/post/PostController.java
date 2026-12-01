package ru.dmc3105.sprinttestproject.presentation.web.controller.post;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.dmc3105.sprinttestproject.domain.model.Post;
import ru.dmc3105.sprinttestproject.domain.repository.post.PostRepository;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;
import ru.dmc3105.sprinttestproject.presentation.web.response.post.PostResponse;

import java.util.List;

@RestController
@RequestMapping("/posts")
@AllArgsConstructor
public class PostController {
    private final UserRepository userRepository;
    private final PostRepository postRepository;


    @GetMapping()
    public List<PostResponse> getPosts() {
        return postRepository.getAll()
                .stream()
                .map(PostResponse::of)
                .toList();
    }

    @PostMapping()
    public PostResponse makePost(CreatePostRequest request) {
        var user = userRepository.getById(request.authorId());
        var post = Post.builder()
                .author(user)
                .title(request.title())
                .build();

        postRepository.persist(post);
        return PostResponse.of(post);
    }
}
