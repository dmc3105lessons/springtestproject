package ru.dmc3105.sprinttestproject.persistence.jpa.post;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.Post;
import ru.dmc3105.sprinttestproject.domain.repository.post.PostRepository;
import ru.dmc3105.sprinttestproject.persistence.jpa.JpaCrudRepositoryAdapter;

@Repository
public class JpaPostRepositoryAdapter
        extends JpaCrudRepositoryAdapter<Post, Long>
        implements PostRepository {
    public JpaPostRepositoryAdapter(JpaRepository<Post, Long> repository) {
        super(repository);
    }
}
