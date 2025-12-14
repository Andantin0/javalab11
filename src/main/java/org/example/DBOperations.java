package org.example;

import java.sql.*;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class DBOperations {

    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT employee_id, last_name, first_name, position, department_id FROM Employees";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                employees.add(new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("last_name"),
                        rs.getString("first_name"),
                        rs.getString("position"),
                        rs.getObject("department_id", Integer.class)
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка при отриманні всіх співробітників: " + e.getMessage());
            e.printStackTrace();
        }
        return employees;
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT task_id, description, employee_id FROM Tasks";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tasks.add(new Task(
                        rs.getInt("task_id"),
                        rs.getString("description"),
                        rs.getObject("employee_id", Integer.class)
                ));
            }
        } catch (SQLException e) {
            System.err.println("Помилка при отриманні всіх завдань: " + e.getMessage());
            e.printStackTrace();
        }
        return tasks;
    }

    public List<Employee> getEmployeesByDepartment(int departmentId) {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT employee_id, last_name, first_name, position, department_id FROM Employees WHERE department_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, departmentId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    employees.add(new Employee(
                            rs.getInt("employee_id"),
                            rs.getString("last_name"),
                            rs.getString("first_name"),
                            rs.getString("position"),
                            rs.getObject("department_id", Integer.class)
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка при отриманні співробітників відділу " + departmentId + ": " + e.getMessage());
            e.printStackTrace();
        }
        return employees;
    }

    public void addTask(int taskId, String description, int employeeId) {
        String sql = "INSERT INTO Tasks (task_id, description, employee_id) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, taskId);
            pstmt.setString(2, description);
            pstmt.setInt(3, employeeId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Завдання " + taskId + " успішно додано для співробітника " + employeeId + ".");
            } else {
                System.out.println("Помилка при додаванні завдання " + taskId + ".");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Завдання з ID " + taskId + " вже існує");
        } catch (SQLException e) {
            System.err.println("Помилка при додаванні завдання: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Task> getTasksByEmployee(int employeeId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT task_id, description, employee_id FROM Tasks WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    tasks.add(new Task(
                            rs.getInt("task_id"),
                            rs.getString("description"),
                            rs.getObject("employee_id", Integer.class)
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Помилка при отриманні завдань співробітника " + employeeId + ": " + e.getMessage());
            e.printStackTrace();
        }
        return tasks;
    }

    public void deleteEmployee(int employeeId) {
        String sql = "DELETE FROM Employees WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, employeeId);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Співробітник " + employeeId + " успішно видалений.");
            } else {
                System.out.println("Співробітник з ID " + employeeId + " не знайдений.");
            }
        } catch (SQLException e) {
            System.err.println("Помилка при видаленні співробітника: " + e.getMessage());
            e.printStackTrace();
        }
    }
}