package com.haranath.crudhardcode;

public class Employee {

    public Long id;
    public String name;
    public String department;

    public Employee() {
    }

    public Employee(Long id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}