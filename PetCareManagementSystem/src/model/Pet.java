package model;

/**
 * Represents a pet registered in the Pet Care Management System.
 * Demonstrates Encapsulation with private fields and public getters/setters.
 */
public class Pet {
    private String petId;
    private String petName;
    private String species;
    private String breed;
    private int age;
    private String gender;
    private String ownerId;

    /**
     * Parameterized constructor to initialize all pet attributes.
     *
     * @param petId   Unique identifier for the pet
     * @param petName Name of the pet
     * @param species Animal species (e.g., Dog, Cat, Bird)
     * @param breed   Breed of the pet
     * @param age     Age of the pet in years
     * @param gender  Gender of the pet
     * @param ownerId ID of the associated owner
     */
    public Pet(String petId, String petName, String species, String breed, int age, String gender, String ownerId) {
        this.petId = petId;
        this.petName = petName;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.ownerId = ownerId;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    /**
     * Displays pet details to the console.
     */
    public void displayPetDetails() {
        System.out.println("Pet ID   : " + petId);
        System.out.println("Pet Name : " + petName);
        System.out.println("Species  : " + species);
        System.out.println("Breed    : " + breed);
        System.out.println("Age      : " + age);
        System.out.println("Gender   : " + gender);
        System.out.println("Owner ID : " + ownerId);
    }
}
