package ru.dmc3105.sprinttestproject.domain.repository;

import java.util.List;

public interface ReadRepository<T,K> {
    List<T> getAll();
    T getById(K id);
    boolean existsById(K id);
}
