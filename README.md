# HospitalManagementSystem

## Tests
| Input | Expected result | Actual result |
|---|---|---|
| Create a patient and a doctor | Different IDs | ID 1 and ID 4 |
| Invalid name, age, salary | Default or previous values | Name: Unknown, Age: 0, Salary: 0.0 |
| Balance 5000, charge 2000 | 7000 | Success, balance 7000.0 |
| Pay 3000 out of 7000 | 4000 | Success, balance 4000.0 |
| Pay 5000 out of 4000 | Rejected, 4000 | Rejected, balance 4000.0 |
| Amount 0, -100, Infinity | Rejected, balance unchanged | Rejected, balance 4000.0 |
| Update specialization | Shown in the appointment | Success, the appointment shows: Терапевт |
| Menu options 3 and 4 | Related objects and details | 2 departments and 3 appointments displayed |
| ID 999 or abc in the menu | Error, menu continues | Error message shown, menu continues |
| Menu option 0 | Program exits | Goodbye!, program finished |

## About the project
A console application for hospital management: patients, doctors, departments and appointments. You can search for a person by ID, add charges, pay bills and update a doctor's specialization.

## How to run
1. Open the project in IntelliJ IDEA.
2. Open src/Main.java and click the green triangle.
3. Type a menu number and press Enter.

## Superclasses
Person is the direct superclass of Patient and Doctor.
Object is their indirect superclass.
The toString() method of the Object class is overridden.