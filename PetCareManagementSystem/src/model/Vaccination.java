package model;

/**
 * Represents a vaccination record for a pet.
 */
public class Vaccination {
    private String vaccineId;
    private String petId;
    private String vaccineName;
    private String vaccinationDate;
    private String nextDueDate;

    /**
     * Parameterized constructor to initialize all vaccination attributes.
     *
     * @param vaccineId       Unique vaccination record ID
     * @param petId           Associated pet ID
     * @param vaccineName     Name of the administered vaccine
     * @param vaccinationDate Date vaccine was given (YYYY-MM-DD)
     * @param nextDueDate     Next scheduled booster/due date (YYYY-MM-DD)
     */
    public Vaccination(String vaccineId, String petId, String vaccineName,
                       String vaccinationDate, String nextDueDate) {
        this.vaccineId = vaccineId;
        this.petId = petId;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.nextDueDate = nextDueDate;
    }

    public String getVaccineId() {
        return vaccineId;
    }

    public void setVaccineId(String vaccineId) {
        this.vaccineId = vaccineId;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getVaccinationDate() {
        return vaccinationDate;
    }

    public void setVaccinationDate(String vaccinationDate) {
        this.vaccinationDate = vaccinationDate;
    }

    public String getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(String nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    /**
     * Displays vaccination details to the console.
     */
    public void displayVaccinationDetails() {
        System.out.println("Vaccine ID       : " + vaccineId);
        System.out.println("Pet ID           : " + petId);
        System.out.println("Vaccine Name     : " + vaccineName);
        System.out.println("Vaccination Date : " + vaccinationDate);
        System.out.println("Next Due Date    : " + nextDueDate);
    }
}
