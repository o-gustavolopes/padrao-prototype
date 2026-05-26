package com.example.prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Employee implements Prototype<Employee> {

    private String name;
    private String role;
    private int salary;
    private Address address;
    private List<String> skills;

    public Employee(String name, String role, int salary, Address address, List<String> skills) {
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.address = address;
        this.skills = new ArrayList<>(skills);
    }

    public String getName()    { return name; }
    public String getRole()    { return role; }
    public int getSalary()     { return salary; }
    public Address getAddress(){ return address; }
    public List<String> getSkills() { return Collections.unmodifiableList(skills); }

    public void setName(String name)       { this.name = name; }
    public void setRole(String role)       { this.role = role; }
    public void setSalary(int salary)      { this.salary = salary; }
    public void setAddress(Address address){ this.address = address; }
    public void addSkill(String skill)     { this.skills.add(skill); }

    @Override
    public Employee cloneDeep() {
        Address addressCopy = (address == null) ? null : address.cloneDeep();
        List<String> skillsCopy = new ArrayList<>(skills);
        return new Employee(name, role, salary, addressCopy, skillsCopy);
    }

    public Employee cloneShallow() {
        // Construímos um Employee novo mas reusamos as referências internas
        Employee shallow = new Employee(name, role, salary, address, new ArrayList<>(0));
        shallow.skills = this.skills; // compartilha a MESMA lista
        return shallow;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        Employee e = (Employee) o;
        return salary == e.salary
                && Objects.equals(name, e.name)
                && Objects.equals(role, e.role)
                && Objects.equals(address, e.address)
                && Objects.equals(skills, e.skills);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, role, salary, address, skills);
    }

    @Override
    public String toString() {
        return "Employee{" + name + ", " + role + ", $" + salary + ", " + address + ", " + skills + "}";
    }
}
