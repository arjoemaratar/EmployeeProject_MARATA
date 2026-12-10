package version6;

import java.lang.reflect.Modifier;

public class Main {
    private static final String[] MONTH_NAMES = {
            "", "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
    };

    public static void main(String[] args) {
        // 1. Instantiation Blocking Verification:
        // Attempting direct instantiation causes a compile-time error:
        // Employee invalidEmp = new Employee(100, new Name("Test", "User"), new MyDate(1, 1, 2000), new MyDate(1, 1, 2020));
        if (!Modifier.isAbstract(Employee.class.getModifiers())) {
            throw new AssertionError("Employee must be abstract.");
        }

        // 2. Encapsulation & Defensive Copying Verification
        System.out.println("======================================================================");
        System.out.println("1. TESTING ENCAPSULATION & DEFENSIVE COPYING");
        System.out.println("======================================================================");

        MyDate aliceBirth = new MyDate(15, 12, 1995);
        MyDate hireDate = new MyDate(10, 1, 2022);
        HourlyEmployee alice = new HourlyEmployee(
                101,
                new Name("Alice", "Marie", "Smith", ""),
                aliceBirth,
                hireDate,
                40.0f,
                237.50
        );

        System.out.printf("Original Birth Month: %d (%s)%n",
                alice.getBirthDate().getMonth(),
                MONTH_NAMES[alice.getBirthDate().getMonth()]);
        System.out.println("Attempting external tampering: emp.getBirthDate().setMonth(9)...");
        alice.getBirthDate().setMonth(9);
        aliceBirth.setMonth(9); // Also mutate the original object passed to constructor

        System.out.println("Employee's Actual Birth Date after tampering attempt: " + alice.getBirthDate());
        if (alice.getBirthDate().getMonth() == 12) {
            System.out.println("Result: SUCCESS (Internal state protected via defensive copying)");
        } else {
            throw new AssertionError("Defensive copying failed: internal birthDate was modified!");
        }

        // 3. Exception Handling & Input Validation Verification
        System.out.println();
        System.out.println("======================================================================");
        System.out.println("2. TESTING EXCEPTION HANDLING & INPUT VALIDATION");
        System.out.println("======================================================================");

        System.out.println("Attempting to create HourlyEmployee with rate: -150.00...");
        try {
            new HourlyEmployee(999, new Name("Test", "User"), new MyDate(1, 1, 1998), hireDate, 20.0f, -150.00);
            throw new AssertionError("Expected IllegalArgumentException for negative hourly rate.");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Exception: [IllegalArgumentException] " + e.getMessage());
        }

        System.out.println();
        System.out.println("Attempting to assign invalid calendar date: 31 Feb 2026...");
        try {
            new MyDate(31, 2, 2026);
            throw new AssertionError("Expected IllegalArgumentException for invalid calendar date.");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Exception: [IllegalArgumentException] " + e.getMessage());
        }

        // Additional invariant checks (blank Name, null Employee fields, null roster add)
        try {
            new Name("   ", "Doe");
            throw new AssertionError("Expected IllegalArgumentException for blank name.");
        } catch (IllegalArgumentException e) {
            // Validated
        }

        try {
            new CommissionEmployee(998, null, new MyDate(1, 1, 1995), hireDate, 10000);
            throw new AssertionError("Expected NullPointerException for null Name.");
        } catch (NullPointerException e) {
            // Validated
        }

        // 4. Dynamic Polymorphic Payroll Execution
        System.out.println();
        System.out.println("======================================================================");
        System.out.println("3. POLYMORPHIC PAYROLL EXECUTION (Target Month: Sep)");
        System.out.println("[Dynamic Dispatch via Abstract Contract computeSalary()]");
        System.out.println("======================================================================");

        EmployeeRoster roster = new EmployeeRoster();
        try {
            roster.addEmployee(null);
            throw new AssertionError("Expected NullPointerException when adding null employee.");
        } catch (NullPointerException e) {
            // Validated
        }

        // Sep (9) birthday for ID 101 and ID 301 -> Bonus Applied
        roster.addEmployee(new HourlyEmployee(
                101,
                new Name("Alice", "Marie", "Smith", ""),
                new MyDate(15, 9, 1995),
                new MyDate(10, 1, 2022),
                40.0f,
                237.50
        )); // 40 * 237.50 = 9,500 + 5,000 bonus = 14,500.00

        roster.addEmployee(new PieceWorkerEmployee(
                201,
                new Name("Bob", "Carl", "Jones", "Jr."),
                new MyDate(4, 3, 1992),
                new MyDate(12, 5, 2021),
                250,
                15.00
        )); // 250 * 15 + (2 * 10 * 15) = 4,050.00

        roster.addEmployee(new CommissionEmployee(
                301,
                new Name("Maria", "Lopez", "Reyes", ""),
                new MyDate(22, 9, 1997),
                new MyDate(1, 6, 2020),
                100000.00
        )); // 100,000 * 0.15 = 15,000 + 5,000 bonus = 20,000.00

        roster.addEmployee(new BasePlusCommissionEmployee(
                401,
                new Name("Kevin", "Santos", "Tan", ""),
                new MyDate(8, 11, 1990),
                new MyDate(15, 8, 2019),
                100000.00,
                17000.00
        )); // 17,000 + (100,000 * 0.15) = 32,000.00

        roster.displayPayroll(9);
        System.out.println("======================================================================");
    }
}
