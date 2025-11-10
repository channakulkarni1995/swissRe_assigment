package com.example.swissre;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class CompanyAnalyzerTest {

    @Test
    public void testLoadEmployees() throws Exception {
        CompanyAnalyzer analyzer = new CompanyAnalyzer();
        Map<Integer, Employee> map = analyzer.loadEmployees("src/test/resources/employees.csv");
        assertEquals(5, map.size());
    }

    @Test
    public void testFindCEO() throws Exception {
        CompanyAnalyzer analyzer = new CompanyAnalyzer();
        Map<Integer, Employee> map = analyzer.loadEmployees("src/test/resources/employees.csv");
        Employee ceo = analyzer.findCEO(map);
        assertNotNull(ceo);
        assertNull(ceo.getManagerId());
    }
}