package ru.dmc3105.sprinttestproject.domain.repository;

public interface DeleteRepository<T,K> {
    void delete(T model);
    void deleteById(K id);
}
