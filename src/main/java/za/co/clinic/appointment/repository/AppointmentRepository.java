package za.co.clinic.appointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.clinic.appointment.entity.Appointment;
import za.co.clinic.appointment.entity.AppointmentStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public interface AppointmentRepository
        extends JpaRepository<Appointment, Long> {

    boolean existsByAppointmentDateAndAppointmentTimeAndStatusNot(
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            AppointmentStatus status
    );

    boolean existsByAppointmentDateAndAppointmentTimeAndIdNotAndStatusNot(
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            Long id,
            AppointmentStatus status
    );
}
