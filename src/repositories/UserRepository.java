package repositories;// UserRepository.java (Interfaz = Abstracción)
import model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findByEmail(String email);
    User save(User user);
}