import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<HospitalElement> elements = List.of(
                new Doctor("Smith", 6000),
                new Nurse("Linda", 4000),
                new Patient("John", 5),
                new Patient("Anna", 3)
        );

        HospitalVisitor visitor = new ConcreteHospitalVisitor();

        for (HospitalElement element : elements) {
            element.accept(visitor);
        }
    }
}