package ru.dmc3105.sprinttestproject.domain.repository;

public interface CrudRepository<T, K> extends
        WriteRepository<T>,
        ReadRepository<T, K>,
        DeleteRepository<T, K> {

}
