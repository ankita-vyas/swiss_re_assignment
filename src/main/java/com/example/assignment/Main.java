package com.example.assignment;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Path csv = Paths.get(args.length > 0 ? args[0] : "data/sample.csv");
        System.out.println("Reading CSV: " + csv.toAbsolutePath());
        List<Employee> employees = CsvReader.read(csv);
        OrgAnalyzer analyzer = new OrgAnalyzer(employees);

        System.out.println("\n--- Managers who earn LESS than they should ---");
        List<String> under = analyzer.managersUnderpaid();
        if (under.isEmpty()) System.out.println("None found.");
        else under.forEach(System.out::println);

        System.out.println("\n--- Managers who earn MORE than they should ---");
        List<String> over = analyzer.managersOverpaid();
        if (over.isEmpty()) System.out.println("None found.");
        else over.forEach(System.out::println);

        System.out.println("\n--- Employees with reporting lines TOO LONG (more than 4 managers between them and CEO) ---");
        List<String> longLines = analyzer.longReportingLines(4);
        if (longLines.isEmpty()) System.out.println("None found.");
        else longLines.forEach(System.out::println);
    }
}
