package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import EmployeeManagement.HourlyEmployee;
import EmployeeManagement.LeaveRequest;

public class test_LeaveRequest {

    private HourlyEmployee employee;
    private LeaveRequest leaveRequest;

    @BeforeEach
    public void setUp() throws Exception {
        HourlyEmployee.resetCount();
        employee = new HourlyEmployee("Ysbrandt", "Seghers", 101, 2, 20.0, 40, "ysbrandt.seghers@gmail.com", "3");
        leaveRequest = new LeaveRequest(employee, "Pending", 1, "PTO", 3, 40, "Need a vacation");
    }

    @Test
    public void testLeaveRequest() {
        leaveRequest.requestLeave();
        assertEquals("Pending", leaveRequest.requestStatus());
    }

    @Test
    public void testApproveLeave() {
        leaveRequest.approveLeave();
        assertTrue(leaveRequest.isLeaveApproved());
    }

    @Test
    public void testRejectLeave() {
        leaveRequest.rejectLeave();
        assertEquals("Rejected", leaveRequest.requestStatus());
    }

}
