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
//PROGRAM 7
class Program7 extends LabProgram {
    private static final int WAREHOUSES = 3;
    private static final int PRODUCTS = 4;
    private static final int CAPACITY = 1000;
    private static final int MAX_HISTORY = 50;

    private final int[][] stock = {
        {20, 30, 40, 50},
        {15, 25, 35, 45},
        {10, 20, 30, 40}
    };
    private final int[][] history = new int[MAX_HISTORY][4]; 
    private int historyCount = 0;

    Program7(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Warehouse Stock Transfers";
    }

    public void run() {
        displayStock();
        int choice;
        do {
            System.out.println("\n1. Transfer  2. Display stock  3. Show history  4. Exit");
            choice = in.readInt("Choose (1-4): ", 1, 4);
            if (choice == 1) {
                transfer();
            } else if (choice == 2) {
                displayStock();
            } else if (choice == 3) {
                showHistory();
            }
        } while (choice != 4);
    }

    private int grandTotal() {
        int total = 0;
        for (int w = 0; w < WAREHOUSES; w++) {
            for (int p = 0; p < PRODUCTS; p++) {
                total += stock[w][p];
            }
        }
        return total;
    }

    private void displayStock() {
        System.out.println("\nStock (rows = warehouses, columns = products)");
        System.out.printf("%-12s %6s %6s %6s %6s%n", "", "P1", "P2", "P3", "P4");
        int[] productTotals = new int[PRODUCTS];
        for (int w = 0; w < WAREHOUSES; w++) {
            System.out.printf("%-12s", "Warehouse " + (w + 1));
            for (int p = 0; p < PRODUCTS; p++) {
                System.out.printf(" %6d", stock[w][p]);
                productTotals[p] += stock[w][p];
            }
            System.out.println();
        }
        System.out.printf("%-12s", "Total");
        for (int p = 0; p < PRODUCTS; p++) {
            System.out.printf(" %6d", productTotals[p]);
        }
        System.out.println("\nOverall stock: " + grandTotal());
    }

    private void transfer() {
        int src = in.readInt("Source warehouse (1-3): ", 1, WAREHOUSES) - 1;
        int dst = in.readInt("Destination warehouse (1-3): ", 1, WAREHOUSES) - 1;
        int prod = in.readInt("Product (1-4): ", 1, PRODUCTS) - 1;
        int qty = in.readInt("Quantity (1-" + CAPACITY + "): ", 1, CAPACITY);

        if (src == dst) {
            System.out.println("Rejected: source and destination must be different. Nothing changed.");
            return;
        }
        if (qty > stock[src][prod]) {
            System.out.println("Rejected: source only has " + stock[src][prod] + ". Nothing changed.");
            return;
        }
        if (stock[dst][prod] + qty > CAPACITY) {
            System.out.println("Rejected: destination would exceed capacity " + CAPACITY + ". Nothing changed.");
            return;
        }
        if (historyCount >= MAX_HISTORY) {
            System.out.println("Rejected: history is full (" + MAX_HISTORY + "). Nothing changed.");
            return;
        }

        int before = grandTotal();
        stock[src][prod] -= qty;
        stock[dst][prod] += qty;
        history[historyCount][0] = src + 1;
        history[historyCount][1] = dst + 1;
        history[historyCount][2] = prod + 1;
        history[historyCount][3] = qty;
        historyCount++;

        System.out.println("Transfer recorded. Warehouse " + (src + 1) + " product " + (prod + 1) + " = "
                + stock[src][prod] + ", Warehouse " + (dst + 1) + " product " + (prod + 1) + " = " + stock[dst][prod]);
        System.out.println("Total stock check: before " + before + ", after " + grandTotal()
                + (before == grandTotal() ? " -> UNCHANGED (OK)" : " -> MISMATCH!"));
    }

    private void showHistory() {
        if (historyCount == 0) {
            System.out.println("No transfers recorded.");
            return;
        }
        System.out.println("\nTransfer history (" + historyCount + "/" + MAX_HISTORY + ")");
        for (int i = 0; i < historyCount; i++) {
            System.out.println((i + 1) + ". From W" + history[i][0] + " to W" + history[i][1]
                    + ", product " + history[i][2] + ", quantity " + history[i][3]);
        }
    }
}
//PROGRAM 8
class Program8 extends LabProgram {
    private static final int SUBJECTS = 4;

    Program8(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Student Performance Analyzer";
    }

    public void run() {
        int n = in.readInt("Number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][SUBJECTS];
        for (int s = 0; s < n; s++) {
            for (int j = 0; j < SUBJECTS; j++) {
                marks[s][j] = in.readInt("Student " + (s + 1) + ", Subject " + (j + 1) + " (0-100): ", 0, 100);
            }
        }

        int[] totals = new int[n];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        for (int s = 0; s < n; s++) {
            boolean allAboveMin = true;
            for (int j = 0; j < SUBJECTS; j++) {
                totals[s] += marks[s][j];
                if (marks[s][j] < 60) {
                    allAboveMin = false;
                }
            }
            average[s] = (double) totals[s] / SUBJECTS;
            qualified[s] = totals[s] >= 75 * SUBJECTS && allAboveMin; // average >= 75 using exact integers
        }

        System.out.println("\nStudent results (original order)");
        for (int s = 0; s < n; s++) {
            System.out.println("Student " + (s + 1) + ": average " + String.format("%.2f", average[s])
                    + " -> " + (qualified[s] ? "Qualified" : "Not Qualified"));
        }

        int[] subjectTotals = new int[SUBJECTS];
        for (int s = 0; s < n; s++) {
            for (int j = 0; j < SUBJECTS; j++) {
                subjectTotals[j] += marks[s][j];
            }
        }
        System.out.println("\nSubject averages");
        int lowestTotal = subjectTotals[0];
        for (int j = 0; j < SUBJECTS; j++) {
            System.out.println("Subject " + (j + 1) + ": " + String.format("%.2f", (double) subjectTotals[j] / n));
            if (subjectTotals[j] < lowestTotal) {
                lowestTotal = subjectTotals[j];
            }
        }
        System.out.print("Subject(s) with the lowest average (need support): ");
        boolean first = true;
        for (int j = 0; j < SUBJECTS; j++) {
            if (subjectTotals[j] == lowestTotal) {
                System.out.print((first ? "" : ", ") + (j + 1));
                first = false;
            }
        }
        System.out.println();

        int[] order = new int[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        for (int pass = 0; pass < n - 1; pass++) {
            for (int i = 0; i < n - 1 - pass; i++) {
                if (totals[order[i]] < totals[order[i + 1]]) {
                    int temp = order[i];
                    order[i] = order[i + 1];
                    order[i + 1] = temp;
                }
            }
        }

        int[] rank = new int[n]; 
        for (int i = 0; i < n; i++) {
            if (i > 0 && totals[order[i]] == totals[order[i - 1]]) {
                rank[i] = rank[i - 1];
            } else {
                rank[i] = i + 1;
            }
        }

        System.out.println("\nRanking (highest average first)");
        for (int i = 0; i < n; i++) {
            int s = order[i];
            System.out.println("Rank " + rank[i] + ": Student " + (s + 1) + " (average "
                    + String.format("%.2f", average[s]) + ")");
        }
    }
}
//PROGRAM 9
class Program9 extends LabProgram {
    private static final int ROWS = 5;
    private static final int COLS = 8;
    private final int[][] seats = new int[ROWS][COLS];
    private int nextId = 1;

    Program9(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Consecutive Theater Reservations";
    }

    public void run() {
        int choice;
        do {
            System.out.println("\n1. Book group  2. Cancel by ID  3. Display  4. Exit");
            choice = in.readInt("Choose (1-4): ", 1, 4);
            if (choice == 1) {
                bookGroup();
            } else if (choice == 2) {
                cancelBooking();
            } else if (choice == 3) {
                display();
            }
        } while (choice != 4);
    }

    private void bookGroup() {
        int size = in.readInt("Group size (1-8): ", 1, COLS);
        for (int r = 0; r < ROWS; r++) {
            for (int start = 0; start + size <= COLS; start++) {
                boolean free = true;
                for (int k = 0; k < size; k++) {
                    if (seats[r][start + k] != 0) {
                        free = false;
                        break;
                    }
                }
                if (free) {
                    for (int k = 0; k < size; k++) {
                        seats[r][start + k] = nextId;
                    }
                    System.out.println("Booking ID " + nextId + ": row " + (r + 1) + ", seats "
                            + (start + 1) + " to " + (start + size) + ".");
                    nextId++;
                    System.out.println("Available seats: " + availableCount());
                    return;
                }
            }
        }
        System.out.println("No row has " + size + " consecutive free seats. Nothing changed.");
        System.out.println("Available seats: " + availableCount());
    }

    private void cancelBooking() {
        int id = in.readInt("Booking ID to cancel (1-" + Integer.MAX_VALUE + "): ", 1, Integer.MAX_VALUE);
        if (id >= nextId) {
            System.out.println("Unknown booking ID. Nothing changed.");
            return;
        }
        int freed = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (seats[r][c] == id) {
                    seats[r][c] = 0;
                    freed++;
                }
            }
        }
        if (freed == 0) {
            System.out.println("Booking ID " + id + " was already cancelled. Nothing changed.");
        } else {
            System.out.println("Booking ID " + id + " cancelled; " + freed + " seat(s) freed.");
        }
        System.out.println("Available seats: " + availableCount());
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

    private void display() {
        System.out.println("\nSeat map (0 = available, number = booking ID)");
        System.out.print("       ");
        for (int c = 0; c < COLS; c++) {
            System.out.printf("%4d", c + 1);
        }
        System.out.println();
        for (int r = 0; r < ROWS; r++) {
            System.out.print("Row " + (r + 1) + "  ");
            for (int c = 0; c < COLS; c++) {
                System.out.printf("%4d", seats[r][c]);
            }
            System.out.println();
        }
        System.out.println("Available seats: " + availableCount());
    }
}
//PROGRAM 10
class Program10 extends LabProgram {
    private static final int PRODUCTS = 3;
    private static final int DAYS = 7;

    private final int[][] received = new int[PRODUCTS][DAYS];
    private final int[][] demand = new int[PRODUCTS][DAYS];
    private final int[][] sold = new int[PRODUCTS][DAYS];
    private final int[][] closing = new int[PRODUCTS][DAYS];
    private final int[] stock = {10, 15, 20};
    private final int[] reorder = {5, 5, 5};
    private final int[] price = {100, 50, 25};

    Program10(InputHelper in) {
        super(in);
    }

    public String getTitle() {
        return "Weekly Inventory and Lost Sales";
    }

    public void run() {
        int[] opening = new int[PRODUCTS];
        for (int p = 0; p < PRODUCTS; p++) {
            opening[p] = stock[p];
        }

        for (int d = 0; d < DAYS; d++) {
            System.out.println("\n--- Day " + (d + 1) + " ---");
            for (int p = 0; p < PRODUCTS; p++) {
                received[p][d] = in.readInt("Product " + (p + 1) + " delivery (0-1000): ", 0, 1000);
                demand[p][d] = in.readInt("Product " + (p + 1) + " demand (0-1000): ", 0, 1000);

                int available = stock[p] + received[p][d]; 
                sold[p][d] = demand[p][d] < available ? demand[p][d] : available;
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];                  
            }
        }

        report(opening);
    }

    private void report(int[] opening) {
        System.out.println("\n========== WEEKLY REPORT ==========");
        System.out.printf("%-9s %6s %6s %9s%n", "Product", "Sold", "Lost", "Revenue");
        int[] dayRevenue = new int[DAYS];
        for (int p = 0; p < PRODUCTS; p++) {
            int unitsSold = 0;
            int lost = 0;
            for (int d = 0; d < DAYS; d++) {
                unitsSold += sold[p][d];
                lost += demand[p][d] - sold[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            System.out.printf("%-9s %6d %6d %9d%n", "Product " + (p + 1), unitsSold, lost, unitsSold * price[p]);
        }

        System.out.println("\nRevenue per day (PHP)");
        int maxRevenue = dayRevenue[0];
        for (int d = 0; d < DAYS; d++) {
            System.out.println("Day " + (d + 1) + ": " + dayRevenue[d]);
            if (dayRevenue[d] > maxRevenue) {
                maxRevenue = dayRevenue[d];
            }
        }
        System.out.print("Highest revenue day(s) (PHP " + maxRevenue + "): ");
        boolean first = true;
        for (int d = 0; d < DAYS; d++) {
            if (dayRevenue[d] == maxRevenue) {
                System.out.print((first ? "" : ", ") + (d + 1));
                first = false;
            }
        }
        System.out.println();

        System.out.println("\nFinal stock and low-stock alerts (alert when stock <= reorder level)");
        for (int p = 0; p < PRODUCTS; p++) {
            System.out.println("Product " + (p + 1) + ": " + closing[p][DAYS - 1]
                    + (closing[p][DAYS - 1] <= reorder[p] ? "  ** LOW STOCK **" : ""));
        }

        System.out.println("\nVerification: opening + deliveries - sales = closing");
        for (int p = 0; p < PRODUCTS; p++) {
            int deliveries = 0;
            int unitsSold = 0;
            for (int d = 0; d < DAYS; d++) {
                deliveries += received[p][d];
                unitsSold += sold[p][d];
            }
            int expected = opening[p] + deliveries - unitsSold;
            boolean ok = expected == closing[p][DAYS - 1];
            System.out.println("Product " + (p + 1) + ": " + opening[p] + " + " + deliveries + " - " + unitsSold
                    + " = " + expected + " -> " + (ok ? "PASS" : "FAIL"));
        }
    }
}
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
