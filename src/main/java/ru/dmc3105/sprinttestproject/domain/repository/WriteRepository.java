package ru.dmc3105.sprinttestproject.domain.repository;

public interface WriteRepository<T> {
    T persist(T model);
    T update(T model);
}
