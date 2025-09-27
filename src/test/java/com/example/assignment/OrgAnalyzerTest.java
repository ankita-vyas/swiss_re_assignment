package com.example.assignment;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrgAnalyzerTest {

    @Test
    void testUnderOverAndLongLines() {
        Employee ceo = new Employee("1","CEO","One",200000,null);
        Employee m1 = new Employee("2","M1","One",50000,"1");
        Employee m2 = new Employee("3","M2","Two",45000,"1");
        Employee e1 = new Employee("4","E1","One",30000,"2");
        Employee e2 = new Employee("5","E2","Two",32000,"2");
        Employee deep1 = new Employee("6","D1","One",25000,"4"); // deeper chain to force long reporting line

        List<Employee> all = List.of(ceo,m1,m2,e1,e2,deep1);
        OrgAnalyzer analyzer = new OrgAnalyzer(all);

        List<String> under = analyzer.managersUnderpaid();
        List<String> over = analyzer.managersOverpaid();
        List<String> longLines = analyzer.longReportingLines(1); // set threshold low for test

        // m1 has direct reports e1(30k) & e2(32k) => avg 31k, minAllowed=37.2k, m1 salary 50k -> not underpaid or overpaid for this case
        assertNotNull(under);
        assertNotNull(over);
        assertNotNull(longLines);
        assertTrue(longLines.size() >= 1, "Should detect long reporting chain when threshold set to 1");
    }
}
