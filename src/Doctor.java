public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (specialization != null && !specialization.trim().isEmpty()) {
            this.specialization = specialization;
        } else {
            this.specialization = "Not assigned";
        }
        if (Double.isFinite(salary) && salary > 0) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public String toString() {
        return "ID: " + id + " , Name: " + getName() + " , Age: " + getAge() + " , Specialization: " + specialization + " , Salary: " + salary;
    }

    @Override
    public void displayInfo() {
        System.out.println(this);
    }
}
