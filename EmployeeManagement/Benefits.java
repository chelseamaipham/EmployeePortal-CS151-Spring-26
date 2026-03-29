package EmployeeManagement;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Benefits {
    private Employee employee;
    private String planLevel;
    private String status;
    private int benefitID;
    private String enrollmentDate;
    private String expiryDate;
    private String cancelReason;
    static int count;
    static int MAX_INSTANCE = 100;
    private Benefits benefits;

    public Benefits(Employee employee, String planLevel, String status, int benefitID, String enrollmentDate, String expiryDate, String cancelReason) throws Exception{
        count++;
        if(count > MAX_INSTANCE){
            throw new Exception("Exceeded object limit");
        }

        this.employee = employee;
        this.planLevel = planLevel;
        this.status = status;
        this.benefitID = benefitID;
        this.enrollmentDate = enrollmentDate;
        this.expiryDate = expiryDate;
        this.cancelReason = cancelReason;
    }

    @BeforeEach
    public void setUp() throws Exception {
        benefits = new Benefits(employee, "Gold", "Active", 1, "2024-01-01", "2025-01-01", ""); // <-- inside setUp
    }

    @Test
    public void testBenefitStatusActive() {
        assertEquals("Medical Coverage", benefits.benefitStatus("Active"));
    }

    @Test
    public void testBenefitStatusInactive() {
        assertEquals("You are not actively covered", benefits.benefitStatus("Inactive"));
    }

    @Test
    public void testCancelEnrollment() {
        String result = benefits.cancelEnrollment("Personal reasons");
        assertEquals("Canceled", benefits.getStatus());
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String s){
        status = s;
    }
    public String getPlanLevel(){
        return planLevel;
    }
    public void changePlanLevel(String s){
        planLevel = s;
    }
    public int getBenefitID(){
        return benefitID;
    }
    public void setBenefitID(int i){
        benefitID = i;
    }
    public String currentBenefits(int benefitID){
        if(benefitID == 1) {
            return "Medical Coverage";
        }
        if(benefitID == 2) {
            return "Medical Coverage and Dental Coverage";
        }
        if(benefitID == 3){
            return "Medical Coverage and Dental Coverage";
        }
        return "No Benefits";
    }
    public String benefitStatus(String status){
        if(status.equals("Active")){
            return currentBenefits(benefitID);
        } else {
            return "You are not actively covered";
        }
    }
    public String cancelEnrollment(String reason){
        if(!status.equals("Active")){
            return "Benefits are inactive";
        }
        status = "Canceled";
        cancelReason = reason;

        return "Benefits canceled: " + reason;
    }

    public String getEnrollmentDate(){
        return enrollmentDate;
    }
    public void setEnrollmentDate(String e){
        enrollmentDate = e;
    }
    public String getExpiryDate(){
        return expiryDate;
    }
    public void setExpiryDate(String s){
        expiryDate = s;
    }

}