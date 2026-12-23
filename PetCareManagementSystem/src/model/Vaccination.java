package model;

/** Represents a vaccination record for a pet. */
public class Vaccination {
    private String vaccineId, petId, vaccineName, vaccinationDate, nextDueDate;

    public Vaccination(String vaccineId, String petId, String vaccineName,
                       String vaccinationDate, String nextDueDate) {
        this.vaccineId = vaccineId;
        this.petId = petId;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.nextDueDate = nextDueDate;
    }

    public String getVaccineId() { return vaccineId; }
    public void setVaccineId(String vaccineId) { this.vaccineId = vaccineId; }
    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }
    public String getVaccineName() { return vaccineName; }
    public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }
    public String getVaccinationDate() { return vaccinationDate; }
    public void setVaccinationDate(String vaccinationDate) { this.vaccinationDate = vaccinationDate; }
    public String getNextDueDate() { return nextDueDate; }
    public void setNextDueDate(String nextDueDate) { this.nextDueDate = nextDueDate; }

    public void displayVaccinationDetails() {
        System.out.println("Vaccination[" + vaccineId + "] Pet:" + petId + " " + vaccineName
                + " Given:" + vaccinationDate + " Due:" + nextDueDate);
    }
}
