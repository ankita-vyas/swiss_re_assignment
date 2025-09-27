package com.example.assignment;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {
    public static List<Employee> read(Path path) throws IOException {
        List<Employee> out = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String header = br.readLine();
            if (header == null) return out;
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 5) continue;
                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                double salary;
                try {
                    salary = Double.parseDouble(parts[3].trim());
                } catch (NumberFormatException ex) {
                    System.err.println("Skipping line with invalid salary: " + line);
                    continue;
                }
                String managerId = parts[4].trim();
                if (managerId.isBlank()) managerId = null;
                out.add(new Employee(id, first, last, salary, managerId));
            }
        }
        return out;
        
    }
}
