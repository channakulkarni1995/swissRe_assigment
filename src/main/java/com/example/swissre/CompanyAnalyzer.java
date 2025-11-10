package com.example.swissre;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CompanyAnalyzer {

    public Map<Integer, Employee> loadEmployees(String filePath) throws IOException {
        Map<Integer, Employee> map = new HashMap<>();

        List<String> lines = Files.readAllLines(Paths.get(filePath));
        for (int i = 1; i < lines.size(); i++) {
            String[] parts = lines.get(i).split(",");
            int id = Integer.parseInt(parts[0]);
            String first = parts[1];
            String last = parts[2];
            double salary = Double.parseDouble(parts[3]);
            Integer managerId = parts.length > 4 && !parts[4].isEmpty() ? Integer.parseInt(parts[4]) : null;
            map.put(id, new Employee(id, first, last, salary, managerId));
        }


        for (Employee e : map.values()) {
            if (e.getManagerId() != null) {
                Employee manager = map.get(e.getManagerId());
                if (manager != null) manager.addSubordinate(e);
            }
        }
        return map;
    }

    public Employee findCEO(Map<Integer, Employee> map) {
        for (Employee e : map.values()) {
            if (e.getManagerId() == null) return e;
        }
        return null;
    }

    public void analyze(Map<Integer, Employee> employees) {
        Employee ceo = findCEO(employees);
        if (ceo == null) {
            System.out.println("No CEO found!");
            return;
        }

        System.out.println("---- Manager Salary Analysis ----");
        checkSalaries(ceo);

        System.out.println("\n---- Reporting Line Depth ----");
        checkDepth(ceo, 0);
    }

    private void checkSalaries(Employee manager) {
        if (manager.getSubordinates().isEmpty()) return;

        double avg = manager.getSubordinates().stream().mapToDouble(Employee::getSalary).average().orElse(0);
        double minAllowed = avg * 1.2;
        double maxAllowed = avg * 1.5;

        if (manager.getSalary() < minAllowed) {
            System.out.printf("%s earns %.2f less than allowed%n", manager.getFullName(), minAllowed - manager.getSalary());
        } else if (manager.getSalary() > maxAllowed) {
            System.out.printf("%s earns %.2f more than allowed%n", manager.getFullName(), manager.getSalary() - maxAllowed);
        }

        for (Employee sub : manager.getSubordinates()) {
            checkSalaries(sub);
        }
    }

    private void checkDepth(Employee emp, int depth) {
        if (depth > 4) {
            System.out.printf("%s has reporting line too long by %d levels%n", emp.getFullName(), depth - 4);
        }

        for (Employee sub : emp.getSubordinates()) {
            checkDepth(sub, depth + 1);
        }
    }
}