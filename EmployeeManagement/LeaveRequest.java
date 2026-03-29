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

        // Option to request Leave for a certain employee by entering employee ID

        // Enter up to 150 words to file a leave request
        // Enter number of hours PTO employee is requesting to use
        // confirmation button for submission
        // submit button

        // Automatically set to not approved once submitted -- > boolean false

        return "Pending";
    }
    public boolean isLeaveApproved(){
        // press Y to approve Leave
        // press N to decline Leave request
        return status.equals("Approved");
    }

    public String requestStatus(){
        // "leave request status: Not approved." --> automatically set as not approved at time of submission
        // once isLeaveApproved is checked, if status.equals("Approved"), then set requestStatus as approved, and print leave approved
        return status;
    }

    public int getHoursLeftPTO(){
        // Hours of PTO set at 40 hours for every employee
        // once leaveRequest is appoved, remove PTO hours according to the request
        return hoursLeftPTO;
    }
    public int getNumDaysLeave(){ 
        // Leave is considered not PTO, employees cannot use PTO hours to cover an approved leave
        // Leaves are only paid (at a normal rate) for Medical or Maternity leaves.
        // Leave requests are considered for longer *days* off: such as sabbatical etc. 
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
