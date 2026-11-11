package com.mycompany.finals_activity1;
import java.util.Scanner;
public class Finals_activity1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Required 1D array to store 1 to 50 scores
        int[] scores = new int[50];
        int numStudents = 0;

        // 1. Input and validate the number of students (1 to 50)
        while (true) {
            System.out.print("Students: ");
            numStudents = scanner.nextInt();
            if (numStudents >= 1 && numStudents <= 50) {
                break;
            }
            System.out.println("Invalid number of students. Please enter a value between 1 and 50.");
        }

        // 1. Input and validate each score (0 to 100)
        for (int i = 0; i < numStudents; i++) {
            while (true) {
                System.out.print("Score " + (i + 1) + ": ");
                int inputScore = scanner.nextInt();
                if (inputScore >= 0 && inputScore <= 100) {
                    scores[i] = inputScore;
                    break;
                }
                System.out.println("Invalid score. Please enter a value between 0 and 100.");
            }
        }

        // Initialize variables for calculations using the first student's score
        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;
        int failCount = 0;

        // 2 & 3. Loop through the array to compute sum, highest, lowest, passes, and fails
        for (int i = 0; i < numStudents; i++) {
            int currentScore = scores[i];
            sum += currentScore;

            if (currentScore > highest) {
                highest = currentScore;
            }
            if (currentScore < lowest) {
                lowest = currentScore;
            }

            if (currentScore >= 75) {
                passCount++;
            } else {
                failCount++;
            }
        }

        double average = (double) sum / numStudents;

        // Display summary results
        System.out.printf("Average Score: %.2f%n", average);
        System.out.print("Highest Score: " + highest);
        System.out.println(" Lowest Score: " + lowest);
        System.out.print("Passed: " + passCount);
        System.out.println(" Failed: " + failCount);

        // 4. Display student numbers of everyone tied for the highest score
        System.out.print("Top student numbers: ");
        for (int i = 0; i < numStudents; i++) {
            if (scores[i] == highest) {
                // Add 1 to index 'i' to display 1-based student numbers
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println();
        System.out.println();
        
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        int totalInStock = 0;
        int totalSuggestedOrder = 0;

        // 2. Input and validate stock quantity (0 to 10000) for every product
        for (int i = 0; i < 4; i++) {
            int qty = -1;
            while (qty < 0 || qty > 10000) {
                System.out.print(names[i] + " stock: ");
                if (scanner.hasNextInt()) {
                    qty = scanner.nextInt();
                    if (qty < 0 || qty > 10000) {
                        System.out.println("Invalid input. Stock must be between 0 and 10000.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a whole number.");
                    scanner.next(); // Clear invalid token
                }
            }
            stock[i] = qty;
            totalInStock += stock[i];
        }

        // 3 & 4. Evaluate stock against reorder levels and display report
        System.out.println("\n--- Inventory Report ---");
        for (int i = 0; i < 4; i++) {
            if (stock[i] <= reorder[i]) {
                int suggestedOrder = target[i] - stock[i];
                totalSuggestedOrder += suggestedOrder;
                System.out.println(names[i] 
                    + "Stock: " + stock[i] 
                    + "order: " + suggestedOrder);
            } else {
                System.out.println("[OK]      " + names[i] 
                    + " | Current Stock: " + stock[i]);
            }
        }

        // Display final totals
        System.out.println("\n--- Totals ---");
        System.out.println("Total Stock: " + totalInStock);
        System.out.println("Total Suggested Order: " + totalSuggestedOrder);
        
        System.out.println();
        System.out.println();
        
        final int BRANCHES = 3;
        final int DAYS = 5;
        final int MAX_SALES = 1000000;

        int[][] sales = new int[BRANCHES][DAYS];
        int[] branchTotals = new int[BRANCHES];
        int[] dayTotals = new int[DAYS];
        int grandTotal = 0;

        // Task 1: Input nonnegative sales up to PHP 1,000,000 per cell using nested loops
        for (int i = 0; i < BRANCHES; i++) {
            for (int j = 0; j < DAYS; j++) {
                while (true) {
                    System.out.print("Branch " + (i + 1) +  " Day " + (j + 1) + ": ");
                    if (scanner.hasNextInt()) {
                        int input = scanner.nextInt();
                        if (input >= 0 && input <= MAX_SALES) {
                            sales[i][j] = input;
                            break;
                        } else {
                            System.out.println("  Invalid input. Enter a value between 0 and " + MAX_SALES + ".");
                        }
                    } else {
                        System.out.println("  Invalid input. Please enter a whole number.");
                        scanner.next(); // Clear invalid non-integer token
                    }
                }
            }
        }

        // Task 2: Calculate total sales per branch, per day, and for the entire business
        for (int i = 0; i < BRANCHES; i++) {
            for (int j = 0; j < DAYS; j++) {
                branchTotals[i] += sales[i][j];
                dayTotals[j] += sales[i][j];
                grandTotal += sales[i][j];
            }
        }

        // Display Branch Totals (Task 4: Preserves original row order)
        for (int i = 0; i < BRANCHES; i++) {
            System.out.println("Branch " + (i + 1) + ": PHP " + branchTotals[i]);
        }

        // Display Day Totals
        for (int j = 0; j < DAYS; j++) {
            System.out.println("Day " + (j + 1) + ": PHP " + dayTotals[j]);
        }

        // Display Grand Total
        System.out.println("\nGrand Total: PHP " + grandTotal);

        // Task 3: Find the highest branch total and display all tied branches
        int highestBranchTotal = branchTotals[0];
        for (int i = 1; i < BRANCHES; i++) {
            if (branchTotals[i] > highestBranchTotal) {
                highestBranchTotal = branchTotals[i];
            }
        }

        System.out.print("Top branch: ");
        boolean firstPrinted = true;
        for (int i = 0; i < BRANCHES; i++) {
            if (branchTotals[i] == highestBranchTotal) {
                if (!firstPrinted) {
                    System.out.print(", ");
                }
                System.out.print("Branch " + (i + 1));
                firstPrinted = false;
            }
        }
        System.out.println();
        System.out.println();
       
        scanner.close();
    }
}
