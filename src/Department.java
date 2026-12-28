public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.doctors=doctors;
        this.name=name;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor d : doctors) {
            System.out.println("Doctor " + d.shortLabel());
            d.displayInfo();
        }
    }
}