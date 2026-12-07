
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        Hospital hospital = new Hospital();

        System.out.println("--- Hospital Appointment Scheduler ---");

        hospital.loadPatients();
        hospital.loadDoctors();
        hospital.loadAppointments();

        // Test past-date validation
        System.out.println("\n--- Testing Past Date Validation ---");

        hospital.bookAppointment(
            "A105",
            "P101",
            "D102",
            LocalDateTime.now().minusDays(1)
        );

        // Test rescheduling
        System.out.println("\n--- Testing Appointment Rescheduling ---");

        hospital.rescheduleAppointment(
            "A102",
            LocalDateTime.now().plusDays(5)
        );

        hospital.saveAppointments();

        // Display all appointments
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