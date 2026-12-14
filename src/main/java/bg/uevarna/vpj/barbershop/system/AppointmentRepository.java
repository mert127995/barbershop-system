package bg.uevarna.vpj.barbershop.system;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentRepository {

    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String sql = """
            SELECT a.id, a.client_name, a.client_phone, a.barber_name,
                   a.service_id, s.name AS service_name, a.appointment_date, a.status
            FROM appointments a
            LEFT JOIN services s ON a.service_id = s.id
            ORDER BY a.appointment_date ASC
            """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToAppointment(rs));
            }
        } catch (SQLException e) {
            System.err.println("Грешка при зареждане на часове: " + e.getMessage());
        }
        return list;
    }

    public List<Appointment> searchAppointments(String keyword) {
        List<Appointment> list = new ArrayList<>();
        String sql = """
            SELECT a.id, a.client_name, a.client_phone, a.barber_name,
                   a.service_id, s.name AS service_name, a.appointment_date, a.status
            FROM appointments a
            LEFT JOIN services s ON a.service_id = s.id
            WHERE a.client_name LIKE ? OR a.client_phone LIKE ?
            ORDER BY a.appointment_date ASC
            """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword.trim() + "%";
            pstmt.setString(1, pattern);
            pstmt.setString(2, pattern);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToAppointment(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Грешка при търсене: " + e.getMessage());
        }
        return list;
    }

    public void addAppointment(Appointment app) {
        String sql = """
            INSERT INTO appointments (client_name, client_phone, barber_name, service_id, appointment_date, status)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, app.getClientName());
            pstmt.setString(2, app.getClientPhone());
            pstmt.setString(3, app.getBarberName());
            pstmt.setInt(4, app.getServiceId());
            pstmt.setString(5, app.getAppointmentDate());
            pstmt.setString(6, app.getStatus());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Грешка при запис на час: " + e.getMessage());
        }
    }

    public void updateAppointmentStatus(int id, String newStatus) {
        String sql = "UPDATE appointments SET status = ? WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Грешка при обновяване на статус: " + e.getMessage());
        }
    }

    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Грешка при изтриване на час: " + e.getMessage());
        }
    }

    private Appointment mapRowToAppointment(ResultSet rs) throws SQLException {
        return new Appointment(
            rs.getInt("id"),
            rs.getString("client_name"),
            rs.getString("client_phone"),
            rs.getString("barber_name"),
            rs.getInt("service_id"),
            rs.getString("service_name"),
            rs.getString("appointment_date"),
            rs.getString("status")
        );
    }
}
