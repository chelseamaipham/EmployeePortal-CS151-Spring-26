package EmployeeManagement;

public class Schedule {

    public String currentSchedule(){
        return ("");
    }

    public String changeSchedule(){
        return ("");
    }

    public String swapSchedule(Employee swapMine, Employee swapWith){
        System.out.printf("Currently swapping %s schedule...", swapMine);
        System.out.printf("Swapping %s schedule with %s schedule...", swapMine, swapWith);

        String swap_confirmation = String.format("Schedule for % has been swapped with schedule for %", swapMine, swapWith);
        return (swap_confirmation);
    }

    public void requestLeave(){

    }

    public String leaveReason(){
        return ("");
    }

    public String leaveDoc(){
        return ("");
    }

    public boolean approvalStatus(){
        return false;
    }

    public int hoursLeftPTO(){
        int hoursPTO= 0;
        return hoursPTO;
    }



}
