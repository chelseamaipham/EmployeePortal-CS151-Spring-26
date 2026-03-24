import java.util.Scanner;

public class Main {
    //Where UI/UX will be managed
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String input;
        while(true) {
            System.out.println("Main Menu");
            System.out.println("1. Employee");
            System.out.println("2. Department");
            System.out.println("3. Recruitment");
            System.out.println("4. Payroll");
            System.out.println("5. Benefits");
            System.out.println("6. Leave Request");
            System.out.println("Enter a choice: 1-6 (or EXIT)");
            input = scanner.nextLine();

            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }

            switch(input){
                case "1":
                    employeeMenu(scanner);
                    break;
            }
        }
    }

    public static void employeeMenu(Scanner scanner) {
        while(true){
            System.out.println("EmployeeMenu");
            System.out.println("1. Add Employee");
            System.out.println("2. Return to previous Menu");
            String input = scanner.nextLine();

            if(input.equals("EXIT")){
                System.out.println("Exiting Program...");
                System.exit(0);
                return;
            }
            switch (input){
                case "1":
                    System.out.println("Adding Employee...");
                    break;
                case "2":
                    System.out.println("Returning to previous menu");
                    return;
            }
        }
    }
}
