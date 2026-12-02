package com.mycompany.week14.f_act1;
import java.util.Scanner;

public class WEEK14F_Act1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InputHelper in = new InputHelper(sc);

        LabProgram[] programs = {
            new Program1(in),
            new Program2(in),
            new Program3(in),
            new Program4(in),
            new Program5(in),
            new Program6(in),
            new Program7(in),
            new Program8(in),
            new Program9(in),
            new Program10(in)
        };

        int choice;
        do {
            System.out.println("\n===== WEEK 14 ACTIVITY 1 : JAVA ARRAYS =====");
            for (int i = 0; i < programs.length; i++) {
                System.out.println((i + 1) + ". " + programs[i].getTitle());
            }
            System.out.println("0. Exit");
            choice = in.readInt("Select a program (0-10): ", 0, 10);
            if (choice != 0) {
                System.out.println("\n--- Program " + choice + ": " + programs[choice - 1].getTitle() + " ---");
                programs[choice - 1].run();
            }
        } while (choice != 0);

        System.out.println("Goodbye!");
        sc.close();
    }
}

class InputHelper {
    private final Scanner scanner;

    InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Reads a whole number in [min, max]; re-prompts until valid. */
    int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}

abstract class LabProgram {
    protected final InputHelper in;

    LabProgram(InputHelper in) {
        this.in = in;
    }

    public abstract String getTitle();

    public abstract void run();

    protected static String formatCentavos(long centavos) {
        long cents = centavos % 100;
        return (centavos / 100) + "." + (cents < 10 ? "0" : "") + cents;
    }
}
//PROGRAM 1
class Program1 extends LabProgram {
    private static final int PASSING_SCORE = 75;
    private int[] scores;

    Program1(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Exam Score Statistics";
    }

    public void run() {
        int n = in.readInt("Number of students (1-50): ", 1, 50);
        scores = new int[n];
        for (int i = 0; i < n; i++) {
            scores[i] = in.readInt("Score of student " + (i + 1) + " (0-100): ", 0, 100);
        }
        report();
    }

    private double average() {
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        return (double) sum / scores.length;
    }

    private int highest() {
        int max = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }

    private int lowest() {
        int min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        return min;
    }

    private int countPassing() {
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= PASSING_SCORE) {
                count++;
            }
        }
        return count;
    }

    private void report() {
        int high = highest();
        int passed = countPassing();
        System.out.println("\nAverage score : " + String.format("%.2f", average()));
        System.out.println("Highest score : " + high);
        System.out.println("Lowest score  : " + lowest());
        System.out.println("Passing (>= " + PASSING_SCORE + "): " + passed);
        System.out.println("Failing (< " + PASSING_SCORE + ") : " + (scores.length - passed));
        System.out.print("Student number(s) with the highest score: ");
        boolean first = true;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == high) {
                System.out.print((first ? "" : ", ") + (i + 1));
                first = false;
            }
        }
        System.out.println();
    }
}
//PROGRAM 2
class Program2 extends LabProgram {
    private final String[] names = {"Notebook", "Pen", "Folder", "USB"};
    private final int[] stock = new int[4];
    private final int[] reorder = {5, 10, 5, 2};
    private final int[] target = {20, 30, 20, 10};

    Program2(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Store Stock Reorder Report";
    }

    public void run() {
        for (int i = 0; i < names.length; i++) {
            stock[i] = in.readInt("Stock of " + names[i] + " (0-10000): ", 0, 10000);
        }
        int totalStock = 0;
        int totalOrder = 0;
        System.out.println();
        System.out.printf("%-10s %7s %8s %7s %-8s %s%n", "Product", "Stock", "Reorder", "Target", "Status", "Suggested order");
        for (int i = 0; i < names.length; i++) {
            boolean flagged = stock[i] <= reorder[i];
            int suggested = flagged ? target[i] - stock[i] : 0;
            totalStock += stock[i];
            totalOrder += suggested;
            System.out.printf("%-10s %7d %8d %7d %-8s %d%n", names[i], stock[i], reorder[i], target[i],
                    flagged ? "REORDER" : "OK", suggested);
        }
        System.out.println("\nTotal units in stock    : " + totalStock);
        System.out.println("Total suggested order   : " + totalOrder);
    }
}
//PROGRAM 3
class Program3 extends LabProgram {
    private static final int BRANCHES = 3;
    private static final int DAYS = 5;
    private final int[][] sales = new int[BRANCHES][DAYS];

    Program3(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Branch Sales Matrix";
    }

    public void run() {
        for (int b = 0; b < BRANCHES; b++) {
            for (int d = 0; d < DAYS; d++) {
                sales[b][d] = in.readInt("Sales for Branch " + (b + 1) + ", Day " + (d + 1) + " (PHP 0-1000000): ",
                        0, 1000000);
            }
        }

        int[] branchTotals = new int[BRANCHES];
        int[] dayTotals = new int[DAYS];
        int grandTotal = 0;
        for (int b = 0; b < BRANCHES; b++) {
            for (int d = 0; d < DAYS; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        System.out.println();
        for (int b = 0; b < BRANCHES; b++) {
            System.out.println("Branch " + (b + 1) + " total: PHP " + branchTotals[b]);
        }
        for (int d = 0; d < DAYS; d++) {
            System.out.println("Day " + (d + 1) + " total: PHP " + dayTotals[d]);
        }
        System.out.println("Grand total: PHP " + grandTotal);

        int max = branchTotals[0];
        for (int b = 1; b < BRANCHES; b++) {
            if (branchTotals[b] > max) {
                max = branchTotals[b];
            }
        }
        System.out.print("Highest branch total (PHP " + max + ") - Branch(es): ");
        boolean first = true;
        for (int b = 0; b < BRANCHES; b++) {
            if (branchTotals[b] == max) {
                System.out.print((first ? "" : ", ") + (b + 1));
                first = false;
            }
        }
        System.out.println();
    }
}
//PROGRAM 4
class Program4 extends LabProgram {
    private static final int ROWS = 4;
    private static final int COLS = 5;
    private final int[][] seats = new int[ROWS][COLS];

    Program4(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Classroom Seat Booking";
    }

    public void run() {
        int choice;
        do {
            displaySeats();
            System.out.println("\n1. Book  2. Cancel  3. Display  4. Exit");
            choice = in.readInt("Choose (1-4): ", 1, 4);
            if (choice == 1) {
                book();
            } else if (choice == 2) {
                cancel();
            }
            if (choice != 4) {
                System.out.println("Available seats: " + availableCount());
            }
        } while (choice != 4);
    }

    private void book() {
        int r = in.readInt("Row (1-4): ", 1, ROWS) - 1;
        int c = in.readInt("Column (1-5): ", 1, COLS) - 1;
        if (seats[r][c] == 1) {
            System.out.println("Seat already booked. Nothing changed.");
        } else {
            seats[r][c] = 1;
            System.out.println("Seat row " + (r + 1) + " column " + (c + 1) + " booked.");
        }
    }

    private void cancel() {
        int r = in.readInt("Row (1-4): ", 1, ROWS) - 1;
        int c = in.readInt("Column (1-5): ", 1, COLS) - 1;
        if (seats[r][c] == 0) {
            System.out.println("Seat is already empty. Nothing changed.");
        } else {
            seats[r][c] = 0;
            System.out.println("Booking for row " + (r + 1) + " column " + (c + 1) + " cancelled.");
        }
    }

    private int availableCount() {
        int count = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (seats[r][c] == 0) {
                    count++;
                }
            }
        }
        return count;
    }

    private void displaySeats() {
        System.out.println("\nSeat matrix (0 = available, 1 = booked)");
        System.out.print("      ");
        for (int c = 0; c < COLS; c++) {
            System.out.print("C" + (c + 1) + " ");
        }
        System.out.println();
        for (int r = 0; r < ROWS; r++) {
            System.out.print("Row " + (r + 1) + " ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + seats[r][c] + " ");
            }
            System.out.println();
        }
    }
}
//PROGRAM 5
class Program5 extends LabProgram {
    private static final int SENSORS = 3;
    private static final int PERIODS = 4;
    private static final int ALERT_ABOVE = 35;
    private final int[][] temperatures = new int[SENSORS][PERIODS];

    Program5(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Temperature Monitoring";
    }

    public void run() {
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                temperatures[s][p] = in.readInt("Sensor " + (s + 1) + ", Period " + (p + 1) + " (-20 to 60 C): ",
                        -20, 60);
            }
        }

        System.out.println();
        for (int s = 0; s < SENSORS; s++) {
            int sum = 0;
            for (int p = 0; p < PERIODS; p++) {
                sum += temperatures[s][p];
            }
            System.out.println("Sensor " + (s + 1) + " average: " + String.format("%.2f", (double) sum / PERIODS) + " C");
        }

        System.out.println("\nAlerts (reading > " + ALERT_ABOVE + " C):");
        boolean anyAlert = false;
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] > ALERT_ABOVE) {
                    System.out.println("  Sensor " + (s + 1) + ", Period " + (p + 1) + ": " + temperatures[s][p] + " C");
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) {
            System.out.println("  No alerts.");
        }

        int max = temperatures[0][0];
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] > max) {
                    max = temperatures[s][p];
                }
            }
        }
        System.out.println("\nMaximum temperature: " + max + " C at:");
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] == max) {
                    System.out.println("  Sensor " + (s + 1) + ", Period " + (p + 1));
                }
            }
        }
    }
}
//PROGRAM 6
class Program6 extends LabProgram {
    private final String[] names = {"USB", "Notebook", "Pen", "Folder"};
    private final int[] prices = {350, 200, 20, 15};
    private final int[] stock = {10, 10, 20, 20};
    private final int[] cart = new int[4];

    Program6(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Shopping Cart and Checkout";
    }

    public void run() {
        boolean saleOver = false;
        while (!saleOver) {
            System.out.println("\n1. Add item  2. Remove quantity  3. View cart  4. Pay  5. Cancel sale");
            int choice = in.readInt("Choose (1-5): ", 1, 5);
            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    saleOver = checkout();
                    break;
                default:
                    System.out.println("Sale cancelled. Stock unchanged.");
                    saleOver = true;
                    break;
            }
        }
    }

    private void listProducts() {
        System.out.println("Products:");
        for (int i = 0; i < names.length; i++) {
            System.out.println("  " + (i + 1) + ". " + names[i] + "  PHP " + prices[i] + "  (stock " + stock[i] + ")");
        }
    }

    private void addItem() {
        listProducts();
        int p = in.readInt("Product (1-4): ", 1, names.length) - 1;
        int qty = in.readInt("Quantity to add (1-10000): ", 1, 10000);
        if (cart[p] + qty > stock[p]) {
            System.out.println("Rejected: only " + (stock[p] - cart[p]) + " more " + names[p] + " available.");
        } else {
            cart[p] += qty;
            System.out.println("Added. Cart now has " + cart[p] + " x " + names[p] + ".");
        }
    }

    private void removeItem() {
        int p = in.readInt("Product to remove from (1-4): ", 1, names.length) - 1;
        int qty = in.readInt("Quantity to remove (1-10000): ", 1, 10000);
        if (qty > cart[p]) {
            System.out.println("Rejected: cart only has " + cart[p] + " x " + names[p] + ".");
        } else {
            cart[p] -= qty;
            System.out.println("Removed. Cart now has " + cart[p] + " x " + names[p] + ".");
        }
    }

    private int subtotalPesos() {
        int subtotal = 0;
        for (int i = 0; i < cart.length; i++) {
            subtotal += cart[i] * prices[i];
        }
        return subtotal;
    }

    private boolean cartIsEmpty() {
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                return false;
            }
        }
        return true;
    }

    private long discountCentavos(long subtotalCentavos) {
        if (subtotalCentavos < 100000L) {
            return 0;
        }
        return (subtotalCentavos * 10 + 50) / 100;
    }

    private void viewCart() {
        if (cartIsEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        printLines();
        long sub = subtotalPesos() * 100L;
        long disc = discountCentavos(sub);
        System.out.println("Subtotal : PHP " + formatCentavos(sub));
        System.out.println("Discount : PHP " + formatCentavos(disc));
        System.out.println("Total    : PHP " + formatCentavos(sub - disc));
    }

    private void printLines() {
        for (int i = 0; i < cart.length; i++) {
            if (cart[i] > 0) {
                System.out.println("  " + names[i] + " x " + cart[i] + " @ " + prices[i] + " = " + (cart[i] * prices[i]));
            }
        }
    }

    private boolean checkout() {
        if (cartIsEmpty()) {
            System.out.println("Cannot check out: cart is empty.");
            return false;
        }
        long sub = subtotalPesos() * 100L;
        long disc = discountCentavos(sub);
        long total = sub - disc;
        System.out.println("Amount due: PHP " + formatCentavos(total));
        long cash = in.readInt("Cash payment in whole pesos: ", 0, 10000000) * 100L;
        if (cash < total) {
            System.out.println("Insufficient payment. Cart and stock unchanged.");
            return false;
        }

        for (int i = 0; i < cart.length; i++) {
            stock[i] -= cart[i];
        }
        System.out.println("\n========== RECEIPT ==========");
        printLines();
        System.out.println("Subtotal : PHP " + formatCentavos(sub));
        System.out.println("Discount : PHP " + formatCentavos(disc));
        System.out.println("Total    : PHP " + formatCentavos(total));
        System.out.println("Cash     : PHP " + formatCentavos(cash));
        System.out.println("Change   : PHP " + formatCentavos(cash - total));
        System.out.println("=============================");
        for (int i = 0; i < cart.length; i++) {
            cart[i] = 0;
        }
        return true;
    }
}
