package service;

import java.util.ArrayList;
import model.Pet;

/**
 * Service class managing CRUD operations for Pets using an ArrayList.
 * Enforces unique Pet IDs and valid Owner ID references.
 */
public class PetService {
    private ArrayList<Pet> pets = new ArrayList<>();
    private OwnerService ownerService;

    /**
     * Constructs PetService with an OwnerService reference to validate owner existence.
     *
     * @param ownerService Service managing owners
     */
    public PetService(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    /**
     * Adds a new pet if Pet ID is unique and the referenced Owner ID exists.
     *
     * @param pet Pet object to register
     * @return true if added successfully, false if Pet ID already exists or Owner ID is invalid
     */
    public boolean addPet(Pet pet) {
        if (pet == null || searchPet(pet.getPetId()) != null) {
            return false;
        }
        if (ownerService.searchOwner(pet.getOwnerId()) == null) {
            return false;
        }
        pets.add(pet);
        return true;
    }

    /**
     * Returns all registered pets.
     *
     * @return ArrayList of Pet objects
     */
    public ArrayList<Pet> getAllPets() {
        return pets;
    }

    /**
     * Searches for a pet by Pet ID (case-insensitive).
     *
     * @param petId Pet ID to search
     * @return Matching Pet object, or null if not found
     */
    public Pet searchPet(String petId) {
        if (petId == null) {
            return null;
        }
        for (Pet pet : pets) {
            if (pet.getPetId().equalsIgnoreCase(petId.trim())) {
                return pet;
            }
        }
        return null;
    }

    /**
     * Updates an existing pet's information after validating that the Owner ID exists.
     *
     * @param petId   Pet ID to locate
     * @param petName Updated pet name
     * @param species Updated species
     * @param breed   Updated breed
     * @param age     Updated age
     * @param gender  Updated gender
     * @param ownerId Updated owner ID
     * @return true if updated successfully, false if pet or owner does not exist
     */
    public boolean updatePet(String petId, String petName, String species, String breed,
                             int age, String gender, String ownerId) {
        Pet pet = searchPet(petId);
        if (pet == null || ownerService.searchOwner(ownerId) == null) {
            return false;
        }
        pet.setPetName(petName);
        pet.setSpecies(species);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setGender(gender);
        pet.setOwnerId(ownerId);
        return true;
    }

    /**
     * Deletes a pet by Pet ID.
     *
     * @param petId Pet ID to delete
     * @return true if deleted successfully, false if pet not found
     */
    public boolean deletePet(String petId) {
        Pet pet = searchPet(petId);
        if (pet != null) {
            pets.remove(pet);
            return true;
        }
        return false;
    }

    /**
     * Retrieves all pets belonging to a specific owner.
     *
     * @param ownerId Owner ID to filter by
     * @return ArrayList of matching Pet objects
     */
    public ArrayList<Pet> getPetsByOwner(String ownerId) {
        ArrayList<Pet> result = new ArrayList<>();
        if (ownerId == null) {
            return result;
        }
        for (Pet pet : pets) {
            if (pet.getOwnerId().equalsIgnoreCase(ownerId.trim())) {
                result.add(pet);
            }
        }
        return result;
    }
}
