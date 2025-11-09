public class Patient implements HospitalElement {
    private String name;
    private int daysInHospital;

    public Patient(String name, int daysInHospital) {
        this.name = name;
        this.daysInHospital = daysInHospital;
    }

    public String getName() {
        return name;
    }

    public int getDaysInHospital() {
        return daysInHospital;
    }

    @Override
    public void accept(HospitalVisitor visitor) {
        visitor.visitPatient(this);
    }
}