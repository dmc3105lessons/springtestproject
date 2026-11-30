package ru.dmc3105.sprinttestproject.domain.repository.user;

import ru.dmc3105.sprinttestproject.domain.model.user.User;

import java.util.List;

public interface UserRepository {
    List<User> getAll();
    User getById(Long id);
    User save(User user);
    void update(User user);
    void delete(User user);
}
