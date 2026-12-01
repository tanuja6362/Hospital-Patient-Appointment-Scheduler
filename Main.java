
public class Main {

    public static void main(String[] args) {

        Hospital hospital = new Hospital();

        System.out.println("--- Hospital Appointment Scheduler ---");

        // Load previously saved data
        hospital.loadPatients();
        hospital.loadDoctors();
        hospital.loadAppointments();

        // Create sample records only for the first run
        if (hospital.getPatients().isEmpty()
                && hospital.getDoctors().isEmpty()) {

            System.out.println("\n--- Creating Sample Data ---");

            Patient p1 = new Patient(
                "P101", "Tanuja", 21, "9876543210"
            );

            Patient p2 = new Patient(
                "P102", "Bhagya", 22, "9876543211"
            );

            Doctor d1 = new Doctor(
                "D101", "Dr. Rahul", "Cardiologist"
            );

            Doctor d2 = new Doctor(
                "D102", "Dr. Priya", "Dermatologist"
            );

            hospital.registerPatient(p1);
            hospital.registerPatient(p2);

            hospital.registerDoctor(d1);
            hospital.registerDoctor(d2);

            hospital.bookAppointment(
                "A101", "P101", "D101",
                java.time.LocalDateTime.of(2026, 12, 6, 11, 30)
            );

            hospital.bookAppointment(
                "A102", "P102", "D102",
                java.time.LocalDateTime.of(2026, 12, 7, 14, 0)
            );

            hospital.savePatients();
            hospital.saveDoctors();
            hospital.saveAppointments();
        }

        // Display all saved appointments
        System.out.println("\n--- All Appointments ---");

        for (Appointment appointment :
                hospital.getAppointments().values()) {

            appointment.displayAppointmentDetails();
            System.out.println("------------------------");
        }

        System.out.println("\nHospital Scheduler Finished.");
        hospital.displayDoctorsBySpecialization("Cardiologist");

        hospital.displayDoctorsBySpecialization("Dermatologist");
        hospital.displayDoctorsBySpecialization("Neurologist");
    }
}
