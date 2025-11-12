/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Nitro V
 */
public class OOPBasicsMain {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // -----------------------
        // Activity 1
        // -----------------------
        System.out.println("=== ACTIVITY 1: Student Class ===");
        Student s1 = new Student("John", 20, 89.5);
        Student s2 = new Student("Maria", 21, 92.0);
        s1.displayInfo();
        s2.displayInfo();

        // -----------------------
        // Activity 2
        // -----------------------
        System.out.println("\n=== ACTIVITY 2: Encapsulation ===");
        StudentEncapsulated s3 = new StudentEncapsulated("Alex", 19, 85.0);
        s3.displayInfo();
        s3.setGrade(90.5);
        System.out.println("Updated grade for " + s3.getName() + ": " + s3.getGrade());

        // -----------------------
        // Activity 3
        // -----------------------
        System.out.println("\n=== ACTIVITY 3: Vehicle Class ===");
        Vehicle car = new Vehicle("Toyota", "Vios", 60.0);
        Vehicle motorcycle = new Vehicle("Honda", "Click", 40.0);
        car.displayStatus();
        car.accelerate(20);
        car.displayStatus();
        motorcycle.displayStatus();
        motorcycle.accelerate(15);
        motorcycle.displayStatus();

        // -----------------------
        // Activity 4
        // -----------------------
        System.out.println("\n=== ACTIVITY 4: Bank Account Simulation ===");
        BankAccount acc = new BankAccount("John Doe", 1000.0);
        acc.displayBalance();
        acc.deposit(500.0);
        acc.withdraw(200.0);
        acc.displayBalance();

        // -----------------------
        // Activity 5
        // -----------------------
        System.out.println("\n=== ACTIVITY 5: Circle Geometry ===");
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(7.5);
        c1.displayDetails();
        c2.displayDetails();

        input.close();
    }
}

    
