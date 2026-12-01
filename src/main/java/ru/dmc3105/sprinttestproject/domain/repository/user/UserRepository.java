package ru.dmc3105.sprinttestproject.domain.repository.user;

import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.domain.repository.CrudRepository;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Long> {

}
