package ru.dmc3105.sprinttestproject.persistence.jpa.tag;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.tag.Tag;
import ru.dmc3105.sprinttestproject.domain.repository.tag.TagRepository;
import ru.dmc3105.sprinttestproject.persistence.jpa.BaseCrudRepositoryJpaAdapter;
import ru.dmc3105.sprinttestproject.persistence.jpa.user.JpaUserRepository;

import java.util.List;

@Repository
public class TagRepositoryJpaAdapter
        extends BaseCrudRepositoryJpaAdapter<Tag,Long>
        implements TagRepository
{
    private final JpaTagRepository repository;

    public TagRepositoryJpaAdapter(JpaRepository<Tag, Long> repository) {
        super(repository);
        this.repository = (JpaTagRepository) super.repository;
    }

    @Override
    public Tag findByName(String name) {
        return repository.findByName(name).orElseThrow();
    }

    @Override
    public List<Tag> findByNames(List<String> names) {
        return repository.findByNameIn(names);
    }
}
