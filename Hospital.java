
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Hospital {

    private Map<String, Patient> patients = new HashMap<>();
    private Map<String, Doctor> doctors = new HashMap<>();
    private Map<String, Appointment> appointments = new HashMap<>();

    public void registerPatient(Patient patient) {
        patients.put(patient.getPatientId(), patient);
        System.out.println("Patient registered successfully!");
    }

    public void registerDoctor(Doctor doctor) {
        doctors.put(doctor.getDoctorId(), doctor);
        System.out.println("Doctor registered successfully!");
    }

    public void displayDoctorsBySpecialization(String specialization) {
        boolean found = false;

        System.out.println("\n--- Doctors: " + specialization + " ---");

        for (Doctor doctor : doctors.values()) {
            if (doctor.getSpecialization().equalsIgnoreCase(specialization)) {
                doctor.displayDoctorDetails();
                System.out.println("------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No doctors found for this specialization.");
        }
    }

    public Patient findPatient(String patientId) {
        return patients.get(patientId);
    }

    public Doctor findDoctor(String doctorId) {
        return doctors.get(doctorId);
    }

    public Appointment findAppointment(String appointmentId) {
        return appointments.get(appointmentId);
    }

    public void bookAppointment(
            String appointmentId,
            String patientId,
            String doctorId,
            LocalDateTime dateTime) {

        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);

        if (patient == null) {
            System.out.println("Booking failed: Patient not found!");
            return;
        }

        if (doctor == null) {
            System.out.println("Booking failed: Doctor not found!");
            return;
        }

        if (appointments.containsKey(appointmentId)) {
            System.out.println("Booking failed: Appointment ID already exists!");
            return;
        }

        if (dateTime.isBefore(LocalDateTime.now())) {
            System.out.println("Booking failed: Cannot book an appointment in the past!");
            return;
        }

        for (Appointment existing : appointments.values()) {
            if (existing.getDoctor().getDoctorId().equals(doctorId)
                    && existing.getAppointmentDateTime().equals(dateTime)
                    && existing.getStatus().equals("Booked")) {

                System.out.println("Booking failed: Doctor is already booked at this time!");
                return;
            }
        }

        Appointment appointment = new Appointment(
                appointmentId, patient, doctor, dateTime
        );

        appointments.put(appointmentId, appointment);

        System.out.println("Appointment booked successfully!");
        appointment.displayAppointmentDetails();
    }

    public void rescheduleAppointment(
            String appointmentId,
            LocalDateTime newDateTime) {

        Appointment appointment = appointments.get(appointmentId);

        if (appointment == null) {
            System.out.println("Rescheduling failed: Appointment not found!");
            return;
        }

        if (!appointment.getStatus().equals("Booked")) {
            System.out.println("Rescheduling failed: Only booked appointments can be rescheduled!");
            return;
        }

        if (newDateTime.isBefore(LocalDateTime.now())) {
            System.out.println("Rescheduling failed: Cannot select a past date!");
            return;
        }

        for (Appointment existing : appointments.values()) {
            if (!existing.getAppointmentId().equals(appointmentId)
                    && existing.getDoctor().getDoctorId()
                    .equals(appointment.getDoctor().getDoctorId())
                    && existing.getAppointmentDateTime().equals(newDateTime)
                    && existing.getStatus().equals("Booked")) {

                System.out.println("Rescheduling failed: Doctor is already booked at this time!");
                return;
            }
        }

        LocalDateTime oldDateTime = appointment.getAppointmentDateTime();
        appointment.setAppointmentDateTime(newDateTime);

        System.out.println("Appointment rescheduled successfully!");
        System.out.println("Previous Date and Time: " + oldDateTime);
        System.out.println("New Date and Time: " + newDateTime);
    }

    public void cancelAppointment(
            String appointmentId,
            String cancelledBy,
            String reason) {

        Appointment appointment = appointments.get(appointmentId);

        if (appointment == null) {
            System.out.println("Cancellation failed: Appointment not found!");
            return;
        }

        if (!appointment.getStatus().equals("Booked")) {
            System.out.println("Cancellation failed: Appointment is already cancelled!");
            return;
        }

        if (cancelledBy == null || cancelledBy.trim().isEmpty()
                || reason == null || reason.trim().isEmpty()) {

            System.out.println("Cancellation failed: Please provide who cancelled and the reason!");
            return;
        }

        if (!cancelledBy.equalsIgnoreCase("Patient")
                && !cancelledBy.equalsIgnoreCase("Doctor")) {

            System.out.println("Cancellation failed: Cancelled By must be Patient or Doctor!");
            return;
        }

        appointment.cancelAppointment(cancelledBy.trim(), reason.trim());

        System.out.println("Appointment cancelled successfully!");
        appointment.displayAppointmentDetails();
    }

    public void saveAppointments() {
        List<String> data = new ArrayList<>();

        for (Appointment appointment : appointments.values()) {
            data.add(appointment.toFileString());
        }

        FileManager.saveData("appointments.txt", data);
    }

    public void loadAppointments() {
        List<String> data = FileManager.loadData("appointments.txt");

        for (String line : data) {
            String[] parts = line.split(",", -1);

            if (parts.length != 5 && parts.length != 8) {
                continue;
            }

            Patient patient = patients.get(parts[1]);
            Doctor doctor = doctors.get(parts[2]);

            if (patient == null || doctor == null) {
                continue;
            }

            try {
                LocalDateTime dateTime = LocalDateTime.parse(parts[3]);

                Appointment appointment = new Appointment(
                        parts[0], patient, doctor, dateTime
                );

                appointment.setStatus(parts[4]);

                if (parts.length == 8
                        && parts[4].equals("Cancelled")
                        && !parts[7].isEmpty()) {

                    appointment.restoreCancellationDetails(
                            parts[5],
                            parts[6],
                            LocalDateTime.parse(parts[7])
                    );
                }

                appointments.put(parts[0], appointment);

            } catch (Exception e) {
                System.out.println("Could not load appointment record: " + parts[0]);
            }
        }

        System.out.println("Appointments loaded successfully!");
    }

    public void savePatients() {
        List<String> data = new ArrayList<>();

        for (Patient patient : patients.values()) {
            data.add(patient.toFileString());
        }

        FileManager.saveData("patients.txt", data);
    }

    public void saveDoctors() {
        List<String> data = new ArrayList<>();

        for (Doctor doctor : doctors.values()) {
            data.add(doctor.toFileString());
        }

        FileManager.saveData("doctors.txt", data);
    }

    public void loadPatients() {
        List<String> data = FileManager.loadData("patients.txt");

        for (String line : data) {
            String[] parts = line.split(",", -1);

            if (parts.length != 4) {
                continue;
            }

            try {
                Patient patient = new Patient(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        parts[3]
                );

                patients.put(parts[0], patient);

            } catch (NumberFormatException e) {
                System.out.println("Could not load patient record: " + parts[0]);
            }
        }

        System.out.println("Patients loaded successfully!");
    }

    public void loadDoctors() {
        List<String> data = FileManager.loadData("doctors.txt");

        for (String line : data) {
            String[] parts = line.split(",", -1);

            if (parts.length != 3) {
                continue;
            }

            Doctor doctor = new Doctor(
                    parts[0],
                    parts[1],
                    parts[2]
            );

            doctors.put(parts[0], doctor);
        }

        System.out.println("Doctors loaded successfully!");
    }

    public Map<String, Patient> getPatients() {
        return patients;
    }

    public Map<String, Doctor> getDoctors() {
        return doctors;
    }

    public Map<String, Appointment> getAppointments() {
        return appointments;
    }
}
