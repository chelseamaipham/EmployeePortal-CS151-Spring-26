# EmployeePortal-CS151-Spring-26
An Employee Portal used by HR and workers in business enterprises.


## Overview
**Classes included:**
- `Main`: Main method that runs and navigates the menu and scanners for user input
- `Employee`: Stores employee information like name, ID, job details, and more
- `Department`: Groups employee information by department
- `Schedule`: Handles employee schedules
- `Payroll`: Tracks and processes employee pay
- `LeaveRequest`: Manages time-off requests
- `Benefits`: Stores and displays employee benefits
- `Recruitment`: Keeps track of new hires and open positions


  
## Design

### Navigation

- Every menu runs inside a `while(true)` loop and takes you to a sub-menu through different switch cases. It will keep you in the current menu until you select return at the bottom or type `EXIT`.
- Typing `EXIT` during menues will terminate the program.
- Each sub-menu is its own static method that takes the shared scanner.


## Installation Instructions

## Usage

## Contributions
- Addison Schleigh: Employee, Department and HourlyEmployee
  - Interface design
- Shannon Lo: Recruitment, Schedule, and Payroll
  - UML Diagram
- Ysbrandt Seghers: LeaveRequest and Benefits
