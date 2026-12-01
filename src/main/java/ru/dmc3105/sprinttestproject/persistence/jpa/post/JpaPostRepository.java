package ru.dmc3105.sprinttestproject.persistence.jpa.post;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.dmc3105.sprinttestproject.domain.model.Post;

public interface JpaPostRepository extends JpaRepository<Post, Long> {
}
