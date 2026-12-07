
package za.co.clinic.appointment.controller;

import org.springframework.web.bind.annotation.*;
import za.co.clinic.appointment.entity.Appointment;
import za.co.clinic.appointment.service.AppointmentService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping
public Appointment createAppointment(
        @Valid @RequestBody Appointment appointment) {

    return appointmentService.saveAppointment(appointment);
}

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }
    @DeleteMapping("/{id}")
public void deleteAppointment(@PathVariable Long id) {
    appointmentService.deleteAppointment(id);
}

@PutMapping("/{id}")
public Appointment updateAppointment(
        @PathVariable("id") Long id,
        @RequestBody Appointment appointment) {

    return appointmentService.updateAppointment(id, appointment);
}
}
