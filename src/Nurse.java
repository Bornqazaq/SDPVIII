public class Nurse implements HospitalElement {
    private String name;
    private double salary;

    public Nurse(String name, double salary) {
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
        visitor.visitNurse(this);
    }
}