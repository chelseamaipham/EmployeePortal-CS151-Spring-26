package EmployeeManagement;

import java.util.ArrayList;
import java.util.List;

public class Schedule {

    // Store employee schedules as "YYYY-MM-DD, (# hrs)"
    private List<String> shifts = new ArrayList<>();
    private int totalHours = 0;

    public String currentSchedule(){
        if (shifts.isEmpty()) {
            return "No shifts scheduled.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Current Employee Schedule:\n");
        int i = 1;
        for (String shift : shifts) {
            sb.append(i + ". " + shift + "\n");
            i++;
        }
        sb.append("Total hours: " + totalHours);
        return sb.toString();
    }

    public String changeSchedule(String date, String startTime, String endTime, int hours) {
        if (hours > 0) {
            // Adding a shift
            String newShift = date + " " + startTime + " - " + endTime + " (" + hours + " hrs)";
            shifts.add(newShift);
            totalHours += hours;
            return "Shift added: " + newShift + "\nNew total hours: " + totalHours;
        } else if (hours < 0) {
            // Subtracting hours — remove last shift that matches the date
            for (int i = 0; i < shifts.size(); i++) {
                if (shifts.get(i).startsWith(date)) {
                    String removed = shifts.remove(i);
                    totalHours += hours; // hours is negative so this subtracts
                    if (totalHours < 0) totalHours = 0; // guard against going below 0
                    return "Shift removed: " + removed + "\nNew total hours: " + totalHours;
                }
            }
            return "No shift found on " + date + " to remove.";
        } else {
            return "No change made — hours cannot be 0.";
        }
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


        String swap_confirmation = String.format(
            "Schedule for %s has been swapped with schedule for %s.",
            swapMine.getFullName(), swapWith.getFullName()
        );

        String swap_confirmation = String.format(
            "Schedule for %s has been swapped with schedule for %s.",
            swapMine.getFullName(), swapWith.getFullName()
        );        
        
        return swap_confirmation;

        
    }


    public boolean approvalStatus(){
        return false;
    }

    public int hoursLeftPTO(){
        int hoursPTO= 0;
        return hoursPTO;
    }

    public int getTotalHours() {
        return totalHours;
    }



}
