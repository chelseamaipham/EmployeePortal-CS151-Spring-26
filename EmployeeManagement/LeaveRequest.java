package EmployeeManagement;
public class LeaveRequest {
    private int requestID;
    private String status;
    private String leaveType;
    private int numDaysLeave;
    private Employee employee;
    private int hoursLeftPTO;
    private String reason;

    public LeaveRequest(Employee employee, String status, int requestID, String leaveType, int numDaysLeave, int hoursLeftPTO, String reason){
        this.employee = employee;
        this.status = status;
        this.requestID = requestID;
        this.leaveType = leaveType;
        this.numDaysLeave = numDaysLeave;
        this.hoursLeftPTO = hoursLeftPTO;
        this.reason = "";
    }

    public String requestLeave() {
        //What do we want this method to look like?
        return "Pending";
    }
    public boolean isLeaveApproved(){
        return status.equals("Approved");
    }

    public String requestStatus(){
        return status;
    }

    public int getHoursLeftPTO(){
        return hoursLeftPTO;
    }
    public int getNumDaysLeave(){
        return numDaysLeave;
    }
    public void approveLeave(String status){
        if(status.equals("Pending")){
            status = "Approved";
        }
    }
    public void rejectLeave(String status){
        if(status.equals("Pending")){
            status = "Rejected";
        }
    }

    public String leaveReason(String reason){
        this.reason = reason;
        return this.reason;
    }


}
