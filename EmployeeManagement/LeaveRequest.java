package EmployeeManagement;
public class LeaveRequest {
    private int requestID;
    private String status;
    private String leaveType;
    private int numDaysLeave;
    private Employee employee;
    private int hoursLeftPTO;

    public LeaveRequest(Employee employee, String status, int requestID, String leaveType, int numDaysLeave, int hoursLeftPTO){
        this.employee = employee;
        this.status = "";
        this.requestID = requestID;
        this.leaveType = "";
        this.numDaysLeave = numDaysLeave;
        this.hoursLeftPTO = hoursLeftPTO;
    }

    public String requestLeave() {
        return "";
    }
    public boolean leaveApproved(){
        return false;
    }
    public String getStatus(){
        return status;
    }
    public int getHoursLeftPTO(){
        return hoursLeftPTO;
    }
    public int getNumDaysLeave(){
        return numDaysLeave;
    }
}
