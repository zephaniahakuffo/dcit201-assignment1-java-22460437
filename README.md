# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Zephaniah Kwaku Akuffo
- **Student ID:** 22460437
- **Repository:** https://github.com/zephaniahakuffo/dcit201-assignment1-java-22460437

## How to run

You need JDK 16 or newer, because I used pattern matching with `instanceof` in Questions 3 and 4. Run each command from the top folder of the repository.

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

In my wallet, the only way to change the balance is to deposit, withdraw or transfer. Those methods check the amount, the PIN and the daily limit first, and they also count the transaction. If I added `setBalance()`, anyone using the class could skip all those checks.

I left out `getPin()` because the PIN is a secret. Other classes don't need to know what it is. They only need to know if the PIN that was entered is correct, and the wallet already checks that itself. If there was a `getPin()`, any code could read someone's PIN and use it to withdraw their money.

If `balance` was public, someone could just write `wallet.balance = 1000000;` and give themselves free money, or even set it to a negative number. No PIN would be asked for and no transaction would be counted. It would also be hard to find out which part of the program changed it.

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

This is the method I tried in `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```

It did not compile:

```
Taxi.java:30: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The error is because `getRegistrationNumber()` is marked `final` in `Vehicle`, and Java does not let a subclass override a `final` method. A `Taxi` can still use the method, it just can't change it. I think this is the right choice here, because a registration number is what identifies a vehicle, so a taxi should not be able to return a fake one. The method is not in the final code, since the program can't compile with it.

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

The **compile-time** part is the two `calculateBonus` methods in `Payroll`. They have the same name but different parameters (overloading). The compiler looks at what I pass in and picks the right one before the program runs.

The **run-time** part is `calculatePay()` and `getRole()`, which the subclasses override. `HourlyEmployee` and `CommissionEmployee` override both, while `Intern` only overrides `getRole()`. When `totalPayroll()` calls `e.calculatePay()` in the loop, Java checks what kind of employee `e` really is at that moment and runs that version.

### Why each employee prints the correct role

Putting an `HourlyEmployee` in an `Employee[]` array does not turn it into a plain `Employee`. It is still an `HourlyEmployee` object. The array type only decides which methods I am allowed to call on it.

So when `toString()` calls `getRole()`, Java runs the version that belongs to the real object, and it prints "Hourly". This only works because `toString()` calls the methods and not the fields. If I had used `monthlySalary` directly, the hourly worker's pay would have shown as 0, since I pass 0 to `super` for hourly staff.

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

This is the line I tried in `main`:

```java
Notification n = new Notification("0241234567", "Hello");
```

It did not compile:

```
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is only a general idea. It says that every notification has a channel, a way to check the recipient and a cost, but it doesn't say what those are. If Java let me create one, `send()` would call `getChannel()` and there would be no code to run. I have to create a real type such as `SmsNotification`, which fills in those three methods. I can still use `Notification` as a type, like in `List<Notification>`. The line is not in the final code, since the program can't compile with it.

### Why `Notification` is an abstract class and `Schedulable` is an interface

SMS, email and push are all types of notification and they have a lot in common: the recipient, the message, the getters and `send()`. With an abstract class I write that code once and each subclass only adds what is different. An interface would not work for this because it can't have a constructor or normal fields like `recipient` and `message`.

`Schedulable` is different because it is just something a notification may be able to do. SMS and email can be scheduled, but push can't. If I had put `schedule()` in `Notification`, push would have been forced to have it as well. Also, a Java class can only extend one class but can implement many interfaces, so `SmsNotification` can be a `Notification` and be `Schedulable` at the same time.
