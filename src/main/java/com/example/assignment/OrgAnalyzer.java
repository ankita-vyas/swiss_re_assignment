package com.example.assignment;

import java.util.*;
import java.util.stream.Collectors;

public class OrgAnalyzer {

    private final Map<String, Employee> employeesById;
    private final List<Employee> roots; // CEOs or top-level if multiple

    public OrgAnalyzer(Collection<Employee> employees) {
        this.employeesById = employees.stream().collect(Collectors.toMap(Employee::getId, e -> e));
        // connect manager relationships
        for (Employee e : employees) {
            String mid = e.getManagerId();
            if (mid != null && employeesById.containsKey(mid)) {
                employeesById.get(mid).addDirectReport(e);
            }
        }
        // find roots (no manager or manager not present)
        this.roots = employees.stream().filter(e -> e.getManagerId() == null || !employeesById.containsKey(e.getManagerId())).collect(Collectors.toList());
    }

    public List<String> managersUnderpaid() {
        List<String> result = new ArrayList<>();
        for (Employee m : employeesById.values()) {
            if (m.getDirectReports().isEmpty()) continue;
            double avg = m.getDirectReports().stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
            double minAllowed = avg * 1.20;
            if (m.getSalary() < minAllowed) {
                double diff = minAllowed - m.getSalary();
                result.add(String.format("%s earns %.2f less than minimum (needs >= %.2f).", m, diff, minAllowed));
            }
        }
        return result;
    }

    public List<String> managersOverpaid() {
        List<String> result = new ArrayList<>();
        for (Employee m : employeesById.values()) {
            if (m.getDirectReports().isEmpty()) continue;
            double avg = m.getDirectReports().stream().mapToDouble(Employee::getSalary).average().orElse(0.0);
            double maxAllowed = avg * 1.50;
            if (m.getSalary() > maxAllowed) {
                double diff = m.getSalary() - maxAllowed;
                result.add(String.format("%s earns %.2f more than maximum (allowed <= %.2f).", m, diff, maxAllowed));
            }
        }
        return result;
    }

    public List<String> longReportingLines(int allowedManagersBetween) {
        List<String> result = new ArrayList<>();
        // For each root, run DFS and compute depth (number of managers above)
        for (Employee root : roots) {
            Deque<Pair> stack = new ArrayDeque<>();
            stack.push(new Pair(root, 0)); // root has 0 managers above
            while (!stack.isEmpty()) {
                Pair p = stack.pop();
                Employee e = p.employee;
                int managersAbove = p.depth;
                if (managersAbove > allowedManagersBetween) {
                    result.add(String.format("%s has %d managers between them and the CEO (exceeds by %d)", e, managersAbove, managersAbove - allowedManagersBetween));
                }
                for (Employee dr : e.getDirectReports()) {
                    stack.push(new Pair(dr, managersAbove + 1));
                }
            }
        }
        return result;
    }

    private static class Pair {
        Employee employee;
        int depth;
        Pair(Employee e, int d) { employee = e; depth = d; }
    }
}
