package ru.dmc3105.sprinttestproject.persistence.jpa.post;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.dmc3105.sprinttestproject.domain.model.post.Post;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;

import java.util.List;
import java.util.Set;

public interface JpaPostRepository extends JpaRepository<Post, Long> {
    List<Post> findByTagsIn(List<Tag> tags);
}
