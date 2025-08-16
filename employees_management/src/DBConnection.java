package employees_manager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author thuan
 */
import java.sql.*;
public class DBConnection {
    private Connection conn;
    DBConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb",
                "root",
                "yourPassword"
            );
//            System.out.println(" Kết nối thành công!");
            this.conn=conn;
        }
        catch (ClassNotFoundException ex){
            System.out.println(" cannot find JDBC Driver.");
        }
        catch (SQLException ex){
            System.out.println(" connection failed");
        }
    }
    public Connection getconn(){
        return conn;
    }
}
