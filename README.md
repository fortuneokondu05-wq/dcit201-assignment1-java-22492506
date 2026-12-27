# DCIT 201 – Assignment 1 (Java OOP)

- *Full Name:* Okondu Fortune Chibuikem
- *Student ID:* 22492506
- *Public Repository URL:* https://github.com/<fortuneokondu05-wq>/dcit201-assignment1-java-22492506

## How to Run Each Question

Make sure *Java 17 or newer* is installed. From the root of this repository, run:

bash
# Question 1: Encapsulation
cd q1-encapsulation && javac *.java && java WalletTest

# Question 2: Inheritance
cd ../q2-inheritance && javac *.java && java VehicleTest

# Question 3: Polymorphism
cd ../q3-polymorphism && javac *.java && java PayrollTest

# Question 4: Abstraction
cd ../q4-abstraction && javac *.java && java NotificationTest


## Program Outputs

### Question 1: Encapsulation (WalletTest)

text
=== Question 1: MoMoWallet Test ===
Deposit GHS 6000.00 to Ama: true
Deposit GHS -50.00 to Ama: false
Deposit GHS 0.00 to Ama: false
Withdraw GHS 200.00 (wrong PIN): false
Withdraw GHS 1200.00 (correct PIN): true
Transfer GHS 800.00 Ama -> Kojo: true
Transfer to null wallet: false
Transfer to same wallet: false
Withdraw GHS 5000.00 (more than balance): false
Withdraw GHS 3500.00 (exceeds daily limit): false
Change PIN with wrong old PIN: false
Change PIN to invalid format: false
Change PIN to valid new PIN (5678): true
Withdraw GHS 100.00 with old PIN: false
Withdraw GHS 100.00 with new PIN: true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

--- Final Wallet States ---
Ama Mensah (024****567): GHS 3900.00 | Transactions: 4
Kojo Boateng (055****543): GHS 800.00 | Transactions: 1


### Question 2: Inheritance (VehicleTest)

text
=== Question 2: Vehicle Fares (20 km Trip) ===
Reg: GR-1001-24 | Capacity: 5 | Type: Vehicle | Fare (20 km): GHS 40.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | Type: Trotro | Fare (20 km): GHS 21.00
Reg: GW-4567-23 | Capacity: 4 | A/C: Yes | Type: Taxi | Fare (20 km): GHS 54.00
Reg: AS-7890-22 | Capacity: 45 | Company: STC | Type: IntercityBus | Fare (20 km): GHS 55.00
Reg: GE-3456-25 | Capacity: 32 | Company: OA Travel | Wi-Fi: Yes | Type: VipBus | Fare (20 km): GHS 90.00


### Question 3: Polymorphism (PayrollTest)

text
=== Question 3: Staff Payroll ===
[STF-001] Kofi Mensah | Role: Salaried | Pay: GHS 4500.00
[STF-002] Abena Owusu | Role: Hourly | Pay: GHS 4450.00
[STF-003] Yaw Asante | Role: Commission | Pay: GHS 4400.00
[INT-004] Efua Darko | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 14550.00

Bonus for Kofi Mensah (default 10%): GHS 450.00
Bonus for Kofi Mensah (custom 15%): GHS 675.00

--- Staff Descriptions ---
Kofi Mensah is on a fixed amount.
Abena Owusu worked 172.0 hours.
Yaw Asante made GHS 30000.00 in sales.
Efua Darko is on a fixed amount.


### Question 4: Abstraction (NotificationTest)

text
=== Question 4: Student Notification Service ===

--- Sending All Notifications ---
[SMS] Sent to 0241112233 | "Quiz tomorrow at 8:00 AM." | Cost: GHS 0.05
[SMS] Sent to 0509998877 | "Reminder: Your DCIT 201 Progra..." | Cost: GHS 0.10
[Email] Sent to student@ug.edu.gh | "Your graded lab sheet is now a..." | Cost: GHS 0.00
[Push] Sent to tok_9f8a7b6c5d4e | "New announcement posted in DCI..." | Cost: GHS 0.00
[SMS] FAILED: Invalid recipient '12345'
[Email] FAILED: Invalid recipient 'invalid-email-address'
[Push] FAILED: Invalid recipient 'bad_tok'
Total Cost (valid notifications): GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled for 2026-12-27 09:00 -> 0241112233
[SMS] Scheduled for 2026-12-27 09:00 -> 0509998877
[Email] Scheduled for 2026-12-27 09:00 -> student@ug.edu.gh


## "In your README" Answers

### Question 1: Encapsulation (MoMoWallet)

- *Why there is no setBalance():* External code must not change balance directly because it would bypass all business rules (like rejecting negative amounts, enforcing DAILY_LIMIT, checking the PIN, and updating transactionCount). Every balance change must go through deposit(), withdraw(), or transfer().
- *Why there is no getPin():* The PIN is a secret credential. External code only needs to verify it through withdraw(), transfer(), and changePin(); it should never be able to read the raw PIN.
- *What could go wrong if balance were public:* Any code could run wallet.balance = -500; or wallet.balance = 1000000;, skipping PIN checks, breaking DAILY_LIMIT, and making transactionCount inaccurate.

### Question 2: Inheritance (Vehicle Hierarchy)

text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus


*Compiler error when trying to override getRegistrationNumber() in Taxi:*

text
Taxi.java:29: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error


*Explanation:* getRegistrationNumber() is marked final in Vehicle. In Java, a final method cannot be overridden by any subclass, protecting the registration number behavior from being changed.

### Question 3: Polymorphism (Employee & Payroll)

- *Compile-time polymorphism (overloading):* Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent) share the same name with different parameters. The compiler picks which one to call based on the arguments.
- *Run-time polymorphism (overriding):* calculatePay() and getRole() are overridden in HourlyEmployee, CommissionEmployee, and Intern. Calling them on an Employee reference runs the actual subclass version at runtime.
- *Why each employee prints the correct role in Employee[]:* Even though the array type is Employee[], each slot holds a real subclass object. When Employee.toString() calls getRole() and calculatePay(), Java uses dynamic dispatch to run that object's overridden methods.

### Question 4: Abstraction (Notification & Schedulable)

*Compiler error when trying new Notification(...) in main:*

text
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241112233", "Hello");
                         ^
1 error


*Explanation:* Notification is abstract and has unimplemented abstract methods (getChannel(), isValidRecipient(), getCost()). You cannot create an object from an abstract class directly; you must instantiate a concrete subclass (SmsNotification, EmailNotification, or PushNotification).

*Why Notification is an abstract class while Schedulable is an interface:*
- Notification represents an *"is-a"* base concept shared by all channels. It stores shared fields (recipient, message), a constructor, getters, and a shared public final String send() method.
- Schedulable represents a *"can-do"* capability supported only by some channels (SmsNotification and EmailNotification, not PushNotification). Making it an interface avoids forcing PushNotification to implement scheduling.

## AI Tool Usage Statement

I used an AI assistant (Gemini) step by step to guide me through setting up VS Code, structuring my Java classes and tests, troubleshooting IDE errors, and reviewing my README explanations. I wrote/assembled, saved, and ran all four programs myself in VS Code.