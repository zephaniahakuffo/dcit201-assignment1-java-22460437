# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Zephaniah Kwaku Akuffo
- **Student ID:** 22460437
- **Repository:** https://github.com/zephaniahakuffo/dcit201-assignment1-java-22460437

## How to run

You need JDK 16 or newer, because Questions 3 and 4 use pattern matching with `instanceof`. Run each command from the top folder of the repository.

| Question | Command |
|---|---|
| 1. Encapsulation | `cd q1-encapsulation && javac *.java && java WalletTest` |
| 2. Inheritance | `cd q2-inheritance && javac *.java && java VehicleTest` |
| 3. Polymorphism | `cd q3-polymorphism && javac *.java && java PayrollTest` |
| 4. Abstraction | `cd q4-abstraction && javac *.java && java NotificationTest` |

## Question 1: Encapsulation

### Output

```
--- Deposits ---
Deposit 8000 (valid): true
Deposit -50 (invalid): false
Deposit 0 (invalid): false
--- Withdrawals ---
Withdraw 500 with wrong PIN: false
Withdraw -10 (invalid): false
Withdraw 500 with correct PIN: true
--- Transfers ---
Transfer 1500 to Kofi: true
Transfer to a null wallet: false
Transfer to the same wallet: false
--- Balance and daily limit ---
Kofi withdraws 2000 (balance is 1500): false
Ama's balance: 6000.0
Ama withdraws 3500 (total would be 5500): false
Ama withdraws 3000 (total is exactly 5000): true
--- PIN change ---
Wrong old PIN: false
New PIN too short: false
Valid change: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final state ---
Ama Mensah (024****567): GHS 3000.00, transactions: 4
Kofi Boateng (020****543): GHS 1400.00, transactions: 2
```

### Why there is no `setBalance()` and no `getPin()`

The balance should only change because of a real transaction. `deposit()`, `withdraw()` and `transfer()` check the rules, update the daily total and count the transaction. A `setBalance()` would let any code skip all of that.

The PIN is a secret, and no other class needs to see it. Code outside the class only needs to know whether a PIN is correct, and the wallet checks that itself inside `withdraw()` and `changePin()`. A `getPin()` would let any code read the PIN and then use it to withdraw money.

If `balance` were public, any class could write `wallet.balance = 1000000;` or `wallet.balance = -50;`. There would be no PIN check, no daily limit and no transaction counted, so the balance would no longer match the transaction history. It would also be hard to find the bug, because the change could have come from anywhere in the program.

## Question 2: Inheritance

### Output

```
Vehicle -> Reg: GR-1234-24 | Capacity: 15
   Fare for 20 km: GHS 35.00
Trotro -> Reg: GT-2345-23 | Capacity: 15 | Route: Madina - Circle
   Fare for 20 km: GHS 19.00
Taxi -> Reg: GE-3456-22 | Capacity: 4 | A/C: Yes
   Fare for 20 km: GHS 48.00
Taxi -> Reg: GW-4567-21 | Capacity: 4 | A/C: No
   Fare for 20 km: GHS 40.00
IntercityBus -> Reg: AS-5678-24 | Capacity: 50 | Company: Adom Transport
   Fare for 20 km: GHS 70.00
VipBus -> Reg: GN-6789-25 | Capacity: 30 | Company: Royal Coaches | Wi-Fi: Yes
   Fare for 20 km: GHS 135.00
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

The compiler gave this error:

```
Taxi.java:30: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, and a `final` method cannot be overridden by a subclass. `Taxi` still inherits the method and can call it, but cannot replace it. This makes sense here because a registration number identifies the vehicle, so no vehicle type should be able to report a different one. I removed the method afterwards so that the code compiles.

## Question 3: Polymorphism

### Output

```
--- Staff ---
S001 | Abena Owusu | Salaried | GHS 4500.00
H001 | Kwame Addo | Hourly | GHS 3500.00
C001 | Efua Sarpong | Commission | GHS 3500.00
I001 | Yaw Darko | Intern | GHS 1200.00
--- Total payroll ---
GHS 12700.00
--- Bonus for Abena Owusu ---
Default (10%): GHS 450.00
At 15%: GHS 675.00
--- Descriptions ---
Abena Owusu is on a fixed amount of GHS 4500.00
Kwame Addo worked 170.0 hours
Efua Sarpong sold GHS 30000.00
Yaw Darko is on a fixed amount of GHS 1200.00
--- Overtime boundary ---
H002 | Esi Quaye | Hourly | GHS 3200.00 (160 hours, no overtime)
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism** is method overloading. `Payroll` has `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses between them by looking at the arguments in the call.

**Run-time polymorphism** is method overriding. `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. When `totalPayroll()` calls `e.calculatePay()`, Java chooses the version to run while the program is running, based on the actual object.

### Why each employee prints the correct role

The type `Employee[]` only tells the compiler which methods may be called on each element. It does not change the objects, so the second element is still an `HourlyEmployee`. When `toString()` in `Employee` calls `getRole()`, Java looks at the actual object and runs that class's version, so it prints "Hourly". The same happens with `calculatePay()`. This works because `toString()` calls the methods. If it used the `monthlySalary` field instead, the hourly employee's pay would be shown as 0.

## Question 4: Abstraction

### Output

```
Long SMS length: 216 characters
--- Sending ---
SMS to 0241234567: Lab 3 is due today. (GHS 0.05)
SMS to 0209876543: Dear student, the DCIT 201 mid... (GHS 0.10)
Email to ama@example.com: Your course registration has b... (GHS 0.00)
Push to tok_abc12345: New grades are available. (GHS 0.00)
FAILED: invalid SMS recipient: 12345
FAILED: invalid Email recipient: ama.example.com
FAILED: invalid Push recipient: tok_123
Total cost: GHS 0.15
--- Scheduling ---
SMS to 0241234567 scheduled for 2027-01-15 08:00
SMS to 0209876543 scheduled for 2027-01-15 08:00
Email to ama@example.com scheduled for 2027-01-15 08:00
```

### Trying `new Notification(...)`

I added this line to `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so it is incomplete: `getChannel()`, `isValidRecipient()` and `getCost()` have no body. If Java allowed the object to be created, `send()` would call methods that do not exist. Only a subclass that implements all three can be created. A variable of type `Notification` is still allowed, as in `List<Notification>`. I removed the line afterwards so that the code compiles.

### Why `Notification` is an abstract class and `Schedulable` is an interface

SMS, email and push are all kinds of notification, and they share real code and data: the `recipient` and `message` fields, the constructor, the getters and `send()`. An abstract class can hold all of that in one place and leave only the differences to the subclasses. An interface cannot have instance fields or a constructor.

`Schedulable` describes something a class can do, not what it is. It has no shared data, only one method, and not every notification supports it: SMS and email can be scheduled but push cannot. If `schedule()` were in `Notification`, `PushNotification` would be forced to have it too. A class can extend only one class but implement many interfaces, so `SmsNotification` can be a `Notification` and also be `Schedulable`.
