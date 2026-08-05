package repositories;

// ListUserRepository.java (Implementación en Memoria para este ejemplo)
import model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ListUserRepository implements UserRepository{
    private final List<User> database = new ArrayList<>();
    private long currentId = 1;

    @Override
    public Optional<User> findByEmail(String email) {
        return database.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public User save(User user) {
        User newUser = new User(currentId++, user.getName(), user.getEmail(), user.getAge());
        database.add(newUser);
        return newUser;
    }
}
