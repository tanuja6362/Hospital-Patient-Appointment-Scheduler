# Hospital Patient & Appointment Scheduler

## Project Description
The Hospital Patient & Appointment Scheduler is a Java-based application that helps manage patient details, doctor information, and hospital appointments.

It allows users to register patients, register doctors, book appointments, reschedule appointments, and cancel appointments.

The system also prevents double-booking and saves information in text files so that data remains available even after restarting the application.

## Features
- Patient registration and profile management.
- Doctor registration and directory management.
- Search doctors by medical specialization.
- Book appointments for specific dates and times.
- Reschedule existing appointments.
- Cancel booked appointments.
- Detect and reject conflicting appointments.
- Prevent booking appointments in the past.
- Store patient, doctor, and appointment details in files.
- Load saved data when the application restarts.

## Technologies Used
- Java
- Java Collections (HashMap, List, ArrayList)
- LocalDateTime
- Java NIO.2 File API
- VS Code

## Project Structure
```text
HospitalAppointmentScheduler/
│
├── Main.java
├── Patient.java
├── Doctor.java
├── Appointment.java
├── Hospital.java
├── FileManager.java
│
└── data/
    ├── patients.txt
    ├── doctors.txt
    └── appointments.txt
```

## How to Run the Project

1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

## Appointment Booking Workflow

1. Register a patient with patient details.
2. Register a doctor with their medical specialization.
3. Select the patient and doctor.
4. Choose an appointment date and time.
5. The system checks whether the patient and doctor exist.
6. It checks for past dates and conflicting appointments.
7. If all validations pass, the appointment is booked successfully.
8. Appointment information is saved in text files.

## Data Storage
The application uses text files inside the `data` folder to store patient, doctor, and appointment information.

Saved records are automatically loaded when the application starts again. This ensures that the data is not lost after closing the application.

## Validation and Error Handling
- Prevents duplicate appointment IDs.
- Rejects appointments scheduled in the past.
- Prevents double-booking for the same doctor at the same date and time.
- Checks whether patient and doctor IDs exist.
- Allows cancellation and rescheduling of booked appointments.

## Conclusion
The Hospital Patient & Appointment Scheduler provides a simple way to manage hospital appointments using Java. It demonstrates object-oriented programming, collections, date and time handling, validation, and file-based persistent storage.