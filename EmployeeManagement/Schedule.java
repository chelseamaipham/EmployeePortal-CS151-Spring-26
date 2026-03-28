package EmployeeManagement;

import java.util.ArrayList;
import java.util.List;

public class Schedule {

    // Store employee schedules as "YYYY-MM-DD, (# hrs)"
    private List<String> shifts = new ArrayList<>();
    private int totalHours = 0;

    public int getTotalHours(){
        return totalHours;
    }

    public String currentSchedule(){
        if (shifts.isEmpty()){
            return "No shifts.";
        }

        String employee_schedule = "Current Employee Schedule: \n";
        for (int i=0; i < shifts.size(); i++) {
            employee_schedule += (i + 1) + "." + shifts.get(i) + "\n";
        }

        employee_schedule += "Total hours: " + totalHours;
        return employee_schedule;

    }

    public String changeSchedule(){
        return ("");
    }

    public String swapSchedule(Employee swapMine, Employee swapWith){
        System.out.printf("Currently swapping %s schedule...", swapMine.getFullName());
        System.out.printf("Swapping %s schedule with %s schedule...", swapMine.getFullName(), swapWith.getFullName());

        Schedule otherSchedule = swapWith.getSchedule();

        List<String> tempShifts = new ArrayList<>(this.shifts);
        int tempHours = this.totalHours;

        this.shifts = new ArrayList<>(otherSchedule.shifts);
        this.totalHours = otherSchedule.totalHours;

        otherSchedule.shifts = tempShifts;
        otherSchedule.totalHours = tempHours;

        String swap_confirmation = String.format("Schedule for % has been swapped with schedule for %.", swapMine.getFullName(), swapWith.getFullName());
        return (swap_confirmation);
    }


    public boolean approvalStatus(){
        return false;
    }

    public int hoursLeftPTO(){
        int hoursPTO= 0;
        return hoursPTO;
    }



}
