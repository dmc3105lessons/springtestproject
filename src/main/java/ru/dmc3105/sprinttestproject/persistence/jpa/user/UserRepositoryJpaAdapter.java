package ru.dmc3105.sprinttestproject.persistence.jpa.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;
import ru.dmc3105.sprinttestproject.persistence.jpa.BaseCrudRepositoryJpaAdapter;

@Repository
public class UserRepositoryJpaAdapter
        extends BaseCrudRepositoryJpaAdapter<User,Long>
        implements UserRepository
{
    public UserRepositoryJpaAdapter(JpaRepository<User, Long> repository) {
        super(repository);
    }
}
