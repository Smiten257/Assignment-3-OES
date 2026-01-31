package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBManager {

    private static final String URL = "jdbc:postgresql://localhost:5433/exam_system";
    private static final String USER = "postgres";
    private static final String PASS = "smit123";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static String testConnection() {
        try (Connection conn = getConnection()) {
            return "Подключение к БД успешно! (база: " + conn.getCatalog() + ")";
        } catch (SQLException e) {
            return "Ошибка подключения: " + e.getMessage();
        }
    }

    public static List<String> getAllCandidates() {
        List<String> result = new ArrayList<>();
        String sql = "SELECT * FROM candidates";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                result.add("ID: " + id + " | " + name + " | " + email);
            }
        } catch (SQLException e) {
            result.add("Ошибка при чтении кандидатов: " + e.getMessage());
        }
        return result;
    }

    public static List<String> getAllQuestions() {
        List<String> result = new ArrayList<>();
        String sql = "SELECT * FROM questions";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String text = rs.getString("text");
                int points = rs.getInt("points");
                result.add("ID: " + id + " | " + text + " | Points: " + points);
            }
        } catch (SQLException e) {
            result.add("Ошибка при чтении вопросов: " + e.getMessage());
        }
        return result;
    }

    public static String addQuestion(String text, int points) {
        String sql = "INSERT INTO questions (text, points) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, text);
            ps.setInt(2, points);
            ps.executeUpdate();
            return "Вопрос добавлен успешно!";
        } catch (SQLException e) {
            return "Ошибка добавления вопроса: " + e.getMessage();
        }
    }

    public static String updateQuestionPoints(int id, int newPoints) {
        String sql = "UPDATE questions SET points = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newPoints);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            return rows > 0 ? "Баллы обновлены!" : "Вопрос с ID " + id + " не найден";
        } catch (SQLException e) {
            return "Ошибка обновления: " + e.getMessage();
        }
    }

    public static String deleteQuestion(int id) {
        String sql = "DELETE FROM questions WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0 ? "Вопрос удалён!" : "Вопрос с ID " + id + " не найден";
        } catch (SQLException e) {
            return "Ошибка удаления: " + e.getMessage();
        }
    }
}