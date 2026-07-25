package model;

public class Teacher extends User {

    private String specialization;

    public Teacher() {

    }

    public Teacher(String specialization) {
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

}