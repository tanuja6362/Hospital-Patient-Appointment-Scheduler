
import java.time.LocalDateTime;

public class Appointment {

    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime appointmentDateTime;
    private String status;

    private String cancelledBy;
    private String cancellationReason;
    private LocalDateTime cancellationDateTime;

    public Appointment(String appointmentId, Patient patient,
                       Doctor doctor, LocalDateTime appointmentDateTime) {

        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.status = "Booked";

        this.cancelledBy = "";
        this.cancellationReason = "";
        this.cancellationDateTime = null;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getStatus() {
        return status;
    }

    public String getCancelledBy() {
        return cancelledBy;
    }

    public String getCancellationReason() {
        return cancellationReason;
    }

    public LocalDateTime getCancellationDateTime() {
        return cancellationDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void cancelAppointment(String cancelledBy, String reason) {

        this.status = "Cancelled";
        this.cancelledBy = cancelledBy;
        this.cancellationReason = reason;
        this.cancellationDateTime = LocalDateTime.now();
    }

    public void displayAppointmentDetails() {

        System.out.println("Appointment ID: " + appointmentId);
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Specialization: " + doctor.getSpecialization());
        System.out.println("Date and Time: " + appointmentDateTime);
        System.out.println("Status: " + status);

        if (status.equals("Cancelled")) {

            if (cancelledBy == null || cancelledBy.isEmpty()
                    || cancellationReason == null || cancellationReason.isEmpty()
                    || cancellationDateTime == null) {

                System.out.println("Cancellation Details: Unavailable (Legacy Record)");

            } else {

                System.out.println("Cancelled By: " + cancelledBy);
                System.out.println("Cancellation Reason: " + cancellationReason);
                System.out.println("Cancellation Date: " + cancellationDateTime);
            }
        }
    }

    public String toFileString() {

        return appointmentId + "," +
               patient.getPatientId() + "," +
               doctor.getDoctorId() + "," +
               appointmentDateTime + "," +
               status + "," +
               cancelledBy + "," +
               cancellationReason + "," +
               (cancellationDateTime == null ? "" : cancellationDateTime);
    }

    public void restoreCancellationDetails(
            String cancelledBy,
            String reason,
            LocalDateTime cancellationDateTime) {

        this.status = "Cancelled";
        this.cancelledBy = cancelledBy;
        this.cancellationReason = reason;
        this.cancellationDateTime = cancellationDateTime;
    }
}
