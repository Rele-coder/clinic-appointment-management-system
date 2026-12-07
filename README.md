# Clinic Appointment Management System

A full-stack web application designed to help clinics manage patient information and appointments.

## Technologies Used

- **Backend:** Java, Spring Boot
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript
- **Build Tool:** Maven

## Features

### Patient Management
- Register new patients.
- View registered patients.
- Update patient information.
- Delete patient records.
- Validate patient information.

### Appointment Management
- Book appointments for registered patients.
- View scheduled appointments.
- Edit and reschedule appointments.
- Cancel appointments.
- Prevent duplicate appointment time slots.
- Validate appointment dates.

## Project Structure

- `controller` – Handles incoming API requests.
- `service` – Contains application business logic.
- `repository` – Handles database operations.
- `entity` – Defines patient and appointment data.
- `static` – Contains the frontend files.

## Running the Project Locally

1. Clone this repository.
2. Configure a MySQL database named `appointment_system`.
3. Configure your database connection details in `application.properties`.
4. Run the application using:

   `.\mvnw.cmd spring-boot:run`

5. Open `http://localhost:8080` in your browser.

## Project Status

Currently in development. Further improvements and deployment are planned.

## Author

Rele-coder