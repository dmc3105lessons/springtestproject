package ru.dmc3105.sprinttestproject.presentation.web.controller.post;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.dmc3105.sprinttestproject.domain.model.post.Post;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.domain.repository.tag.TagRepository;
import ru.dmc3105.sprinttestproject.domain.repository.post.PostRepository;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;
import ru.dmc3105.sprinttestproject.presentation.web.request.post.CreatePostRequest;
import ru.dmc3105.sprinttestproject.presentation.web.response.post.PostResponse;

import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@RestController
@RequestMapping("/posts")
@AllArgsConstructor
public class PostController {
    private final UserRepository userRepository;
    private final PostRepository postRepository;
    private final TagRepository tagRepository;


    @GetMapping()
    public List<PostResponse> getPosts() {
        return postRepository.getAll()
                .stream()
                .map(PostResponse::of)
                .toList();
    }

    @GetMapping("/bytags")
    public List<PostResponse> getPostsByTags(@RequestParam List<String> tagNames)
    {
        var tags = tagRepository.findByNames(tagNames);
        var posts = postRepository.findByTags(tags);
        return posts.stream()
                .map(PostResponse::of)
                .toList();
    }

    @PostMapping()
    public PostResponse makePost(@RequestBody CreatePostRequest request) {
        var user = userRepository.getById(request.authorId());
        var post = Post.builder()
                .author(user)
                .title(request.title())
                .build();

        request.tags().forEach(tagName -> {
            Tag tag;
            try {
                tag = tagRepository.findByName(tagName);
            } catch (NoSuchElementException e) {
                tag = Tag.builder().name(tagName).build();
                tagRepository.persist(tag);
            }
            post.getTags().add(tag);
            postRepository.persist(post);
        });

        postRepository.persist(post);
        return PostResponse.of(post);
    }
}
