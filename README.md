# EmployeePortal-CS151-Spring-26
An Employee Portal used by HR and workers in business enterprises.


## Overview

The EmployeePortal program is a console Employee Management System designed for human resources staff and employees to access and manage employment related information. It provides a centralized interface where users can perform tasks such as adding and managing employee records, organizing departments, handling recruitment processes, and viewing payroll details. In addition, it allows users to manage benefits, submit and track leave requests, and review work schedules. The menu and sub-menu structure makes it easy to navigate, enabling all users to maintain thier own data and statuses efficiently while giving also a simple way to view and manage their own work-related information and resources.


**Classes included:**
- `Main`: Main method that runs and navigates the menu and scanners for user input
- `Employee`: Stores employee information like name, ID, job details, and more
- `Department`: Groups employee information by department
- `Schedule`: Handles employee schedules
- `Payroll`: Tracks and processes employee pay
- `LeaveRequest`: Manages time-off requests
- `Benefits`: Stores and displays employee benefits
- `Recruitment`: Keeps track of new hires and open positions


---
## Design

### Navigation

- Every menu runs inside a `while(true)` loop and takes you to a sub-menu through different switch cases. It will keep you in the current menu until you select return at the bottom or type `EXIT`.
- Typing `EXIT` during menus will terminate the program.
- Each sub-menu is its own static method that takes the shared scanner.

### Lookup Pattern

All menus follow the same pattern for finding employees and departments:

1. Print all entries in the relevant map (ID + name)
2. Prompt the user to enter an ID
3. Use `containsKey()` to validate the input
4. Retrieve the object with `map.get(id)`
5. Call the appropriate method on the retrieved object


## Installation Instructions
### Prerequisites:
- Java JDK
- VS Code

### 1. Cloning the Repository
Open a terminal and run:
```
git clone https://github.com/your-org/EmployeePortal-CS151-Spring-26.git
cd EmployeePortal-CS151-Spring-26
```

### 2. Running the Program

From the root of the project, compile and run using the command line:

1. Compile all Java files.
2. Run the program, specifically run Main.java.
3. The main menu will appear in the terminal.




## Usage

This program is an Employee Portal used through your terminal. You interact with it by typing the numbers that select options from the different menus and sub-menus.

### Starting the Program
- Run the `Main` class.
- The main menu will appear with options numbered 1 through 7.
- Type a number and press Enter to choose an option.



#### Main Menu

1. Employee
2. Department
3. Recruitment
4. Payroll
5. Benefits
6. Leave Request
7. Schedule


#### Employee Menu
1. Add Employee
2. List Employees
3. View Employee Details
4. Update Contact Info
5. Update Work Info (Rate/Hours)
6. Return to Previous Menu
   

#### Department Menu
1. Add Department
2. View Departments
3. View Department Details
4. Set Budget
5. Generate Employee Report
6. Generate Department Report
7. Approve Employee Request
8. Reject Employee Request
9. Return to Previous Menu


#### Recruitment Menu
1. Hire Employee
2. Fire Employee
3. Transfer Employee
4. Internal Hire
5. Referral
6. Generate Employee Report
7. Generate Department Report
8. Calculate Employee Budget
9. Return to Previous Menu 


#### Payroll Menu
1. View Wage Status
2. View Pay Frequency
3. Request Pay Stub
4. Request Payroll Report
5. View Projected Hours
6. Apply Bonus Pay
7. Generate Employee Report
8. Generate Department Report
9. Calculate Employee Budget
10. Can Assign Shift?
11. Reset Employee Schedule
12. Schedule Summary
13. Return to Previous Menu 


#### Benefits Menu
1. View Current Benefits
2. View Benefit Status
3. Cancel Enrollment
4. Generate Employee Report
5. Generate Department Report
6. Calculate Budget Impact
7. Approve Request
8. Reject Request
9. View Pending Requests
10. Return to Previous Menu


#### Leave Request Menu
1. Submit Leave Request
2. Check Approval Status
3. View Request Status
4. Approve Leave
5. Reject Leave
6. View Reason for Leave
7. View Hours Left of PTO
8. View Number of Days of Leave
9. Generate Employee Report
10. Generate Department Report
11. Calculate Budget Impact
12. Approve Request (Interface)
13. Reject Request (Interface)
14. View Pending Requests
15. Return to Previous Menu

#### Schedule Menu
1. View Employee Schedule
2. View Total Hours
3. Swap Schedules
4. Check if Can Assign Shift
5. Reset Schedule
6. Schedule Summary
7. Set Employee Schedule
8. Return to Previous Menu



## Contributions
- Addison Schleigh: Employee, Department and HourlyEmployee
  - Interface design and @Overrides
- Shannon Lo: Recruitment, Schedule, and Payroll
  - UML Diagram
  - Creating existing employee information
- Ysbrandt Seghers: LeaveRequest and Benefits
  - Managing Presentation Recording
