package healthcare.model;

import healthcare.enums.Gender;

public class Patient {
    private int patientId;
    private String name;
    private int age;
    private Gender gender;

    public Patient(int patientId, String name, int age, Gender gender) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }
}
