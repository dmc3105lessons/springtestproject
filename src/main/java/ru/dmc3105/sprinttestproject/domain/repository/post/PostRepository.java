package ru.dmc3105.sprinttestproject.domain.repository.post;

import ru.dmc3105.sprinttestproject.domain.model.post.Post;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.domain.repository.CrudRepository;

import java.util.List;
import java.util.Set;

public interface PostRepository extends CrudRepository<Post,Long> {
    List<Post> findByTags(List<Tag> tags);
}
