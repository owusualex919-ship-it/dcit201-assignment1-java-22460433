# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Full Name:** Alex Kwabena Owusu

**Student ID:** 22460433

**GitHub Repository:** [View my repository](https://github.com/owusualex919-ship-it/dcit201-assignment1-java-22460433)

## Question 1: Encapsulation

### Why is there no setBalance() and no getPin()?

There is no `setBalance()` because the balance should only change through methods that check the wallet's rules, such as deposit, withdrawal and transfer. There is no `getPin()` because the PIN is private and should not be exposed to other classes.

If `balance` were public, other classes could change it directly without following the wallet's rules. This could lead to incorrect balances and unauthorized changes.


## Test Output

The following output was obtained after running the wallet tests:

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

