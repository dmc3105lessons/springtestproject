package ru.dmc3105.sprinttestproject.data;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import ru.dmc3105.sprinttestproject.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Repository
public class InMemoryUserRepository implements UserRepository {
    public static Long lastid = new Long(1);

    private final  HashMap<Long, User> users = new HashMap<>();

    @Override
    public List<User> getAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public User getById(Long id) {
        return users.get(id);
    }

    @Override
    public User save(User user) {
        return users.put(lastid++, user);
    }

    @Override
    public void update(User user) {
        var userToUpdate = users.get(user.getId());
        userToUpdate.setAge(user.getAge());
        userToUpdate.setName(user.getName());
    }

    @Override
    public void delete(User user) {
        users.remove(user.getId());
    }
}
