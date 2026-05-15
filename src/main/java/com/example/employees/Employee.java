package com.example.employees;

import java.time.LocalDate;

public class Employee {

    public enum Status { ACTIVE, ON_LEAVE, INACTIVE }

    private Long id;
    private String firstName;
    private String lastName;
    private String department;
    private String jobTitle;
    private String phone;
    private String email;
    private LocalDate dateOfBirth;
    private LocalDate joinedOn;
    private Status status = Status.ACTIVE;
    private int assignedTasks;

    public Employee(Long id, String firstName, String lastName, String department,
                    String jobTitle, String phone, String email,
                    LocalDate dateOfBirth, LocalDate joinedOn,
                    Status status, int assignedTasks) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.jobTitle = jobTitle;
        this.phone = phone;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
        this.joinedOn = joinedOn;
        this.status = status;
        this.assignedTasks = assignedTasks;
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public LocalDate getJoinedOn() { return joinedOn; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public int getAssignedTasks() { return assignedTasks; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
