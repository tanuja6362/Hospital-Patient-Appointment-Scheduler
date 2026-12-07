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
- Cancel booked appointments with cancellation reasons.
- Record who cancelled an appointment and when it was cancelled.
- Detect and reject conflicting appointments.
- Prevent booking appointments in the past.
- Store patient, doctor, and appointment details in files.
- Load saved data when the application restarts.

## Technologies Used

- Java
- Java Collections (HashMap, Map, List, ArrayList)
- LocalDateTime
- Java NIO.2 File API
- Visual Studio Code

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
├── README.md
├── .gitignore
│
├── data/
│   ├── patients.txt
│   ├── doctors.txt
│   └── appointments.txt
│
└── screenshots/
    └── HospitalScheduler_Output.png
```

## How to Run the Project

1. Install Java JDK 11 or above.
2. Open the project folder in VS Code.
3. Open the terminal.
4. Compile the Java files:

```bash
javac *.java
```

5. Run the application:

```bash
java Main
```

## Appointment Booking Workflow

1. Register a patient with patient details.
2. Register a doctor with their medical specialization.
3. Select the patient and doctor.
4. Choose an appointment date and time.
5. The system checks whether the patient and doctor exist.
6. It checks for duplicate appointment IDs.
7. It checks for past dates and conflicting appointments.
8. If all validations pass, the appointment is booked successfully.
9. Appointment information is saved in text files.

## Appointment Management

- **Booking:** Patients can book appointments with registered doctors.
- **Rescheduling:** Existing booked appointments can be moved to a new date and time.
- **Cancellation:** Patients or doctors can cancel booked appointments by providing a reason.
- **Cancellation Details:** The system stores who cancelled the appointment, the reason, and the cancellation date and time.
- **Conflict Detection:** The system rejects appointments when the same doctor is already booked at the exact same date and time.

## Data Storage

The application uses text files inside the `data` folder to store patient, doctor, and appointment information.

- `patients.txt` stores patient details.
- `doctors.txt` stores doctor details.
- `appointments.txt` stores appointment details, status, and cancellation information.

Saved records are automatically loaded when the application starts again. This ensures that the data remains available after closing and restarting the application.

## Validation and Error Handling

- Prevents duplicate appointment IDs.
- Rejects appointments scheduled in the past.
- Prevents double-booking for the same doctor at the same date and time.
- Checks whether patient and doctor IDs exist.
- Prevents rescheduling of cancelled appointments.
- Allows cancellation only for booked appointments.
- Records cancellation details.

## Sample Testing

The application was tested for the following scenarios:

1. Successful appointment booking.
2. Rejection of appointments scheduled in the past.
3. Detection of conflicting appointments.
4. Successful appointment rescheduling.
5. Appointment cancellation with a reason.
6. Loading saved appointment and cancellation details after restarting the application.
7. Searching doctors by medical specialization.

## Screenshots

The `screenshots` folder contains the application output showing appointment validation, rescheduling, cancellation details, and doctor specialization search.

## Conclusion

The Hospital Patient & Appointment Scheduler provides a simple way to manage hospital appointments using Java. It demonstrates object-oriented programming, collections, date and time handling, validation, and file-based persistent storage.