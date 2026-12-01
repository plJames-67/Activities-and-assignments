import java.util.ArrayList;

class OOPActivities {
    public static void main(String[] args) {
        System.out.println("--- Program 1 ---");
        AnimalDemo.main(args);
        System.out.println("\n--- Program 2 ---");
        ShapeDemo.main(args);
        System.out.println("\n--- Program 3 ---");
        EmployeeDemo.main(args);
        System.out.println("\n--- Program 4 ---");
        DeliveryDemo.main(args);
        System.out.println("\n--- Program 5 ---");
        StudentDemo.main(args);
        System.out.println("\n--- Program 6 ---");
        RentalDemo.main(args);
        System.out.println("\n--- Program 7 ---");
        BankDemo.main(args);
        System.out.println("\n--- Program 8 ---");
        LibraryDemo.main(args);
        System.out.println("\n--- Program 9 ---");
        CheckoutDemo.main(args);
        System.out.println("\n--- Program 10 ---");
        UtilityBillingDemo.main(args);
    }
}

// =====================================================================
// PROGRAM 1: Animal Sound Simulator
// =====================================================================
abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Bark";
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow";
    }
}

class AnimalDemo {
    public static void main(String[] args) {
        Animal dog = new Dog("Bruno");
        Animal cat = new Cat("Luna");

        System.out.println(dog.getName() + ": " + dog.makeSound());
        System.out.println(cat.getName() + ": " + cat.makeSound());
    }
}

// =====================================================================
// PROGRAM 2: Area Calculator
// =====================================================================
abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        if (length <= 0 || width <= 0) {
            throw new IllegalArgumentException("Length and width must be positive.");
        }
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive.");
        }
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 4);
        Shape circle = new Circle(3);

        System.out.printf("%s (5 \u00d7 4): %.2f%n",
                rectangle.getName(), rectangle.calculateArea());
        System.out.printf("%s (radius 3): %.2f%n",
                circle.getName(), circle.calculateArea());
    }
}

// =====================================================================
// PROGRAM 3: Employee Pay Calculator
// =====================================================================
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getPayDetails() {
        return "";
    }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        if (fixedPay < 0) {
            throw new IllegalArgumentException("Pay cannot be negative.");
        }
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() {
        return fixedPay;
    }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name,
                          double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        if (hoursWorked < 0 || hourlyRate < 0) {
            throw new IllegalArgumentException("Hours and rate cannot be negative.");
        }
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getPayDetails() {
        return String.format(" (%.0f hours at PHP %.0f per hour)",
                hoursWorked, hourlyRate);
    }
}

class EmployeeDemo {
    public static void main(String[] args) {
        Employee[] employees = {
            new SalariedEmployee("E101", "Ana", 15000),
            new HourlyEmployee("E102", "Ben", 20, 200)
        };

        for (Employee e : employees) {
            System.out.printf("%s | %s | PHP %,.2f%s%n",
                    e.getEmployeeId(), e.getName(),
                    e.calculatePay(), e.getPayDetails());
        }
    }
}

// =====================================================================
// PROGRAM 4: Delivery Fee Calculator
// =====================================================================
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getType() {
        return "Delivery";
    }

    public String getFeeDetails() {
        return "";
    }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        if (baseFee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative.");
        }
        this.baseFee = baseFee;
    }

    @Override
    public String getType() {
        return "Standard";
    }

    @Override
    public double calculateFee() {
        return baseFee;
    }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee,
                           double expressSurcharge) {
        super(trackingNumber);
        if (baseFee < 0 || expressSurcharge < 0) {
            throw new IllegalArgumentException("Fees cannot be negative.");
        }
        this.baseFee = baseFee;
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public String getType() {
        return "Express";
    }

    @Override
    public double calculateFee() {
        return baseFee + expressSurcharge;
    }

    @Override
    public String getFeeDetails() {
        return String.format(" (PHP %.0f base fee plus PHP %.0f surcharge)",
                baseFee, expressSurcharge);
    }
}

class DeliveryDemo {
    public static void main(String[] args) {
        Delivery[] deliveries = {
            new StandardDelivery("D101", 80),
            new ExpressDelivery("D102", 80, 50)
        };

        for (Delivery d : deliveries) {
            System.out.printf("%s | %s | PHP %,.2f%s%n",
                    d.getTrackingNumber(), d.getType(),
                    d.calculateFee(), d.getFeeDetails());
        }
    }
}

// =====================================================================
// PROGRAM 5: Student Grade Calculator
// =====================================================================
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    protected static double validateScore(double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score must be from 0 to 100.");
        }
        return score;
    }

    public String getScoreDetails() {
        return "";
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name,
                          double quizScore, double examScore) {
        super(studentId, name);
        this.quizScore = validateScore(quizScore);
        this.examScore = validateScore(examScore);
    }

    @Override
    public double calculateGrade() {
        return quizScore * 0.40 + examScore * 0.60;
    }

    @Override
    public String getScoreDetails() {
        return String.format(" (quiz %.0f, exam %.0f)", quizScore, examScore);
    }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name,
                      double activityScore, double practicalScore) {
        super(studentId, name);
        this.activityScore = validateScore(activityScore);
        this.practicalScore = validateScore(practicalScore);
    }

    @Override
    public double calculateGrade() {
        return activityScore * 0.50 + practicalScore * 0.50;
    }

    @Override
    public String getScoreDetails() {
        return String.format(" (activity %.0f, practical %.0f)",
                activityScore, practicalScore);
    }
}

class StudentDemo {
    public static void main(String[] args) {
        Student[] students = {
            new LectureStudent("S101", "Mia", 80, 90),
            new LabStudent("S102", "Leo", 85, 95)
        };

        for (Student s : students) {
            System.out.printf("%s | %s | %.2f%s%n",
                    s.getStudentId(), s.getName(),
                    s.calculateGrade(), s.getScoreDetails());
        }
    }
}

// =====================================================================
// PROGRAM 6: Vehicle Rental Billing System
// =====================================================================
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        if (rentalDays < 1) {
            throw new IllegalArgumentException("Rental days must be at least 1.");
        }
        this.plateNumber = plateNumber;
        this.rentalDays = rentalDays;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public String getType() {
        return "Vehicle";
    }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private static final double DAILY_RATE = 1500;

    public Car(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE * getRentalDays();
    }
}

class Motorcycle extends RentalVehicle {
    private static final double DAILY_RATE = 600;
    private static final double DISCOUNT_RATE = 0.10;
    private static final int DISCOUNT_MINIMUM_DAYS = 3;

    public Motorcycle(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }

    @Override
    public double calculateRentalCost() {
        double cost = DAILY_RATE * getRentalDays();
        if (getRentalDays() >= DISCOUNT_MINIMUM_DAYS) {
            cost -= cost * DISCOUNT_RATE;
        }
        return cost;
    }
}

class Van extends RentalVehicle {
    private static final double DAILY_RATE = 2000;
    private static final double CLEANING_FEE = 500;

    public Van(String plateNumber, int rentalDays) {
        super(plateNumber, rentalDays);
    }

    @Override
    public String getType() {
        return "Van";
    }

    @Override
    public double calculateRentalCost() {
        return DAILY_RATE * getRentalDays() + CLEANING_FEE;
    }
}

class RentalDemo {
    public static void main(String[] args) {
        RentalVehicle[] vehicles = {
            new Car("ABC123", 3),
            new Motorcycle("XYZ456", 3),
            new Van("VAN789", 3)
        };

        double total = 0;
        System.out.print("Three days each: ");
        for (int i = 0; i < vehicles.length; i++) {
            double cost = vehicles[i].calculateRentalCost();
            total += cost;
            if (i > 0) {
                System.out.print(" | ");
            }
            System.out.printf("%s PHP %,.2f", vehicles[i].getType(), cost);
        }
        System.out.printf("%nCombined total: PHP %,.2f%n", total);
    }
}

// =====================================================================
// PROGRAM 7: Bank Account Withdrawal Simulator
// =====================================================================
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    protected boolean debit(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String getType() {
        return "Account";
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public String getType() {
        return "Savings";
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < MINIMUM_BALANCE) {
            return false;
        }
        return debit(amount);
    }
}

class CheckingAccount extends BankAccount {
    private static final double WITHDRAWAL_FEE = 20;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public String getType() {
        return "Checking";
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        return debit(amount + WITHDRAWAL_FEE);
    }
}

class BankDemo {
    public static void main(String[] args) {
        BankAccount[] accounts = {
            new SavingsAccount("SA101", 1000),
            new CheckingAccount("CA101", 1000)
        };

        for (BankAccount account : accounts) {
            boolean first = account.withdraw(400);
            System.out.printf("%s: PHP %,.2f after the first attempt%s",
                    account.getType(), account.getBalance(),
                    first ? "" : " (rejected)");

            boolean second = account.withdraw(200);
            System.out.printf(" | PHP %,.2f after the second%s%n",
                    account.getBalance(), second ? "" : " (rejected)");
        }
    }
}

// =====================================================================
// PROGRAM 8: Library Late Fee System
// =====================================================================
abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public final void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0) {
            throw new IllegalArgumentException("Days overdue cannot be negative.");
        }
        this.daysOverdue = daysOverdue;
    }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private static final double DAILY_FEE = 5;

    public Book(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return DAILY_FEE * getDaysOverdue();
    }
}

class Magazine extends LibraryItem {
    private static final double DAILY_FEE = 3;
    private static final double MAXIMUM_FEE = 30;

    public Magazine(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return Math.min(DAILY_FEE * getDaysOverdue(), MAXIMUM_FEE);
    }
}

class DVD extends LibraryItem {
    private static final double DAILY_FEE = 10;

    public DVD(String itemId, String title, int daysOverdue) {
        super(itemId, title, daysOverdue);
    }

    @Override
    public double calculateLateFee() {
        return DAILY_FEE * getDaysOverdue();
    }
}

class LibraryDemo {
    public static void main(String[] args) {
        ArrayList<LibraryItem> items = new ArrayList<>();
        items.add(new Book("L101", "Book", 4));
        items.add(new Magazine("L102", "Magazine", 12));
        items.add(new DVD("L103", "DVD", 0));

        double total = 0;
        int itemsWithFee = 0;

        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            total += fee;
            if (fee > 0) {
                itemsWithFee++;
            }
            if (i > 0) {
                System.out.print(" | ");
            }
            System.out.printf("%s (%d days): PHP %,.2f",
                    item.getTitle(), item.getDaysOverdue(), fee);
        }
        System.out.printf("%nTotal: PHP %,.2f across %d items%n", total, itemsWithFee);
    }
}

// =====================================================================
// PROGRAM 9: Online Store Checkout System
// =====================================================================
abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getBaseSubtotal() {
        return unitPrice * quantity;
    }

    public String getDiscountDetails() {
        return "";
    }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal();
    }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity,
                             double discountPercent) {
        super(name, unitPrice, quantity);
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be from 0 to 100.");
        }
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (100 - discountPercent) / 100;
    }

    @Override
    public String getDiscountDetails() {
        return String.format(", %.0f%% off", discountPercent);
    }
}

class BundleProduct extends Product {
    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() {
        int freeUnits = getQuantity() / 3;
        return getUnitPrice() * (getQuantity() - freeUnits);
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new RegularProduct("Regular", 100, 2));
        products.add(new DiscountedProduct("Discounted", 200, 3, 10));
        products.add(new BundleProduct("Bundle", 50, 7));

        double grandTotal = 0;

        for (Product p : products) {
            double subtotal = p.calculateSubtotal();
            grandTotal += subtotal;
            System.out.printf("%s (%d \u00d7 PHP %.0f%s): PHP %,.2f%n",
                    p.getName(), p.getQuantity(), p.getUnitPrice(),
                    p.getDiscountDetails(), subtotal);
        }
        System.out.printf("Grand total: PHP %,.2f%n", grandTotal);
    }
}

// =====================================================================
// PROGRAM 10: Campus Utility Billing System
// =====================================================================
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    protected static double validateUsage(double usage) {
        if (usage < 0) {
            throw new IllegalArgumentException("Usage cannot be negative.");
        }
        return usage;
    }

    public String getType() {
        return "Utility";
    }

    public String getUsageDetails() {
        return "";
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kilowattHours;

    public ElectricityAccount(String accountNumber, String accountHolder,
                              double kilowattHours) {
        super(accountNumber, accountHolder);
        this.kilowattHours = validateUsage(kilowattHours);
    }

    @Override
    public String getType() {
        return "Electricity";
    }

    @Override
    public String getUsageDetails() {
        return String.format("%.0f kWh", kilowattHours);
    }

    @Override
    public double calculateBill() {
        if (kilowattHours <= 100) {
            return kilowattHours * 10;
        }
        return 100 * 10 + (kilowattHours - 100) * 15;
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder,
                        double cubicMeters) {
        super(accountNumber, accountHolder);
        this.cubicMeters = validateUsage(cubicMeters);
    }

    @Override
    public String getType() {
        return "Water";
    }

    @Override
    public String getUsageDetails() {
        return String.format("%.0f m\u00b3", cubicMeters);
    }

    @Override
    public double calculateBill() {
        if (cubicMeters <= 10) {
            return cubicMeters * 20;
        }
        return 10 * 20 + (cubicMeters - 10) * 35;
    }
}

class InternetAccount extends UtilityAccount {
    private double gigabytes;

    public InternetAccount(String accountNumber, String accountHolder,
                           double gigabytes) {
        super(accountNumber, accountHolder);
        this.gigabytes = validateUsage(gigabytes);
    }

    @Override
    public String getType() {
        return "Internet";
    }

    @Override
    public String getUsageDetails() {
        return String.format("%.0f GB", gigabytes);
    }

    @Override
    public double calculateBill() {
        return 999 + Math.max(0, gigabytes - 100) * 10;
    }
}

class UtilityBillingDemo {
    public static void main(String[] args) {
        UtilityAccount[] accounts = {
            new ElectricityAccount("U101", "Ana", 120),
            new WaterAccount("U102", "Ben", 15),
            new InternetAccount("U103", "Mia", 120)
        };

        UtilityAccount highest = accounts[0];

        for (UtilityAccount account : accounts) {
            System.out.printf("%s (%s): PHP %,.2f%n",
                    account.getType(), account.getUsageDetails(),
                    account.calculateBill());
            if (account.calculateBill() > highest.calculateBill()) {
                highest = account;
            }
        }
        System.out.printf("Highest bill: %s, PHP %,.2f%n",
                highest.getType(), highest.calculateBill());
    }
}
