package ru.dmc3105.sprinttestproject.persistence.jpa.user;

import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;
import ru.dmc3105.sprinttestproject.persistence.jpa.JpaCrudRepositoryAdapter;

import java.util.List;

@Repository
public class JpaUserRepositoryAdapter
        extends JpaCrudRepositoryAdapter<User,Long>
        implements UserRepository
{
    public JpaUserRepositoryAdapter(JpaRepository<User, Long> repository) {
        super(repository);
    }
}
