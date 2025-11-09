public interface HospitalVisitor {
    void visitDoctor(Doctor doctor);
    void visitNurse(Nurse nurse);
    void visitPatient(Patient patient);
}