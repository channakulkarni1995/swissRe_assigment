
package com.example.swissre;

import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: java -jar company-analysis.jar <employees.csv>");
            System.exit(1);
        }

        CompanyAnalyzer analyzer = new CompanyAnalyzer();
        Map<Integer, Employee> employees = analyzer.loadEmployees(args[0]);
        analyzer.analyze(employees);
    }
}
