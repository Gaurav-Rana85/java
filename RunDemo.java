class Person {
    protected String name;
    public Person(String name) {
        this.name = name;
    }
    public String info() {
        return "Person: " + name;
    }
}
class Patient extends Person {
    protected int patientId;
    protected MedicalRecord record;
    public Patient(String name, int patientId, MedicalRecord record) {
        super(name);
        this.patientId = patientId;
        this.record = record;
    }
    @Override
    public String info() {
        return "Patient: " + name + ", ID: " + patientId;
    }
    public void showMedicalRecord() {
        record.display();
    }
}
class InPatient extends Patient {
    private int roomNumber;
    public InPatient(String name, int patientId, int roomNumber, MedicalRecord record) {
        super(name, patientId, record);
        this.roomNumber = roomNumber;
    }
    @Override
    public String info() {
        return super.info() + ", Room No: " + roomNumber;
    }
}
class MedicalRecord {
    protected String recordHolder;
    protected String diagnosis;
    public MedicalRecord(String recordHolder, String diagnosis) {
        this.recordHolder = recordHolder;
        this.diagnosis = diagnosis;
    }
    public void display() {
        System.out.println("Record Holder: " + recordHolder + ", Diagnosis: " + diagnosis);
    }
}
class PrescriptionRecord extends MedicalRecord {
    private String medications;
    public PrescriptionRecord(String recordHolder, String diagnosis, String medications) {
        super(recordHolder, diagnosis);
        this.medications = medications;
    }
    @Override
    public void display() {
        System.out.println("Prescription Record: " + recordHolder +
                           ", Diagnosis: " + diagnosis +
                           ", Medications: " + medications);
    }
}
class SurgeryRecord extends MedicalRecord {
    private String surgeryType;
    public SurgeryRecord(String recordHolder, String diagnosis, String surgeryType) {
        super(recordHolder, diagnosis);
        this.surgeryType = surgeryType;
    }
    @Override
    public void display() {
        System.out.println("Surgery Record: " + recordHolder +
                           ", Diagnosis: " + diagnosis +
                           ", Surgery: " + surgeryType);
    }
}
public class RunDemo {
    public static void main(String[] args) {
        MedicalRecord record1 = new PrescriptionRecord("Amit Sharma", "Diabetes", "Insulin, Metformin");
        InPatient patient1 = new InPatient("Amit Sharma", 301, 102, record1);
        MedicalRecord record2 = new SurgeryRecord("Priya Mehta", "Appendicitis", "Appendectomy");
        InPatient patient2 = new InPatient("Priya Mehta", 302, 204, record2);
        System.out.println(patient1.info());
        patient1.showMedicalRecord();
        System.out.println();
        System.out.println(patient2.info());
        patient2.showMedicalRecord();
    }
}
