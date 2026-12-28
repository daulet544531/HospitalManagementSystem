public class Patient extends Person implements Billable {
    private String diagnosis;
    private double balance;
    public Patient(){
        super();
        diagnosis="Not assigned";
        balance=0;
    }
    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        if(diagnosis!=null && !diagnosis.trim().isEmpty()){
            this.diagnosis=diagnosis;
        }else{
            this.diagnosis="Not assigned";
        }
        if(Double.isFinite(balance) && balance>0){
            this.balance=balance;
        }else{
            this.balance=0;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getBalance() {
        return balance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if(diagnosis==null || diagnosis.trim().isEmpty()){
            return false;
        }
        this.diagnosis=diagnosis;
        return true;
    }
    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public String toString(){
        return "ID: " + id + " , Name: " + getName() + " , Age: " + getAge() + " , Diagnosis: " + diagnosis + " , Balance: " + balance;
    }
    @Override
    public void displayInfo() {
        System.out.println(this);
    }

    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }if (!Double.isFinite(balance+amount)) {
            return false;
        }
        balance = balance + amount;
        return true;
    }
    public boolean payBill(double amount) {
        if (!isValidAmount(amount)|| amount>balance) {
            return false;
        }
        balance = balance - amount;
        return true;
    }
}
