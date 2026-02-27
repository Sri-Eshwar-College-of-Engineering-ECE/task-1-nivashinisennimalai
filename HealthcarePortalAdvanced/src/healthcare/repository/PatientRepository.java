package healthcare.repository;

import healthcare.model.Patient;

public class PatientRepository {

    private Patient patient;

    public void save(Patient patient) {
        this.patient = patient;
    }

    public Patient findPatient() {
        return patient;
    }
}
