package za.co.clinic.appointment.controller;

import org.springframework.web.bind.annotation.RestController;

import za.co.clinic.appointment.service.PatientService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import za.co.clinic.appointment.entity.Patient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

      private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;

}
@GetMapping
public List<Patient> getAllPatients() {
    return patientService.getAllPatients();
}
@PostMapping
public Patient registerPatient(@Valid @RequestBody Patient patient) {
    return patientService.savePatient(patient);
}
@DeleteMapping("/{id}")
public void deletePatient(@PathVariable Long id) {
    patientService.deletePatient(id);
}
@GetMapping("/{id}")
public Patient getPatientById(@PathVariable Long id) {
    return patientService.getPatientById(id);
}
@PutMapping("/{id}")
public Patient updatePatient(
        @PathVariable Long id,
        @Valid @RequestBody Patient patient) {

    return patientService.updatePatient(id, patient);
}
}