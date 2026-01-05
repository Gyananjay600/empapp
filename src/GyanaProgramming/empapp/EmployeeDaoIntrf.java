package GyanaProgramming.empapp;

public interface EmployeeDaoIntrf {

    // Create Employee
    public void createEmployee(Employee emp);
    // Show all Employee
    public void showAllEmployee();
    // Show Employee based on id
    public void showEmployeeBasedOnID(int id);
    // update the employee
    public void updateEmployeeName(int id,String name);
    public void updateEmployeeSalary(int id,double salary);
    public void updateEmployeeAge(int id,int age);
    // Delete employee
    public void  deleteEmployee(int id);
}
