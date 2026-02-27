package healthcare.main;

import healthcare.enums.Gender;
import healthcare.model.Patient;
import healthcare.service.PatientService;
import healthcare.service.PatientServiceImpl;

public class HealthcarePortalApp {

    public static void main(String[] args) {

        Patient patient = new Patient(
                301,
                "Nivashini",
                19,
                Gender.FEMALE
        );

        PatientService service = new PatientServiceImpl();
        service.registerPatient(patient);
        service.displayPatient();
    }
}
