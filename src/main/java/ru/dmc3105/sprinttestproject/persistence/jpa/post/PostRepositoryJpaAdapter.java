package ru.dmc3105.sprinttestproject.persistence.jpa.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.post.Post;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.domain.repository.post.PostRepository;
import ru.dmc3105.sprinttestproject.persistence.jpa.BaseCrudRepositoryJpaAdapter;
import ru.dmc3105.sprinttestproject.persistence.jpa.tag.JpaTagRepository;

import java.util.List;
import java.util.Set;

@Repository
public class PostRepositoryJpaAdapter
        extends BaseCrudRepositoryJpaAdapter<Post, Long>
        implements PostRepository {
    public PostRepositoryJpaAdapter(JpaRepository<Post, Long> repository) {
        super(repository);
    }

    @Override
    public List<Post> findByTags(List<Tag> tags) {
        var repository = (JpaPostRepository) this.repository;
        return repository.findByTagsIn(tags);
    }
}
