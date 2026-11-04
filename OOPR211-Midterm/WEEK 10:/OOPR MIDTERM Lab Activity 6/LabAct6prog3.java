package com.mycompany.labact6prog3;

import java.util.Scanner;

class Professor {
    protected String name;
    protected double salary;

    public Professor(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

class Dean extends Professor {
    protected String department;

    public Dean(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    // Name, department and salary of the Dean
    protected String info() {
        return "Name: " + name + "\n"
             + "Department: " + department + "\n"
             + "Salary: " + (int) salary;
    }

    @Override
    public String toString() {
        return "Status\nRank: Dean\n" + info();
    }
}

class Executive extends Dean {
    public Executive(String name, double salary, String department) {
        super(name, salary, department);
    }

    // "Executive" followed by the information stored in the Dean superclass
    @Override
    public String toString() {
        return "Status\nRank: Executive\n" + info();
    }
}

public class Labact6prog3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- DEAN INPUT ---
        System.out.println("=== Enter Details for Dean ===");
        System.out.print("Name: ");
        String deanName = scanner.nextLine();
        
        System.out.print("Department: ");
        String deanDept = scanner.nextLine();
        
        System.out.print("Salary: ");
        double deanSalary = scanner.nextDouble();
        scanner.nextLine(); // Clear the buffer newline character

        Dean dean = new Dean(deanName, deanSalary, deanDept);

        System.out.println(); // Print a spacer line

        // --- EXECUTIVE INPUT ---
        System.out.println("=== Enter Details for Executive ===");
        System.out.print("Name: ");
        String execName = scanner.nextLine();
        
        System.out.print("Department: ");
        String execDept = scanner.nextLine();
        
        System.out.print("Salary: ");
        double execSalary = scanner.nextDouble();

        Executive executive = new Executive(execName, execSalary, execDept);

        // --- OUTPUT ---
        System.out.println("\n" + "=".repeat(20) + " OUTPUT " + "=".repeat(20));
        System.out.println(dean);
        System.out.println("-".repeat(50));
        System.out.println(executive);

        scanner.close();
    }
}
