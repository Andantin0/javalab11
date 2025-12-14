package org.example;

public class Employee {
    private int employeeId;
    private String lastName;
    private String firstName;
    private String position;
    private Integer departmentId;

    public Employee(int employeeId, String lastName, String firstName, String position, Integer departmentId) {
        this.employeeId = employeeId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.departmentId = departmentId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPosition() {
        return position;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + employeeId +
                ", last_name='" + lastName + '\'' +
                ", first_name='" + firstName + '\'' +
                ", position='" + position + '\'' +
                ", dept_id=" + (departmentId != null ? departmentId : "NULL") +
                '}';
    }
}
