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

The output shows that the wallet successfully performs valid transactions and rejects invalid operations. It also confirms that the PIN and phone number validations work as expected, and that wallet details are displayed with masked phone numbers and balances formatted to two fd places.