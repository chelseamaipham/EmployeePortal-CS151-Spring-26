package tests;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.Schedule;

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
            he1 = new HourlyEmployee("Addison", "Schleigh", 7853, 5678, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        assertEquals(0, he1.getSchedule().getTotalHours());
    }


    @Test
    public void testCurrentScheduleEmpty() {
        HourlyEmployee.resetCount();
        try {
            he1 = new HourlyEmployee("Ysbrandt", "Seghurs", 6342, 5678, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        assertEquals("No shifts.", he1.getSchedule().currentSchedule());
    }

    @Test
    public void testCurrentScheduleWithShifts() {
        HourlyEmployee.resetCount();
        try {
            he1 = new HourlyEmployee("Shannon", "Lo", 7345, 5678, 20, 40, "Email", "111");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        Schedule schedule = he1.getSchedule();

        schedule.addShift("2026-01-29", 5);
        schedule.addShift("2026-01-30", 9);

        String result = schedule.currentSchedule();
        assertTrue(result.contains("2026-01-29"));
        assertTrue(result.contains("2026-01-30"));
    }

}
