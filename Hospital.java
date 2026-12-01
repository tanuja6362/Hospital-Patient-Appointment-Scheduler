
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;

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

    public void bookAppointment(String appointmentId,
                                String patientId,
                                String doctorId,
                                LocalDateTime dateTime) {

        Patient patient = patients.get(patientId);
        Doctor doctor = doctors.get(doctorId);

        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        if (appointments.containsKey(appointmentId)) {
            System.out.println("Appointment ID already exists!");
            return;
        }

        if (dateTime.isBefore(LocalDateTime.now())) {
            System.out.println("Cannot book an appointment in the past!");
            return;
        }

        for (Appointment appointment : appointments.values()) {

            if (appointment.getDoctor().getDoctorId().equals(doctorId)
                && appointment.getAppointmentDateTime().equals(dateTime)
                && appointment.getStatus().equals("Booked")) {

                System.out.println("Doctor is already booked at this time!");
                return;
            }
        }

        Appointment appointment = new Appointment(
            appointmentId, patient, doctor, dateTime
        );

        appointments.put(appointmentId, appointment);

        System.out.println("Appointment booked successfully!");
    }

public void rescheduleAppointment(
        String appointmentId,
        LocalDateTime newDateTime) {

    Appointment appointment = appointments.get(appointmentId);

    if (appointment == null) {
        System.out.println("Appointment not found!");
        return;
    }

    if (!appointment.getStatus().equals("Booked")) {
        System.out.println("Only booked appointments can be rescheduled!");
        return;
    }

    if (newDateTime.isBefore(LocalDateTime.now())) {
        System.out.println("Cannot reschedule to a past date!");
        return;
    }

    for (Appointment existing : appointments.values()) {

        if (!existing.getAppointmentId().equals(appointmentId)
                && existing.getDoctor().getDoctorId()
                .equals(appointment.getDoctor().getDoctorId())
                && existing.getAppointmentDateTime().equals(newDateTime)
                && existing.getStatus().equals("Booked")) {

            System.out.println("Doctor is already booked at this time!");
            return;
        }
    }

    appointment.setAppointmentDateTime(newDateTime);

    System.out.println("Appointment rescheduled successfully!");
}

public void cancelAppointment(String appointmentId) {

    Appointment appointment = appointments.get(appointmentId);

    if (appointment == null) {
        System.out.println("Appointment not found!");
        return;
    }

    if (!appointment.getStatus().equals("Booked")) {
        System.out.println("Appointment is already cancelled!");
        return;
    }

    appointment.setStatus("Cancelled");

    System.out.println("Appointment cancelled successfully!");
}

public void saveAppointments() {

    java.util.List<String> data = new java.util.ArrayList<>();

    for (Appointment appointment : appointments.values()) {
        data.add(appointment.toFileString());
    }

    FileManager.saveData("appointments.txt", data);
}

public void loadAppointments() {

    java.util.List<String> data =
        FileManager.loadData("appointments.txt");

    for (String line : data) {

        String[] parts = line.split(",");

        if (parts.length != 5) {
            continue;
        }

        Patient patient = patients.get(parts[1]);
        Doctor doctor = doctors.get(parts[2]);

        if (patient == null || doctor == null) {
            continue;
        }

        LocalDateTime dateTime =
            LocalDateTime.parse(parts[3]);

        Appointment appointment = new Appointment(
            parts[0], patient, doctor, dateTime
        );

        appointment.setStatus(parts[4]);

        appointments.put(parts[0], appointment);
    }

    System.out.println("Appointments loaded successfully!");
}
public void savePatients() {

    java.util.List<String> data = new java.util.ArrayList<>();

    for (Patient patient : patients.values()) {
        data.add(patient.toFileString());
    }

    FileManager.saveData("patients.txt", data);
}

public void saveDoctors() {

    java.util.List<String> data = new java.util.ArrayList<>();

    for (Doctor doctor : doctors.values()) {
        data.add(doctor.toFileString());
    }

    FileManager.saveData("doctors.txt", data);
}

public void loadPatients() {

    java.util.List<String> data =
        FileManager.loadData("patients.txt");

    for (String line : data) {

        String[] parts = line.split(",");

        if (parts.length != 4) {
            continue;
        }

        Patient patient = new Patient(
            parts[0],
            parts[1],
            Integer.parseInt(parts[2]),
            parts[3]
        );

        patients.put(parts[0], patient);
    }

    System.out.println("Patients loaded successfully!");
}

public void loadDoctors() {

    java.util.List<String> data =
        FileManager.loadData("doctors.txt");

    for (String line : data) {

        String[] parts = line.split(",");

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
