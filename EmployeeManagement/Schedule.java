package EmployeeManagement;

import java.util.ArrayList;
import java.util.List;

public class Schedule implements Scheduler {

    /**
     * Manages employee shift scheduling, including adding, changing, swapping,
     * and resetting schedules, as well as tracking total hours worked.
     * 
     * @param shifts
     * @param totalHours
     * @param date
     * @param hours
     * @param swapMine
     * @param swapWith
     * @param e
     * @param slot
     */

    // Store employee schedules as "YYYY-MM-DD, (# hrs)"
    private List<String> shifts = new ArrayList<>();
    private int totalHours = 0;

    public int getTotalHours(){
        return totalHours;
    }

    public void addShift(String date, int hours) {
        shifts.add(date + ", " + hours + " hrs");
        totalHours += hours;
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

    public String changeSchedule(String date, int hours){
        if (hours == 0) {
            return "No changes, no hours inputted.";
        }

        if (hours > 0) {
            String newShift = date + " " + " (" + hours + " hrs)";
            shifts.add(newShift);

            totalHours += hours;
            return "Shift added: " + newShift + "\nNew total hours: " + totalHours;
        } 

        for (int i = 0; i < shifts.size(); i++) {
            if (shifts.get(i).startsWith(date)) {
                String removed = shifts.remove(i);
                totalHours += hours;
                if (totalHours < 0) totalHours = 0;
                return "Shift removed: " + removed + "\nNew total hours: " + totalHours;
            }
        }

        return "No shifts for " + date;
    }

    public String swapSchedule(Employee swapMine, Employee swapWith){
        System.out.printf("Currently swapping %s schedule...", swapMine.getFullName());
        System.out.printf("\nSwapping %s schedule with %s schedule...", swapMine.getFullName(), swapWith.getFullName());

        Schedule otherSchedule = swapWith.getSchedule();

        List<String> tempShifts = new ArrayList<>(this.shifts);
        int tempHours = this.totalHours;

        this.shifts = new ArrayList<>(otherSchedule.shifts);
        this.totalHours = otherSchedule.totalHours;

        otherSchedule.shifts = tempShifts;
        otherSchedule.totalHours = tempHours;

        String swap_confirmation = String.format("\nSchedule for %s has been swapped with schedule for %s.", swapMine.getFullName(), swapWith.getFullName());
        return (swap_confirmation);
    }


    public boolean approvalStatus(){
        return false;
    }

    public int hoursLeftPTO(){
        int hoursPTO= 0;
        return hoursPTO;
    }

    @Override
    public boolean canAssignShift(Employee e, String slot) {
        return totalHours < 40;
    }

    @Override
    public void resetSchedule(Employee e) {
        shifts.clear();
        totalHours = 0;
    }

    @Override
    public String scheduleSummary(Employee e) {
        return e.getFullName() + " has " + shifts.size() + " shifts totaling " + totalHours + " hours.";
    }

}
