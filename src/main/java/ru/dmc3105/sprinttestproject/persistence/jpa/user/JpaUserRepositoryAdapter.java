package ru.dmc3105.sprinttestproject.persistence.jpa.user;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;

import java.util.List;

@AllArgsConstructor
@Repository
public class JpaUserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    @Override
    public List<User> getAll() {
        return jpaUserRepository.findAll();
    }

    @Override
    public User getById(Long id) {
        return jpaUserRepository.findById(id).orElseThrow();
    }

    @Override
    public User save(User user) {
        return jpaUserRepository.save(user);
    }

    @Override
    public void update(User user) {
        jpaUserRepository.save(user);
    }

    @Override
    public void delete(User user) {
        jpaUserRepository.delete(user);
    }
}
