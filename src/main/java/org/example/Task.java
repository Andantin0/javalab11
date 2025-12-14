package org.example;

public class Task {
    private int taskId;
    private String description;
    private Integer employeeId;

    public Task(int taskId, String description, Integer employeeId) {
        this.taskId = taskId;
        this.description = description;
        this.employeeId = employeeId;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getDescription() {
        return description;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + taskId +
                ", description='" + description + '\'' +
                ", employee_id=" + (employeeId != null ? employeeId : "NULL") +
                '}';
    }
}
