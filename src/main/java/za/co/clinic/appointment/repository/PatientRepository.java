
package za.co.clinic.appointment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.co.clinic.appointment.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

}
