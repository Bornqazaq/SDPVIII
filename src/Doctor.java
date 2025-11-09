public class Doctor implements HospitalElement {
    private String name;
    private double salary;

    public Doctor(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void accept(HospitalVisitor visitor) {
        visitor.visitDoctor(this);
    }
}