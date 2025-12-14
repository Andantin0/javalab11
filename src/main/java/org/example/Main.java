package org.example;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        DBOperations dbOps = new DBOperations();

        System.out.println("2.1 Список всіх співробітників");
        List<Employee> allEmployees = dbOps.getAllEmployees();
        allEmployees.forEach(System.out::println);

        System.out.println("\n2.2 Список всіх завдань");
        List<Task> allTasks = dbOps.getAllTasks();
        allTasks.forEach(System.out::println);

        int departmentId = 1;
        System.out.println("\n2.3 Список співробітників відділу " + departmentId);
        List<Employee> itEmployees = dbOps.getEmployeesByDepartment(departmentId);
        itEmployees.forEach(System.out::println);

        int newTaskId = 21;
        int targetEmployeeId = 1;
        System.out.println("\n2.4 Додавання нового завдання " + newTaskId + " для співробітника " + targetEmployeeId);
        dbOps.addTask(newTaskId, "Prepare Q1 performance review", targetEmployeeId);

        System.out.println("\n2.5 Список завдань співробітника " + targetEmployeeId);
        List<Task> employeeTasks = dbOps.getTasksByEmployee(targetEmployeeId);
        employeeTasks.forEach(System.out::println);

        int realEmployeeToDeleteId = 15;
        System.out.println("\n2.6 Видалення співробітника " + realEmployeeToDeleteId);
        dbOps.deleteEmployee(realEmployeeToDeleteId);

        System.out.println("\nПеревірка: Список співробітників відділу 3 після видалення");
        dbOps.getEmployeesByDepartment(3).forEach(System.out::println);

        System.out.println("\nПеревірка: Завдання, які були прив'язані до " + realEmployeeToDeleteId + " (має бути порожньо)");
        dbOps.getTasksByEmployee(realEmployeeToDeleteId).forEach(System.out::println);
    }
}
