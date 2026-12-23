package service;

import java.util.ArrayList;
import model.Vaccination;

/** Service class managing CRUD operations for Vaccination records. */
public class VaccinationService {
    private final ArrayList<Vaccination> vaccinations = new ArrayList<>();
    private final PetService petService;

    public VaccinationService(PetService petService) { this.petService = petService; }

    public boolean addVaccination(Vaccination vac) {
        if (vac == null || searchVaccination(vac.getVaccineId()) != null || petService.searchPet(vac.getPetId()) == null)
            return false;
        return vaccinations.add(vac);
    }

    public ArrayList<Vaccination> getAllVaccinations() { return vaccinations; }

    public Vaccination searchVaccination(String vaccineId) {
        if (vaccineId == null) return null;
        String key = vaccineId.trim();
        for (Vaccination v : vaccinations) if (v.getVaccineId().equalsIgnoreCase(key)) return v;
        return null;
    }

    public boolean updateVaccination(String vaccineId, String petId, String vaccineName,
                                     String vaccinationDate, String nextDueDate) {
        Vaccination v = searchVaccination(vaccineId);
        if (v == null || petService.searchPet(petId) == null) return false;
        v.setPetId(petId); v.setVaccineName(vaccineName);
        v.setVaccinationDate(vaccinationDate); v.setNextDueDate(nextDueDate);
        return true;
    }

    public boolean deleteVaccination(String vaccineId) {
        Vaccination v = searchVaccination(vaccineId);
        return v != null && vaccinations.remove(v);
    }
}
