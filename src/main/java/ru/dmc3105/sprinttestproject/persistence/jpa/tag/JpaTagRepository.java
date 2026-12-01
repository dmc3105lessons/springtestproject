package ru.dmc3105.sprinttestproject.persistence.jpa.tag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;

import java.util.List;
import java.util.Optional;

public interface JpaTagRepository extends JpaRepository<Tag, Long> {
    Optional<Tag> findByName(String name);
    List<Tag> findByNameIn(List<String> names);
}
