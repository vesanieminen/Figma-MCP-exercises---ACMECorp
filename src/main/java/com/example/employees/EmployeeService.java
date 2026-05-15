package com.example.employees;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        seed();
    }

    public List<Employee> findAll() {
        return List.copyOf(employees);
    }

    public int totalEmployees() {
        return 246;
    }

    public int logisticsEmployees() {
        return 192;
    }

    private void seed() {
        long id = 1;
        // Sample data — replace with real service call
        employees.add(new Employee(id++, "Henry", "Thompson", "Marketing", "Content strategist",
                "+44 20 7946 0958", "henry.thompson@example.com",
                LocalDate.of(1985, 3, 12), LocalDate.of(2021, 5, 10), Employee.Status.ACTIVE, 7));
        employees.add(new Employee(id++, "Liam", "Johnson", "Deliveries", "Logistics handler",
                "+91 555 1213 456", "liam.johnson@example.com",
                LocalDate.of(1972, 6, 22), LocalDate.of(2021, 8, 15), Employee.Status.ACTIVE, 13));
        employees.add(new Employee(id++, "Justin", "Smith", "Deliveries", "Logistics handler",
                "+1 415 555 0186", "justin.smith@example.com",
                LocalDate.of(1990, 11, 4), LocalDate.of(2022, 1, 3), Employee.Status.ACTIVE, 4));
        employees.add(new Employee(id++, "Jordan", "Brown", "Finance", "Accountant",
                "+1 312 555 0142", "jordan.brown@example.com",
                LocalDate.of(1988, 7, 19), LocalDate.of(2020, 4, 25), Employee.Status.ACTIVE, 2));
        employees.add(new Employee(id++, "Jacob", "Williams", "HR", "Recruiter",
                "+1 646 555 0117", "jacob.williams@example.com",
                LocalDate.of(1991, 2, 28), LocalDate.of(2023, 6, 14), Employee.Status.ACTIVE, 5));
        employees.add(new Employee(id++, "Robert", "Davis", "Deliveries", "Logistics handler",
                "+1 202 555 0193", "robert.davis@example.com",
                LocalDate.of(1980, 9, 9), LocalDate.of(2019, 9, 1), Employee.Status.INACTIVE, 0));
        employees.add(new Employee(id++, "Maya", "Garcia", "Deliveries", "Logistics handler",
                "+34 91 555 0123", "maya.garcia@example.com",
                LocalDate.of(1993, 5, 15), LocalDate.of(2022, 7, 7), Employee.Status.ON_LEAVE, 0));
        employees.add(new Employee(id++, "Andrew", "Martinez", "Deliveries", "Logistics handler",
                "+1 305 555 0167", "andrew.martinez@example.com",
                LocalDate.of(1987, 12, 1), LocalDate.of(2018, 11, 11), Employee.Status.ACTIVE, 6));
        employees.add(new Employee(id++, "Samantha", "Rodriguez", "Marketing", "Marketing lead",
                "+1 213 555 0178", "samantha.rodriguez@example.com",
                LocalDate.of(1984, 4, 8), LocalDate.of(2017, 2, 20), Employee.Status.ACTIVE, 9));
        employees.add(new Employee(id++, "Angel", "Wilson", "Deliveries", "Logistics handler",
                "+1 718 555 0143", "angel.wilson@example.com",
                LocalDate.of(1995, 8, 30), LocalDate.of(2024, 1, 8), Employee.Status.ACTIVE, 3));
        employees.add(new Employee(id++, "Henry", "Thompson", "Deliveries", "Logistics handler",
                "+44 20 7946 0511", "henry.thompson2@example.com",
                LocalDate.of(1986, 10, 5), LocalDate.of(2021, 3, 19), Employee.Status.ACTIVE, 8));
        employees.add(new Employee(id++, "Liam", "Johnson", "Finance", "CFO",
                "+1 415 555 0241", "liam.johnson.cfo@example.com",
                LocalDate.of(1975, 1, 14), LocalDate.of(2010, 6, 1), Employee.Status.ACTIVE, 15));
        employees.add(new Employee(id++, "Justin", "Smith", "Deliveries", "Logistics handler",
                "+1 415 555 0186", "justin.smith2@example.com",
                LocalDate.of(1992, 7, 21), LocalDate.of(2023, 10, 2), Employee.Status.ACTIVE, 4));
        employees.add(new Employee(id++, "Jordan", "Brown", "Deliveries", "Logistics handler",
                "+1 312 555 0231", "jordan.brown2@example.com",
                LocalDate.of(1989, 3, 25), LocalDate.of(2020, 8, 17), Employee.Status.INACTIVE, 0));
        employees.add(new Employee(id++, "Jacob", "Williams", "Deliveries", "Logistics handler",
                "+1 646 555 0298", "jacob.williams2@example.com",
                LocalDate.of(1994, 11, 18), LocalDate.of(2024, 2, 5), Employee.Status.ACTIVE, 1));
    }
}
