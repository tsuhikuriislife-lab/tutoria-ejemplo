// MainEspagueti.java
import java.sql.*;
import java.util.Scanner;

public class MainEspagueti {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- REGISTRO DE USUARIO ---");
        System.out.print("Nombre: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Edad: ");
        int age = scanner.nextInt();

        // 1. Lógica de negocio mezclada aquí
        if (age < 18) {
            System.out.println("Error: Debes ser mayor de edad.");
            return;
        }

        // 2. Acceso directo a Base de Datos mezclado en el Main
        String url = "jdbc:postgresql://localhost:5432/mi_base";
        try (Connection conn = DriverManager.getConnection(url, "user", "pass")) {

            // Validar si existe
            PreparedStatement checkStmt = conn.prepareStatement("SELECT * FROM users WHERE email = ?");
            checkStmt.setString(1, email);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("Error: El email ya existe.");
                return;
            }

            // Guardar
            PreparedStatement insertStmt = conn.prepareStatement(
                    "INSERT INTO users (name, email, age) VALUES (?, ?, ?)"
            );
            insertStmt.setString(1, name);
            insertStmt.setString(2, email);
            insertStmt.setInt(3, age);
            insertStmt.executeUpdate();

            System.out.println("¡Usuario registrado con éxito!");

        } catch (SQLException e) {
            System.out.println("Error de BD: " + e.getMessage());
        }
    }
}