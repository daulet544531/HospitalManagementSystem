public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator=1;
    public Person(){
        id=idGenerator++;
        name="Unknown";
        age=0;
    }
    public Person(String name, int age) {
        id =idGenerator++ ;

        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }

        if (age >= 0 && age<=120) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if(name==null || name.trim().isEmpty()){
            return false;
        }
        this.name=name;
        return true;
    }

    public boolean setAge(int age) {
        if(age<0 || age>120){
            return false;
        }
        this.age=age;
        return true;
    }
    @Override
    public String toString() {
        return "ID: " + id + " , Name: " + name + " , Age: " + age;
    }
    public void displayInfo(){
        System.out.println(this);
    }

    String shortLabel() {
        return "#" + id + " " + name;
    }
}
