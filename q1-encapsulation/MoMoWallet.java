// Alexander Kwabena Owusu 
// 22460433
// Q1.
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

public static final double DAILY_LIMIT = 5000.0;

public MoMoWallet(String ownerName, String phoneNumber, String pin) {

    if (phoneNumber == null || phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
        throw new IllegalArgumentException("Invalid phone number");
    }

    for (int i = 0; i < phoneNumber.length(); i++) {
        if (!Character.isDigit(phoneNumber.charAt(i))) {
            throw new IllegalArgumentException("Phone number must contain digits only");
        }
    }

    if (pin == null || pin.length() != 4) {
        throw new IllegalArgumentException("PIN must be exactly 4 digits");
    }

    for (int i = 0; i < pin.length(); i++) {
        if (!Character.isDigit(pin.charAt(i))) {
            throw new IllegalArgumentException("PIN must contain digits only");
        }
    }

    this.ownerName = ownerName;
    this.phoneNumber = phoneNumber;
    this.pin = pin;
    this.balance = 0.0;
    this.withdrawnToday = 0.0;
    this.transactionCount = 0;
}

public boolean deposit(double amount) {

    if (amount <= 0) {
        return false;
    }

    balance = balance + amount;
    transactionCount++;

    return true;
}

public boolean withdraw(double amount, String pin) {

    if (!this.pin.equals(pin)) {
        return false;
    }

    if (amount <= 0) {
        return false;
    }

    if (amount > balance) {
        return false;
    }

    if (withdrawnToday + amount > DAILY_LIMIT) {
        return false;
    }

    balance = balance - amount;
    withdrawnToday = withdrawnToday + amount;
    transactionCount++;

    return true;
}

public boolean transfer(MoMoWallet to, double amount, String pin) {

    if (to == null) {
        return false;
    }

    if (to == this) {
        return false;
    }

    if (!withdraw(amount, pin)) {
        return false;
    }

    if (!to.deposit(amount)) {
        return false;
    }

    return true;
}

public boolean changePin(String oldPin, String newPin) {

    if (!this.pin.equals(oldPin)) {
        return false;
    }

    if (newPin == null || newPin.length() != 4) {
        return false;
    }

    for (int i = 0; i < newPin.length(); i++) {
        if (!Character.isDigit(newPin.charAt(i))) {
            return false;
        }
    }

    this.pin = newPin;

    return true;
}

public String getOwnerName() {
    return ownerName;
}

public String getPhoneNumber() {
    return phoneNumber;
}

public double getBalance() {
    return balance;
}

public int getTransactionCount() {
    return transactionCount;
}

public String getMaskedPhone() {
    return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
}

@Override
public String toString() {
    return ownerName + " (" + getMaskedPhone() + "): GHS "
            + String.format("%.2f", balance);
}

}