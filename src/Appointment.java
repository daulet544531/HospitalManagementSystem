public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.doctor=doctor;
        this.patient=patient;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println(details);
        doctor.displayInfo();
        patient.displayInfo();
    }
}