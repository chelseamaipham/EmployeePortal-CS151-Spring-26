package tests;

import org.junit.Test;

import EmployeeManagement.Department;
import EmployeeManagement.Employee;
import EmployeeManagement.HourlyEmployee;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;

public class test_Department {
    @Test
    public void test_name() throws Exception{
        HourlyEmployee he = new HourlyEmployee(null, null, 0, 0, 0, 0,null,null);
        ArrayList<Employee> empList = new ArrayList<Employee>();
        empList.add(he);
        Department dept = new Department(1234,"Accounting", empList, 80000);
        String name = dept.getDepartmentName();
        assertEquals("Accounting", name);
    }
}
