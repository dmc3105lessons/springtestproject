package ru.dmc3105.sprinttestproject.domain.repository.tag;

import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.domain.repository.CrudRepository;

import java.util.List;

public interface TagRepository extends CrudRepository<Tag, Long> {
    Tag findByName(String name);
    List<Tag> findByNames(List<String> names);
}
