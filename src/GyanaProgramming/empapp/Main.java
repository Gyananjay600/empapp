package GyanaProgramming.empapp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String name;
        int id;
        double salary;
        int age;

        EmployeeDaoIntrf dao = new EmployeeDaoImpl();
        Scanner sc = new Scanner(System.in);

        System.out.println("        Welcome To Employee Management Application");
        System.out.println("===========================================================");

        boolean running = true;

        while (running) {

            System.out.println("\n1. Add Employee");
            System.out.println("2. Show All Employee");
            System.out.println("3. Show Employee Based on ID");
            System.out.println("4. Update the Employee");
            System.out.println("5. Delete the Employee");
            System.out.println("6. Exit");

            System.out.print("Enter choice : ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    Employee emp = new Employee();

                    System.out.print("Enter ID : ");
                    id = sc.nextInt();

                    System.out.print("Enter name : ");
                    name = sc.next();

                    System.out.print("Enter salary : ");
                    salary = sc.nextDouble();

                    System.out.print("Enter age : ");
                    age = sc.nextInt();

                    emp.setId(id);
                    emp.setName(name);
                    emp.setSalary(salary);
                    emp.setAge(age);

                    dao.createEmployee(emp);
                    break;

                case 2:
                    dao.showAllEmployee();
                    break;

                case 3:
                    System.out.print("Enter id to show the details : ");
                    int empid = sc.nextInt();
                    dao.showEmployeeBasedOnID(empid);
                    break;

                case 4:
                    System.out.print("Enter id to update the details : ");
                    int employeeid = sc.nextInt();

                    System.out.println("1. Name");
                    System.out.println("2. Salary");
                    System.out.println("3. Age");

                    int updateChoice = sc.nextInt();

                    switch (updateChoice) {
                        case 1:
                            System.out.print("Enter new name : ");
                            name = sc.next();
                            dao.updateEmployeeName(employeeid, name);
                            break;

                        case 2:
                            System.out.print("Enter new salary : ");
                            salary = sc.nextDouble();
                            dao.updateEmployeeSalary(employeeid, salary);
                            break;

                        case 3:
                            System.out.print("Enter new age : ");
                            age = sc.nextInt();
                            dao.updateEmployeeAge(employeeid, age);
                            break;

                        default:
                            System.out.println("Invalid update choice!");
                    }
                    break;

                case 5:
                    System.out.print("Enter the ID to delete : ");
                    id = sc.nextInt();
                    dao.deleteEmployee(id);
                    break;

                case 6:
                    System.out.println("Application Closed Successfully !!!");
                    running = false;
                    break;

                default:
                    System.out.println("Enter valid choice!");
            }

            if (running) {
                System.out.println("\nDo you want to continue?");
                System.out.println("1. Yes");
                System.out.println("2. No");

                int choice = sc.nextInt();
                if (choice == 2) {
                    running = false;
                    System.out.println("Thank you for using our application.");
                }
            }
        }

        sc.close();
    }
}
