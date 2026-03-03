package com.udemy.Employee.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name="employee_details")
public class EmployeeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="employee_id")
   private UUID employeeId;
    @Column(name="first_name")
   private String firstName;
    @Column(name="last_name")
    private String lastName;
    @Column(name="level")
    private String level;
    @Column(name="age")
    private String age;

    public EmployeeEntity() {
    }

    public UUID getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(UUID employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }


}
