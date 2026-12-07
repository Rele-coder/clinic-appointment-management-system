
package za.co.clinic.appointment.service;

import org.springframework.stereotype.Service;
import za.co.clinic.appointment.entity.Patient;
import za.co.clinic.appointment.repository.PatientRepository;
import org.springframework.web.bind.annotation.PutMapping;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient not found"));
    }

    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
    public Patient updatePatient(Long id, Patient updatedPatient) {

    Patient existingPatient = patientRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found"));

    existingPatient.setFirstName(updatedPatient.getFirstName());
    existingPatient.setLastName(updatedPatient.getLastName());
    existingPatient.setPhoneNumber(updatedPatient.getPhoneNumber());
    existingPatient.setEmail(updatedPatient.getEmail());

    return patientRepository.save(existingPatient);
}
}
