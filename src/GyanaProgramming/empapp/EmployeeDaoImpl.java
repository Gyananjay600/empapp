package GyanaProgramming.empapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeDaoImpl implements EmployeeDaoIntrf {
    Connection con;

    @Override
    public void createEmployee(Employee emp) {
        con = DBConnection.craeteDBConnection();
        String query = "insert into employee values(?,?,?,?)";
        //to pass all the details in the query we need to create the statement
        try {
            // how to get prepared statement - by using connection
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setInt(1,emp.getId());
            pstm.setString(2,emp.getName());
            pstm.setDouble(3,emp.getSalary());
            pstm.setInt(4,emp.getAge());
            int count = pstm.executeUpdate();
            if(count!=0) System.out.println("Employee inserted successfully !!!");
        }catch (Exception ex){
            ex.printStackTrace();
        }

    }

    @Override
    public void showAllEmployee() {

        con = DBConnection.craeteDBConnection();
        String query = "SELECT * FROM employee";

        System.out.println("\n              Employee Details");
        System.out.println("====================================================");

        //Header
        System.out.printf("%-10s %-20s %-15s %-10s%n",
                "ID", "Name", "Salary", "Age");
        System.out.println("----------------------------------------------------");

        try {
            Statement stmt = con.createStatement();
            ResultSet result = stmt.executeQuery(query);

            while (result.next()) {
                System.out.printf("%-10d %-20s %-15.2f %-10d%n",
                        result.getInt("id"),
                        result.getString("name"),
                        result.getDouble("salary"),
                        result.getInt("age"));
            }

            System.out.println("====================================================");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    @Override
    public void showEmployeeBasedOnID(int id) {
        con = DBConnection.craeteDBConnection();
        String query = "select * from employee where id =" + id;
        try {
            Statement stmt = con.createStatement();
            ResultSet result = stmt.executeQuery(query);
            while (result.next()){
                System.out.format("%s\t%s\t%s\t%s\n","ID\t","Name","Salary\t","Age");
                System.out.println("---------------------------------------");
                System.out.format("%d\t%s\t%.2f\t%d\n",
                        result.getInt(1),
                        result.getString(2),
                        result.getDouble(3),
                        result.getInt(4));
                System.out.println();
            }
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void updateEmployeeName(int id, String name) {
        con = DBConnection.craeteDBConnection();
        String query = "update employee set name = ? where id = ?";
        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setString(1,name);
            pstm.setInt(2,id);
            int count = pstm.executeUpdate();
            if(count!=0) System.out.println("Employee Name updated successfully !!");
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
    @Override
    public void updateEmployeeSalary(int id, double salary) {
        con = DBConnection.craeteDBConnection();
        String query = "update employee set salary = ? where id = ?";
        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setDouble(1,salary);
            pstm.setInt(2,id);
            int count = pstm.executeUpdate();
            if(count!=0) System.out.println("Employee salary updated successfully !!");
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void updateEmployeeAge(int id, int age) {
        con = DBConnection.craeteDBConnection();
        String query = "update employee set age = ? where id = ?";
        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setInt(1,age);
            pstm.setInt(2,id);
            int count = pstm.executeUpdate();
            if(count!=0) System.out.println("Employee Name updated successfully !!");
        }catch (Exception ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void deleteEmployee(int id) {
        con = DBConnection.craeteDBConnection();
        String query = "delete from employee where id=?";
        try {
            PreparedStatement pstm = con.prepareStatement(query);
           pstm.setInt(1,id);
          int count =  pstm.executeUpdate();
          if (count != 0) System.out.println("Employee deleted successfully !!!");

        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
