package healthcare.service;

import healthcare.model.Patient;
import healthcare.repository.PatientRepository;

public class PatientServiceImpl implements PatientService {

    private PatientRepository repository = new PatientRepository();

    @Override
    public void registerPatient(Patient patient) {
        if (patient.getAge() <= 0) {
            System.out.println("Invalid age. Registration failed.");
            return;
        }
        repository.save(patient);
        System.out.println("Patient registered successfully.\n");
    }

    @Override
    public void displayPatient() {
        Patient p = repository.findPatient();

        System.out.println("Patient ID : " + p.getPatientId());
        System.out.println("Name       : " + p.getName());
        System.out.println("Age        : " + p.getAge());
        System.out.println("Gender     : " + p.getGender());

        if (p.getAge() >= 60)
            System.out.println("Category   : Senior Patient");
        else
            System.out.println("Category   : General Patient");
    }
}
