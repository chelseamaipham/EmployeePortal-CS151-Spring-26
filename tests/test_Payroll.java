package tests;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;


import EmployeeManagement.Department;
import EmployeeManagement.Employee;
import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Payroll;

public class test_Payroll {

    private HourlyEmployee he;
    private Payroll payroll;
 
    @BeforeEach
    public void setup() {
        HourlyEmployee.resetCount();
    }


    @Test
    public void testWageStatus() {
        HourlyEmployee.resetCount();

        try {
            he = new HourlyEmployee("Shannon", "Lo", 8888, 0270, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        payroll = new Payroll();
        assertEquals("$800.00", he.getPay());
    }
    
}
