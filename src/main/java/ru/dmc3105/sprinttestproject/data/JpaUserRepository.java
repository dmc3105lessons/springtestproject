package ru.dmc3105.sprinttestproject.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.model.User;

@Repository
public interface JpaUserRepository extends JpaRepository<User, Long> {

}
