package ru.dmc3105.sprinttestproject.application.services.user;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.dmc3105.sprinttestproject.application.command.RegisterUserCommand;
import ru.dmc3105.sprinttestproject.application.command.UpdateUserCommand;
import ru.dmc3105.sprinttestproject.application.view.user.UserView;
import ru.dmc3105.sprinttestproject.domain.model.user.User;
import ru.dmc3105.sprinttestproject.domain.repository.user.UserRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository repository;

    public List<UserView> getAll() {
        return UserView.of(repository.getAll());
    }

    public UserView getById(Long id) {
        return UserView.of(repository.getById(id));
    }

    public UserView createUser(RegisterUserCommand cmd) {
        User user = User.builder()
                        .name(cmd.name())
                        .age(cmd.age())
                        .build();

        repository.persist(user);
        return UserView.of(user);
    }

    public UserView updateUser(UpdateUserCommand command) {
        var userToUpdate = repository.getById(command.id());
        userToUpdate.setName(command.name());
        userToUpdate.setAge(command.age());
        repository.update(userToUpdate);
        return UserView.of(userToUpdate);
    }

    public void deleteUser(Long id) {
        var user = repository.getById(id);
        repository.delete(user);
    }
}
