# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Full Name:** Alex Kwabena Owusu

**Student ID:** 22460433

**GitHub Repository:** [View my repository](https://github.com/owusualex919-ship-it/dcit201-assignment1-java-22460433)

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Why is there no `setBalance()` and no `getPin()`?

There is no `setBalance()` because the balance should only change through methods that check the wallet's rules, such as deposit, withdrawal and transfer. There is no `getPin()` because the PIN is private and should not be exposed to other classes.

If `balance` were public, other classes could change it directly without following the wallet's rules. This could lead to incorrect balances and unauthorized changes.

### How to Compile and Run

Open PowerShell in the main project folder and run:

**Compile:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\javac.exe" .\q1-encapsulation\MoMoWallet.java .\q1-encapsulation\WalletTest.java
```

**Run:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\java.exe" -cp .\q1-encapsulation WalletTest
```

### Test Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Invalid phone number caught: Invalid phone number

Final wallet details:
Alexander Jane (024****567): GHS 4000.00
Junior Owus (055****567): GHS 1000.00
```

The output shows that the wallet successfully performs valid transactions and rejects invalid operations. It also confirms that the PIN and phone number validations work as expected, and that wallet details are displayed with masked phone numbers and balances formatted to two decimal places.

---

## Question 2: Inheritance (Transport Fares)

### Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Compiler Error: Overriding a Final Method

I tried to override `getRegistrationNumber()` in `Taxi`, but the compiler rejected it.

**Compiler error:**

```text
Taxi.java:33: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error
```

**Explanation:**

The method `getRegistrationNumber()` in `Vehicle` is declared `final`. In Java, a final method cannot be overridden by a subclass. Therefore, `Taxi` cannot provide its own version of this method. It can still use the inherited method to access the registration number.

### How to Compile and Run

Open PowerShell in the main project folder and run:

**Compile:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\javac.exe" .\q2-inheritance\Vehicle.java .\q2-inheritance\Trotro.java .\q2-inheritance\Taxi.java .\q2-inheritance\IntercityBus.java .\q2-inheritance\VipBus.java .\q2-inheritance\VehicleTest.java
```

**Run:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\java.exe" -cp .\q2-inheritance VehicleTest
```

### Test Output

The program was tested using one object of each vehicle type stored in a `Vehicle[]` array. Each vehicle's details and fare for a 20 km trip were printed.

```text
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 40.0
--------------------------------
Reg: GR-5678-24 | Capacity: 18 | Route: Accra-Kasoa
Fare for 20 km: GHS 24.0
--------------------------------
Reg: GR-9012-24 | Capacity: 4 | A/C: true
Fare for 20 km: GHS 50.4
--------------------------------
Reg: GR-3456-24 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.0
--------------------------------
Reg: GR-7890-24 | Capacity: 50 | Company: VIP Jeoun | Wi-Fi: true
Fare for 20 km: GHS 90.0
--------------------------------
```

---

## Question 3: Polymorphism (Staff Payroll)

### Class Hierarchy

```text
Employee
├── HourlyEmployee
├── CommissionEmployee
└── Intern
```

### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated by the two overloaded `calculateBonus()` methods in the `Payroll` class.

- `calculateBonus(Employee e)` calculates a bonus of 10% of the employee's pay.
- `calculateBonus(Employee e, double percent)` calculates a bonus using the percentage supplied.

Java selects the appropriate method based on the number of arguments passed to it.

### Runtime Polymorphism

Runtime polymorphism is demonstrated by the overridden `calculatePay()` and `getRole()` methods in the employee subclasses.

The `toString()` method in `Employee` calls `getRole()` and `calculatePay()`. When an employee object is printed, Java uses the actual object's overridden methods to display the correct role and pay.

### Why Each Employee Prints the Correct Role in an `Employee[]` Array

The `Employee[]` array can store `Employee`, `HourlyEmployee`, `CommissionEmployee` and `Intern` objects because all these classes are related through inheritance.

When `getRole()` or `calculatePay()` is called, Java uses the actual object's class to select the appropriate overridden method. Therefore, each employee displays the correct role and calculates pay according to its own rules, even though the array type is `Employee[]`.

### Payroll Calculations

- **Salaried employee:** Receives the monthly salary.
- **Hourly employee:** Receives the normal hourly rate for the first 160 hours and 1.5 times the rate for additional hours.
- **Commission employee:** Receives the base salary plus sales multiplied by the commission rate.
- **Intern:** Receives a fixed stipend of GHS 1,200.

The `totalPayroll()` method adds the pay of all employees in the array. The `describe()` method uses pattern matching with `instanceof` to report the hours worked by hourly employees, the sales total of commission employees, or that the employee is on a fixed amount.

### How to Compile and Run

Open PowerShell in the main project folder and run:

**Compile:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\javac.exe" .\q3-polymorphism\Employee.java .\q3-polymorphism\HourlyEmployee.java .\q3-polymorphism\CommissionEmployee.java .\q3-polymorphism\Intern.java .\q3-polymorphism\Payroll.java .\q3-polymorphism\PayrollTest.java
```

**Run:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\java.exe" -cp .\q3-polymorphism PayrollTest
```

### Test Output

```text
Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3000.0
Description: Ama Mensah is on a fixed amount.
10% Bonus: GHS 300.0
15% Bonus: GHS 450.0
--------------------------------
Staff ID: ST002 | Name: John Mensah | Role: Hourly | Pay: GHS 3800.0
Description: John Mensah worked 180.0 hours.
10% Bonus: GHS 380.0
15% Bonus: GHS 570.0
--------------------------------
Staff ID: ST003 | Name: Peter Owusu | Role: Commission | Pay: GHS 2500.0
Description: Peter Owusu sold GHS 10000.0
10% Bonus: GHS 250.0
15% Bonus: GHS 375.0
--------------------------------
Staff ID: ST004 | Name: Mary Annan | Role: Intern | Pay: GHS 1200.0
Description: Mary Annan is on a fixed amount.
10% Bonus: GHS 120.0
15% Bonus: GHS 180.0
--------------------------------
Total Payroll: GHS 10500.0
```

---

## Question 4: Abstraction (Student Notification Service)

### Compiler Error: Instantiating an Abstract Class

I tried creating a `Notification` object directly using `new Notification(...)`. The compiler produced this error:

```text
NotificationTest.java:36: error: Notification is abstract; cannot be instantiated
        Notification test = new Notification("0241234567", "Test message");
                            ^
1 error
```

**Explanation:**

This error occurs because `Notification` is an abstract class. It contains abstract methods that must be implemented by its subclasses. Therefore, I cannot create an object of `Notification` directly. Instead, I create objects of `SmsNotification`, `EmailNotification` and `PushNotification`.

### Why Notification Is an Abstract Class and Schedulable Is an Interface

`Notification` is an abstract class because SMS, email and push notifications share common properties and methods, such as the recipient, message, getters and `send()` method. Each subclass provides its own implementation of `getChannel()`, `isValidRecipient()` and `getCost()`.

`Schedulable` is an interface because it defines the `schedule(String dateTime)` method for classes that support scheduling. `SmsNotification` and `EmailNotification` implement this interface, while `PushNotification` does not because it is not required to support scheduling.

### How to Compile and Run

Open PowerShell in the main project folder and run:

**Compile:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\javac.exe" .\q4-abstraction\Notification.java .\q4-abstraction\Schedulable.java .\q4-abstraction\SmsNotification.java .\q4-abstraction\EmailNotification.java .\q4-abstraction\PushNotification.java .\q4-abstraction\NotificationService.java .\q4-abstraction\NotificationTest.java
```

**Run:**

```powershell
& "C:\Program Files\Eclipse Adoptium\jdk-21.0.13.10002-hotspot\bin\java.exe" -cp .\q4-abstraction NotificationTest
```

### Test Output

The test includes a valid SMS, a valid email, a valid push notification, an SMS with an invalid recipient and an SMS message longer than 160 characters.

```text
----- SENDING NOTIFICATIONS -----
Channel: SMS | Recipient: 0241234567 | Message: Your payment was successful. | Cost: GHS 0.05
Channel: Email | Recipient: student@gmail.com | Message: Your admission has been approv... | Cost: GHS 0.0
Failed: Invalid recipient.
Channel: SMS | Recipient: 0551234567 | Message: This is a long SMS message use... | Cost: GHS 0.1
Channel: Push | Recipient: tok_123456789 | Message: You have a new notification. | Cost: GHS 0.0
Total Cost: GHS 0.15

----- SCHEDULING NOTIFICATIONS -----
SMS notification scheduled for 2026-12-26 10:00 AM
Email notification scheduled for 2026-12-26 10:00 AM
SMS notification scheduled for 2026-12-26 10:00 AM
```

The output shows that valid notifications are sent, invalid recipients are rejected, SMS costs depend on message length, and valid notifications that support scheduling are scheduled. Push notifications are not scheduled because `PushNotification` does not implement `Schedulable`.

---

## AI Usage Statement

I used ChatGPT to explain Java concepts, help me understand compiler errors, troubleshoot problems during testing, and assist with drafting and revising parts of the code and README. I reviewed the code, ran the programs and checked their outputs as I worked through the assignment. I am responsible for understanding and explaining the submitted work.