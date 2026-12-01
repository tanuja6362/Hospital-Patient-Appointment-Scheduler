public class Patient {

    private String patientId;
    private String name;
    private int age;
    private String phoneNumber;

    public Patient(String patientId, String name, int age, String phoneNumber) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.phoneNumber = phoneNumber;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void displayPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phoneNumber);
    }
    public String toFileString() {
    return patientId + "," + name + "," +
           age + "," + phoneNumber;
}
}