package repositories;// FileUserRepository.java (Nueva implementación de la capa de datos)
import model.User;

import java.io.*;
import java.util.Optional;

public class FileUserRepository implements UserRepository {
    private final String FILE_PATH = "users.txt";

    @Override
    public Optional<User> findByEmail(String email) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[2].equalsIgnoreCase(email)) { // Indice del email
                    User user = new User(Long.parseLong(parts[0]), parts[1], parts[2], Integer.parseInt(parts[3]));
                    return Optional.of(user);
                }
            }
        } catch (IOException e) {
            // Manejo de lectura
        }
        return Optional.empty();
    }

    @Override
    public User save(User user) {
        long id = System.currentTimeMillis(); // ID basado en tiempo
        User newUser = new User(id, user.getName(), user.getEmail(), user.getAge());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(id + "," + newUser.getName() + "," + newUser.getEmail() + "," + newUser.getAge());
            writer.newLine();
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar en archivo", e);
        }
        return newUser;
    }
}