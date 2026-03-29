package EmployeeManagement;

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

    public void approveLeave(){
        if(this.status.equals("Pending")){
            this.status = "Approved";
        }
    }

    public void rejectLeave(){
        if(this.status.equals("Pending")){
            this.status = "Rejected";
        }
    }

    public String leaveReason(String reason){
        this.reason = reason;
        return this.reason;
    }
}
