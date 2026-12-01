package ru.dmc3105.sprinttestproject.persistence.jpa;

import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.dmc3105.sprinttestproject.domain.repository.CrudRepository;

import java.util.List;

@AllArgsConstructor
public abstract class BaseCrudRepositoryJpaAdapter<T, K> implements CrudRepository<T, K> {
    protected JpaRepository<T,K> repository;

    @Override
    public void delete(T model) {
        repository.delete(model);
    }

    @Override
    public void deleteById(K id) {
        repository.deleteById(id);
    }

    @Override
    public List<T> getAll() {
        return repository.findAll();
    }

    @Override
    public T getById(K id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public boolean existsById(K id) {
        return repository.existsById(id);
    }

    @Override
    public T persist(T model) {
        return repository.save(model);
    }

    @Override
    public T update(T model) {
        return repository.save(model);
    }
}
