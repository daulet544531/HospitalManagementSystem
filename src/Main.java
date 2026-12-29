import java.util.Locale;
import java.util.Scanner;
public class Main {
        public static void main(String[] args) {

            Patient p1 = new Patient("Марат", 45, "Грипп", 5000);
            Patient p2 = new Patient("Алина", 19, "Мигрень", 0);
            Patient p3 = new Patient();
            p3.setName("Айша");
            p3.setAge(60);
            p3.setDiagnosis("Давление");
            p3.addCharge(150000);

            Doctor d1 = new Doctor("Yerlan", 50, "Cardiologist", 500000);
            Doctor d2 = new Doctor();
            d2.setName("Dinara");
            d2.setAge(38);
            d2.setSpecialization("Neurologist");
            d2.setSalary(450000);
            Doctor d3 = new Doctor("Daulet", 28, "Dentist", 300000);

            Department dep1 = new Department("Cardiology", new Doctor[]{d1, d2});
            Department dep2 = new Department("Dentistry", new Doctor[]{d3});

            Person[] people = {p1, p2, p3, d1, d2, d3};

            Appointment a1 = new Appointment(p1, d1, "2027-01-11", "09:00", "101");
            Appointment a2 = new Appointment(p2, d2, "2027-02-27", "14:30", "60");
            Appointment a3 = new Appointment(p3, d3, "2027-03-15", "15:00", "15");

            Patient[] patients = {p1, p2, p3};
            Doctor[] doctors = {d1, d2, d3};
            Department[] departments = {dep1, dep2};
            Appointment[] appointments = {a1, a2, a3};
            Scanner scanner = new Scanner(System.in);

            System.out.println("--- All people ---");
            for (Person person : people) {
                person.displayInfo();
            }

            while (true) {
                System.out.println("1-Patients 2-Doctors 3-Departments 4-Appointments 5-Search 6-Charge 7-Pay 0-Exit");
                String choice = scanner.nextLine();

                switch (choice) {
                    case "1":
                        for (Patient p : patients) {
                            p.displayInfo();
                        }
                        break;
                    case "2":
                        for (Doctor d : doctors) {
                            d.displayInfo();
                        }
                        break;
                    case "3":
                        for (Department dep : departments){
                            dep.displayInfo();
                        }
                        break;
                    case "4":
                        for (Appointment a : appointments){
                            a.displayInfo();
                        }
                        break;
                    case "5":
                        System.out.println("Enter ID:");
                        String idText = scanner.nextLine();
                        boolean found = false;

                        for (Person person : people) {
                            if (String.valueOf(person.getId()).equals(idText)) {
                                person.displayInfo();
                                found= true;
                            }
                        }

                        if (!found) {
                            System.out.println("Error: ID not found");
                        }
                        break;
                    case "6": {
                        System.out.println("Enter patient ID:");
                        String patientId = scanner.nextLine();
                        System.out.println("Enter amount:");
                        Scanner input = new Scanner(scanner.nextLine()).useLocale(Locale.US);

                        double amount = -1;
                        if (input.hasNextDouble()) {
                            amount = input.nextDouble();
                        }

                        boolean done = false;
                        for (Patient p : patients) {
                            if (String.valueOf(p.getId()).equals(patientId)) {
                                done = p.addCharge(amount);
                            }
                        }

                        if (done) {
                            System.out.println("Success");
                        } else {
                            System.out.println("Error: operation rejected");
                        }
                        break;
                    }
                    case "7": {
                        System.out.println("Enter patient ID:");
                        String patientId = scanner.nextLine();
                        System.out.println("Enter amount:");
                        Scanner input = new Scanner(scanner.nextLine()).useLocale(Locale.US);

                        double amount = -1;
                        if (input.hasNextDouble()) {
                            amount = input.nextDouble();
                        }

                        boolean done = false;
                        for (Patient p : patients) {
                            if (String.valueOf(p.getId()).equals(patientId)) {
                                done = p.payBill(amount);
                            }
                        }

                        if (done) {
                            System.out.println("Success");
                        } else {
                            System.out.println("Error: operation rejected");
                        }
                        break;
                    }
                    case "8": {
                        System.out.println("Enter doctor ID:");
                        String doctorId = scanner.nextLine();
                        System.out.println("Enter new specialization:");
                        String newSpec = scanner.nextLine();

                        boolean done = false;
                        for (Doctor d : doctors) {
                            if (String.valueOf(d.getId()).equals(doctorId)) {
                                done = d.setSpecialization(newSpec);
                            }
                        }

                        if (done) {
                            System.out.println("Success");
                        } else {
                            System.out.println("Error: operation rejected");
                        }
                        break;
                    }
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Error: wrong choice");
                }
            }
            }
        }