public class ConcreteHospitalVisitor implements HospitalVisitor {
    @Override
    public void visitDoctor(Doctor doctor) {
        System.out.println("Doctor " + doctor.getName() + " has salary $" + doctor.getSalary());
    }

    @Override
    public void visitNurse(Nurse nurse) {
        System.out.println("Nurse " + nurse.getName() + " has salary $" + nurse.getSalary());
    }

    @Override
    public void visitPatient(Patient patient) {
        System.out.println("Patient " + patient.getName() + " stayed " + patient.getDaysInHospital() + " days");
    }
}