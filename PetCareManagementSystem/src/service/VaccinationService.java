package service;

import java.util.ArrayList;
import model.Vaccination;

/**
 * Service class managing CRUD operations for Vaccination records using an ArrayList.
 * Ensures unique Vaccine IDs and validates that the associated Pet ID exists.
 */
public class VaccinationService {
    private ArrayList<Vaccination> vaccinations = new ArrayList<>();
    private PetService petService;

    /**
     * Constructs VaccinationService with a PetService reference to validate pet existence.
     *
     * @param petService Service managing pets
     */
    public VaccinationService(PetService petService) {
        this.petService = petService;
    }

    /**
     * Adds a new vaccination record if Vaccine ID is unique and Pet ID exists.
     *
     * @param vaccination Vaccination object to add
     * @return true if added successfully, false if duplicate Vaccine ID or nonexistent Pet ID
     */
    public boolean addVaccination(Vaccination vaccination) {
        if (vaccination == null || searchVaccination(vaccination.getVaccineId()) != null) {
            return false;
        }
        if (petService.searchPet(vaccination.getPetId()) == null) {
            return false;
        }
        vaccinations.add(vaccination);
        return true;
    }

    /**
     * Returns all vaccination records.
     *
     * @return ArrayList of Vaccination objects
     */
    public ArrayList<Vaccination> getAllVaccinations() {
        return vaccinations;
    }

    /**
     * Searches for a vaccination record by Vaccine ID (case-insensitive).
     *
     * @param vaccineId Vaccine ID to search
     * @return Matching Vaccination object, or null if not found
     */
    public Vaccination searchVaccination(String vaccineId) {
        if (vaccineId == null) {
            return null;
        }
        for (Vaccination vaccination : vaccinations) {
            if (vaccination.getVaccineId().equalsIgnoreCase(vaccineId.trim())) {
                return vaccination;
            }
        }
        return null;
    }

    /**
     * Updates an existing vaccination record after validating that the Pet ID exists.
     *
     * @param vaccineId       Vaccine ID to locate
     * @param petId           Updated pet ID
     * @param vaccineName     Updated vaccine name
     * @param vaccinationDate Updated vaccination date
     * @param nextDueDate     Updated next due date
     * @return true if updated successfully, false if record or pet does not exist
     */
    public boolean updateVaccination(String vaccineId, String petId, String vaccineName,
                                     String vaccinationDate, String nextDueDate) {
        Vaccination vaccination = searchVaccination(vaccineId);
        if (vaccination == null || petService.searchPet(petId) == null) {
            return false;
        }
        vaccination.setPetId(petId);
        vaccination.setVaccineName(vaccineName);
        vaccination.setVaccinationDate(vaccinationDate);
        vaccination.setNextDueDate(nextDueDate);
        return true;
    }

    /**
     * Deletes a vaccination record by Vaccine ID.
     *
     * @param vaccineId Vaccine ID to delete
     * @return true if deleted successfully, false if record not found
     */
    public boolean deleteVaccination(String vaccineId) {
        Vaccination vaccination = searchVaccination(vaccineId);
        if (vaccination != null) {
            vaccinations.remove(vaccination);
            return true;
        }
        return false;
    }
}
