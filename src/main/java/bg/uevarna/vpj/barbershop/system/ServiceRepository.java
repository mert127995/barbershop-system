package bg.uevarna.vpj.barbershop.system;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceRepository {

    public List<Service> getAllServices() {
        List<Service> services = new ArrayList<>();
        String sql = "SELECT id, name, price, duration_min, image_name FROM services";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                services.add(new Service(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price"),
                    rs.getInt("duration_min"),
                    rs.getString("image_name")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Грешка при зареждане на услуги: " + e.getMessage());
        }
        return services;
    }

    public void addService(Service service) {
        String sql = "INSERT INTO services (name, price, duration_min, image_name) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, service.getName());
            pstmt.setDouble(2, service.getPrice());
            pstmt.setInt(3, service.getDurationMin());
            pstmt.setString(4, service.getImageName());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Грешка при добавяне на услуга: " + e.getMessage());
        }
    }

    public void updateService(Service service) {
        String sql = "UPDATE services SET name = ?, price = ?, duration_min = ? WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, service.getName());
            pstmt.setDouble(2, service.getPrice());
            pstmt.setInt(3, service.getDurationMin());
            pstmt.setInt(4, service.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Грешка при редакция на услуга: " + e.getMessage());
        }
    }
}

