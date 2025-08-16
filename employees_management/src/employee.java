package employees_manager;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author thuan
 */
public class employee {
    private int id;
    private String name;  
    private int hourly_pay;
    private int age;

    public employee(int id, String name, int hourly_pay, int age){
        this.id = id;
        this.name = name;
        this.hourly_pay = hourly_pay;
        this.age=age;
    }

    // Getter cho id
    public int getId() {
        return id;
    }

    // Setter cho id
    public void setId(int id) {
        this.id = id;
    }

    // Getter cho name
    public String getName() {
        return name;
    }

    // Setter cho name
    public void setName(String name) {
        this.name = name;
    }

    // Getter cho hourly_pay
    public int getHourly_pay() {
        return hourly_pay;
    }

    // Setter cho hourly_pay
    public void setHourly_pay(int hourly_pay) {
        this.hourly_pay = hourly_pay;
    }

    // Getter cho age
    public int getAge() {
        return age;
    }
    // Setter cho age
    public void setAge(int age) {
        this.age = age;
    }
}

