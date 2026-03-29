package tests;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import EmployeeManagement.HourlyEmployee;
 
import static org.junit.jupiter.api.Assertions.assertEquals;

public class test_Schedule {

    private HourlyEmployee he1;
    private HourlyEmployee he2;

    @BeforeEach
    public void setup() {
        HourlyEmployee.resetCount();
    }
 
    @Test
    public void testGetTotalHours() {
        HourlyEmployee.resetCount();
        try {
            he1 = new HourlyEmployee("Addison", "Schleigh", 1234, 5678, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        assertEquals(0, he1.getSchedule().getTotalHours());
    }


    @Test
    public void testCurrentScheduleEmpty() {
        HourlyEmployee.resetCount();
        try {
            he1 = new HourlyEmployee("Ysbrandt", "Seghurs", 1234, 5678, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        assertEquals("No shifts.", he1.getSchedule().currentSchedule());
    }

}
