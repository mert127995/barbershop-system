package bg.uevarna.vpj.barbershop.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:barbershop.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        String createServicesTable = """
            CREATE TABLE IF NOT EXISTS services (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                price REAL NOT NULL,
                duration_min INTEGER NOT NULL,
                image_name TEXT
            );
            """;

        String createAppointmentsTable = """
            CREATE TABLE IF NOT EXISTS appointments (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                client_name TEXT NOT NULL,
                client_phone TEXT NOT NULL,
                barber_name TEXT NOT NULL,
                service_id INTEGER,
                appointment_date TEXT NOT NULL,
                status TEXT NOT NULL,
                FOREIGN KEY (service_id) REFERENCES services(id)
            );
            """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(createServicesTable);
            stmt.execute(createAppointmentsTable);

            var rs = stmt.executeQuery("SELECT COUNT(*) FROM services");
            if (rs.next() && rs.getInt(1) == 0) {
                stmt.execute("""
                    INSERT INTO services (name, price, duration_min, image_name) VALUES
                    ('Класическо подстригване', 25.00, 30, 'haircut.png'),
                    ('Оформяне на брада', 20.00, 25, 'beard.png'),
                    ('Royal пакет (Коса + Брада)', 40.00, 50, 'royal.png'),
                    ('Детско подстригване', 18.00, 25, 'kids.png');
                    """);

                stmt.execute("""
                    INSERT INTO appointments (client_name, client_phone, barber_name, service_id, appointment_date, status) VALUES
                    ('Иван Петров', '0888123456', 'Николай (Master Barber)', 1, '2026-12-10 10:00', 'Потвърден'),
                    ('Георги Стоянов', '0899654321', 'Александър', 3, '2026-12-10 11:30', 'Очаква потвърждение'),
                    ('Мартин Димитров', '0877112233', 'Николай (Master Barber)', 2, '2026-12-11 14:00', 'Завършен');
                    """);
                System.out.println("Базата данни barbershop.db беше създадена и попълнена успешно!");
            }

        } catch (SQLException e) {
            System.err.println("Грешка при инициализация на базата: " + e.getMessage());
        }
    }
}
