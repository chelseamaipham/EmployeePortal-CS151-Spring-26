package tests;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import EmployeeManagement.Employee;
import EmployeeManagement.HourlyEmployee;

public class test_Employee {
    private HourlyEmployee he;

    @BeforeEach
    public void setup() {
        HourlyEmployee.resetCount();
    }

    @Test
    public void testName(){
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 20, 40, "Email", "111");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        String name = he.getFullName();
        assertEquals("John Doe", name);
    }

    @Test
    public void testPay(){
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 20, 40, "Email", "111");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        String pay = he.getPay();
        assertEquals("$800.00", pay);
    }

    @Test
    public void testEmploymentType(){
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 20, 40, "Email","Phone");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        assertEquals("Hourly Employee", he.getEmploymentType());
    }

    @Test
    public void testExtimateAnnPay() throws Exception{
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 20, 40, "Email", "111");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        String annPay = he.estimateAnnualPay();
        assertEquals("$41600.00",annPay);
    }

    @Test
    public void testFullTime() throws Exception{
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 80, 40, "Email", "111");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        assertTrue(he.isFullTime());
    }

    @Test
    public void testBonus() throws Exception{
        HourlyEmployee.resetCount();
        try {
            he = new HourlyEmployee("John", "Doe", 1234, 5678, 30, 50, "Email", "111");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        double bonus = he.calculateBonus();
        assertEquals(75.0,bonus);
    }

    @Test
    public void testObjectLimit() throws Exception{
        HourlyEmployee.resetCount();
        for(int i = 0; i < 100; i++){
            new HourlyEmployee("John","Doe",i,5678,20,40,"Email","Phone");
        }

        assertThrows(Exception.class, () -> {
            new HourlyEmployee("Last", "One", 1234, 5678, 20, 40,"Email","Phone");
        });
    }
}
