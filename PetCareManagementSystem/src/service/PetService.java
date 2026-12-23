package service;

import java.util.ArrayList;
import model.Pet;

/** Service class managing CRUD operations for Pets with Owner validation. */
public class PetService {
    private final ArrayList<Pet> pets = new ArrayList<>();
    private final OwnerService ownerService;

    public PetService(OwnerService ownerService) { this.ownerService = ownerService; }

    public boolean addPet(Pet pet) {
        if (pet == null || searchPet(pet.getPetId()) != null || ownerService.searchOwner(pet.getOwnerId()) == null)
            return false;
        return pets.add(pet);
    }

    public ArrayList<Pet> getAllPets() { return pets; }

    public Pet searchPet(String petId) {
        if (petId == null) return null;
        String key = petId.trim();
        for (Pet p : pets) if (p.getPetId().equalsIgnoreCase(key)) return p;
        return null;
    }

    public boolean updatePet(String petId, String petName, String species, String breed,
                             int age, String gender, String ownerId) {
        Pet p = searchPet(petId);
        if (p == null || ownerService.searchOwner(ownerId) == null) return false;
        p.setPetName(petName); p.setSpecies(species); p.setBreed(breed);
        p.setAge(age); p.setGender(gender); p.setOwnerId(ownerId);
        return true;
    }

    public boolean deletePet(String petId) {
        Pet p = searchPet(petId);
        return p != null && pets.remove(p);
    }

    public ArrayList<Pet> getPetsByOwner(String ownerId) {
        ArrayList<Pet> result = new ArrayList<>();
        if (ownerId == null) return result;
        String key = ownerId.trim();
        for (Pet p : pets) if (p.getOwnerId().equalsIgnoreCase(key)) result.add(p);
        return result;
    }
}
