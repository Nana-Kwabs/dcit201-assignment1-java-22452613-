# dcit201-assignment1-java-22452613-

# DCIT 201 – Assignment 1: Object-Oriented Programming in Java

Name: Nana Kwabena Tenkorang Abrah Danquah
Student ID: 22452613
Course: DCIT 201 – Programming I
GitHub Repository: https://github.com/Nana-Kwabs/dcit201-assignment1-java-22452613-.git

## Overview
This repository contains solution codes for Assignment 1, demonstrating the four core Object-Oriented Programming in Java: Encapsulation, Inheritance, Polymorphism, and Abstraction.

## Project Structure
q1-encapsulation folder contains MoMoWallet class and WalletTest driver.
q2-inheritance folder contains Vehicle superclass, transport subclasses, and VehicleTest driver.
q3-polymorphism folder contains Employee hierarchy, Payroll processor, and PayrollTest driver.
q4-abstraction folder contains Notification service, Schedulable interface, and NotificationTest driver.
.gitignore file contains *.class which excludes compiled files.
README.md file contains Project documentation.


## How to Run
- Navigate into any question folder from the terminal, compile the `.java` files, and run the test class:
bash
  cd q1-encapsulation && javac *.java && java WalletTest
  cd q2-inheritance && javac *.java && java VehicleTest
  cd q3-polymorphism && javac *.java && java PayrollTest
  cd q4-abstraction && javac *.java && java NotificationTest

## Question 1: Encapsulation (`MoMoWallet`)

### Test Output
Valid deposit (6000): true
Invalid deposit (-50): false
Withdraw wrong PIN: false
Successful withdraw (1000): true
Transfer to Kwame (500): true
Withdraw > balance (10000): false
Withdraw > daily limit (4000): false
Change PIN (valid): true
Withdraw with old PIN after change: false
Withdraw with new PIN: true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallet States:
Ama Mensah (024****567): GHS 4400.00 | Transactions: 4
Kwame Boateng (055****543): GHS 500.00 | Transactions: 1

### Reflection
-Why `MoMoWallet` has no `setBalance()` or `setPin()`: A wallet balance must only change through controlled operations (`deposit`, `withdraw`, `transfer`) that validate positive amounts, verify PIN authorization, enforce the GHS 5,000.00 daily withdrawal limit, and track transaction counts. Changing a PIN requires verifying the user's existing identity via `changePin(oldPin, newPin)` and validating the 4-digit format, which a simple `setPin()` setter would bypass.
-What could go wrong if `balance` were `public`: Any external class could assign `wallet.balance = -500.0` (creating an invalid negative balance), add funds without depositing (`wallet.balance = 999999.0`), or deduct funds without PIN authentication or updating `withdrawnToday` and `transactionCount`.


## Question 2: Inheritance (`Vehicle` Hierarchy)

### Test Output
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
20 km Trip Fare: GHS 21.00

Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
20 km Trip Fare: GHS 48.00

Reg: GT-9012-22 | Capacity: 45 | Company: STC
20 km Trip Fare: GHS 60.00

Reg: GE-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes
20 km Trip Fare: GHS 105.00

### Class Hierarchy Diagram

     Vehicle
    /   |   \
Trotro  Taxi  IntercityBus
                      |
                     VipBus

### Overriding `getRegistrationNumber()` in `Taxi`
Compiler Error:
Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Explanation: Because `getRegistrationNumber()` in `Vehicle` is declared `final`, Java forbids subclasses from overriding it. This guarantees that a vehicle's registration number retrieval cannot be altered by subclasses.


## Question 3: Polymorphism (`Staff Payroll`)

### Test Output
=== Staff Payroll Summary ===
STF-001 | Ama Mensah | Role: Salaried | Pay: GHS 4500.00
STF-002 | Kofi Owusu | Role: Hourly | Pay: GHS 4562.50
STF-003 | Esi Boateng | Role: Commission | Pay: GHS 4400.00
STF-004 | Yaw Asante | Role: Intern | Pay: GHS 1200.00

Total Department Payroll: GHS 14662.50

Default 10% Bonus for Ama Mensah: GHS 450.00
Custom 15% Bonus for Ama Mensah: GHS 675.00

=== Staff Descriptions ===
Ama Mensah is on a fixed amount.
Kofi Owusu worked 175.0 hours.
Esi Boateng made GHS 30000.00 in sales.
Yaw Asante is on a fixed amount.

### Reflection
- Compile-time vs. Run-time Polymorphism:
 Compile-time polymorphism (method overloading): Demonstrated in `Payroll.calculateBonus(Employee e)` and `Payroll.calculateBonus(Employee e, double percent)`. Both methods share the same name with different parameter lists, and the compiler chooses which version to invoke based on the arguments passed.
  Run-time polymorphism (method overriding & dynamic binding): Demonstrated when iterating through `Employee[]` and calling `e.calculatePay()`, `e.getRole()`, and `System.out.println(e)` (which calls `toString()`). The JVM dynamically dispatches each call to the overridden method of the object's actual runtime subclass.

-Why each employee prints the correct role despite the `Employee[]` array type: Method dispatch for overridden instance methods depends on the actual object instance in memory at runtime, not the declared reference type (`Employee`). Because `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields directly, dynamic binding invokes each subclass's overridden version.


## Question 4: Abstraction (`Student Notification Service`)

### Test Output
=== Sending All Notifications ===
[SMS] To: 0241234567 | Msg: "DCIT 201 lecture moved to JQB ..." | Cost: GHS 0.05
[SMS] To: 0559876543 | Msg: "Reminder: Your DCIT 201 Object..." | Cost: GHS 0.10
[Email] To: student@st.ug.edu.gh | Msg: "Interim assessment grades have..." | Cost: GHS 0.00
[Push] To: tok_ug_987654321 | Msg: "New announcement posted in DCI..." | Cost: GHS 0.00
[Email] FAILED: Invalid recipient (invalid-email-address)

Total Cost of Valid Notifications: GHS 0.15

=== Scheduling Valid Schedulable Notifications ===
[SMS] Scheduled for 2026-12-28 08:00 -> To: 0241234567
[SMS] Scheduled for 2026-12-28 08:00 -> To: 0559876543
[Email] Scheduled for 2026-12-28 08:00 -> To: student@st.ug.edu.gh

### Instantiating `new Notification(...)` in `main`
Compiler Error:
NotificationTest.java:5: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error

Explanation: `Notification` is an `abstract` class because it leaves channel-specific behaviors (`getChannel()`, `isValidRecipient()`, `getCost()`) unimplemented. Java blocks direct instantiation of abstract classes so only complete, concrete subclasses can be instantiated.

### Why `Notification` is an `abstract class` while `Schedulable` is an `interface`
- `Notification` (`abstract class`): Every notification shares common state (`private final` `recipient` and `message`), constructor initialization, getters, and the `public final String send()` template method. An abstract class supports instance fields, constructors, and concrete shared methods across closely related subclasses ("is-a" relationship).
- `Schedulable` (`interface`): Scheduling is an optional capability ("can-do" behavior) rather than a core property of every notification. `SmsNotification` and `EmailNotification` support scheduling, whereas `PushNotification` does not. Using an interface allows only supporting channels to implement `schedule(String dateTime)` without forcing `PushNotification` to inherit an unsupported operation.


## AI Usage Disclosure
In accordance with course guidelines, I used Gemini AI assistant as a learning aid to clarify Java OOP concepts, troubleshoot compiler errors, and review project structure. 