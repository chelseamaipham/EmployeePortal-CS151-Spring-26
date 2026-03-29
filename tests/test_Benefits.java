package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import EmployeeManagement.Benefits;
import EmployeeManagement.HourlyEmployee;

public class test_Benefits {

    private Benefits benefits;

    @BeforeEach
    public void setUp() throws Exception {
        HourlyEmployee employee = new HourlyEmployee("Jane", "Doe", 1001, 5678, 25, 40, "jane@email.com", "(555) 123-4567");
        benefits = new Benefits(employee, "Gold", "Active", 1, "2024-01-01", "2025-01-01", "");
    }

    @Test
    public void testBenefitStatusActive() {
        assertEquals("Medical Coverage", benefits.benefitStatus("Active"));
    }

    @Test
    public void testBenefitStatusInactive() {
        assertEquals("You are not actively covered", benefits.benefitStatus("Inactive"));
    }

    @Test
    public void testCancelEnrollment() {
        benefits.cancelEnrollment("Personal reasons");
        assertEquals("Canceled", benefits.getStatus());
    }
}