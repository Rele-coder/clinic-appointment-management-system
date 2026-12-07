
package za.co.clinic.appointment.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import za.co.clinic.appointment.entity.Appointment;
import za.co.clinic.appointment.entity.AppointmentStatus;
import za.co.clinic.appointment.repository.AppointmentRepository;
import za.co.clinic.appointment.repository.PatientRepository;

import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
    }

    // Create an appointment
    public Appointment saveAppointment(Appointment appointment) {

        if (appointment.getPatient() == null ||
                appointment.getPatient().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A patient must be selected"
            );
        }

        Long patientId = appointment.getPatient().getId();

        var patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Patient not found"
                ));

        boolean alreadyBooked =
                appointmentRepository
                        .existsByAppointmentDateAndAppointmentTimeAndStatusNot(
                                appointment.getAppointmentDate(),
                                appointment.getAppointmentTime(),
                                AppointmentStatus.CANCELLED
                        );

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This appointment time is already booked. Please choose another time."
            );
        }

        appointment.setPatient(patient);
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointmentRepository.save(appointment);
    }

    // Retrieve all appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // Cancel an appointment without deleting it
    public void deleteAppointment(Long id) {

        Appointment appointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Appointment not found"
                        ));

        appointment.setStatus(AppointmentStatus.CANCELLED);

        appointmentRepository.save(appointment);
    }

    // Update an appointment
    public Appointment updateAppointment(
            Long id,
            Appointment updatedAppointment) {

        Appointment existingAppointment =
                appointmentRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Appointment not found"
                        ));

        boolean alreadyBooked =
                appointmentRepository
                        .existsByAppointmentDateAndAppointmentTimeAndIdNotAndStatusNot(
                                updatedAppointment.getAppointmentDate(),
                                updatedAppointment.getAppointmentTime(),
                                id,
                                AppointmentStatus.CANCELLED
                        );

        if (alreadyBooked) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "This appointment time is already booked. Please choose another time."
            );
        }

        existingAppointment.setAppointmentDate(
                updatedAppointment.getAppointmentDate()
        );

        existingAppointment.setAppointmentTime(
                updatedAppointment.getAppointmentTime()
        );

        existingAppointment.setReason(
                updatedAppointment.getReason()
        );

        return appointmentRepository.save(existingAppointment);
    }
}
