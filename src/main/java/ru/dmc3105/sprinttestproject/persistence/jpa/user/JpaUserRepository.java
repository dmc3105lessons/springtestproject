package ru.dmc3105.sprinttestproject.persistence.jpa.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.domain.model.user.User;

@Repository
public interface JpaUserRepository extends JpaRepository<User, Long> {

}
