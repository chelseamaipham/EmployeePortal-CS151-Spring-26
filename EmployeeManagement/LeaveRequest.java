package EmployeeManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static EmployeeManagement.HourlyEmployee.MAX_INSTANCE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LeaveRequest {
    private int requestID;
    private String status;
    private String leaveType;
    private int numDaysLeave;
    private Employee employee;
    private int hoursLeftPTO;
    private String reason;
    private LeaveRequest leaveRequest;
    static int MAX_INSTANCE = 100;
    static int count;

    public LeaveRequest(Employee employee, String status, int requestID, String leaveType, int numDaysLeave, int hoursLeftPTO, String reason) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
            throw new Exception("Exceeded object limit");
        }

        this.employee = employee;
        this.status = status;
        this.requestID = requestID;
        this.leaveType = leaveType;
        this.numDaysLeave = numDaysLeave;
        this.hoursLeftPTO = hoursLeftPTO;
        this.reason = reason;
    }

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
        leaveRequest.approveLeave("Y");
        assertTrue(leaveRequest.isLeaveApproved());
    }

    @Test
    public void testRejectLeave() {
        leaveRequest.rejectLeave("N");
        assertEquals("Rejected", leaveRequest.requestStatus());
    }

    public String requestLeave() {
        this.status = "Pending";
        System.out.println("Leave request submitted for employee: " + employee.getFullName());
        return "Pending";
    }
    public boolean isLeaveApproved(){
        if(status.equals("Approved")){
            return true;
        } else {
            return false;
        }
    }

    public String requestStatus(){
        System.out.println("Leave Request Status: " + status);

        return status;
    }

    public int getHoursLeftPTO(){
        System.out.println("Hours of PTO left: " + hoursLeftPTO);
        return hoursLeftPTO;
    }
    public int getNumDaysLeave(){
        System.out.println("Number of days of leave left: " + numDaysLeave);
        return numDaysLeave;
    }
    public void approveLeave(String status){
        if(this.status.equals("Pending")){
            this.status = "Approved";
        }
    }
    public void rejectLeave(String status){
        if(this.status.equals("Pending")){
            this.status = "Rejected";
        }
    }

    public String leaveReason(String reason){
        this.reason = reason;
        return this.reason;
    }


}
