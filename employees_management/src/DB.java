package employees_manager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author thuan
 */
public class DB {
    private Connection conn;
    DB(){
        this.conn=(new DBConnection()).getconn();
    }
    public void addEmployee(employee e){
        String insertSQL = "INSERT INTO employees(employee_id, employee_name, hourly_pay, age) values (?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(insertSQL)){
            ps.setInt(1, e.getId());
            ps.setString(2, e.getName());
            ps.setInt(3, e.getHourly_pay());
            ps.setInt(4, e.getAge());
            ps.executeUpdate();
        }
        catch (Exception ex){
            System.out.println("Error: " + ex.getMessage());
        }
    }
    public void deleteEmployee(employee e) {
        String deleteSQL = "DELETE FROM employees WHERE employee_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(deleteSQL)){
            ps.setInt(1, e.getId());
            ps.executeUpdate();
        }
        catch (Exception ex){
            System.out.println("Error: " + ex.getMessage());
        }
    }
    public ResultSet setEmployee(){
        String selectSQL="SELECT * FROM employees";
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(selectSQL);
        }
        catch (Exception ex){
            System.out.println("Error: " + ex.getMessage());
            return null;
        }
    }
    public void editEmployee(employee e){
        String editEmployee="UPDATE employees SET employee_name = ?, hourly_pay = ?, age = ? WHERE employee_id=?";
        try(PreparedStatement ps = conn.prepareStatement(editEmployee)){
            ps.setString(1,e.getName());
            ps.setInt(2,e.getHourly_pay());
            ps.setInt(3,e.getAge());
            ps.setInt(4,e.getId());
            ps.executeUpdate();
        }
        catch(Exception ex){
            System.out.println("Error: " + ex.getMessage());
        }
    }
    public ResultSet searchEmployee(String name) throws SQLException {
        String SearchSQL = "SELECT * FROM employees WHERE employee_name LIKE ?";
        PreparedStatement ps = conn.prepareStatement(SearchSQL);
        ps.setString(1, "%" +name + "%");
        return ps.executeQuery();
    }
}
