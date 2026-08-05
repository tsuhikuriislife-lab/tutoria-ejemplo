// Main.java
import Services.UserService;
import model.User;
import repositories.ListUserRepository;
import repositories.UserRepository;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Ensamblaje de dependencias (Manual Wiring)
        UserRepository userRepository = new ListUserRepository();
        UserService userService = new UserService(userRepository);

        // 2. Interacción con el usuario (Capa de Presentación)
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== SISTEMA DE REGISTRO DE USUARIOS ===");

        System.out.print("Nombre: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Edad: ");
        int age = scanner.nextInt();

        try {
            User registeredUser = userService.registerUser(name, email, age);
            System.out.println("\n✅ Usuario creado con exito!");
            System.out.println("ID: " + registeredUser.getId() + " | Nombre: " + registeredUser.getName());
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("\n❌ Error de negocio: " + e.getMessage());
        }
    }
}