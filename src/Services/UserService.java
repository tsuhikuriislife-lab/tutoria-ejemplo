package Services;

// UserService.java
import model.User;
import repositories.UserRepository;

import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;

    // Inyección de dependencias MANUAL por constructor
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(String name, String email, int age) {
        // Regla 1: Dominio
        if (age < 18) {
            throw new IllegalArgumentException("El usuario debe ser mayor de edad.");
        }

        // Regla 2: Unicidad
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            throw new IllegalStateException("El email ya está registrado.");
        }

        User userToSave = new User(null, name, email, age);
        return userRepository.save(userToSave);
    }
}