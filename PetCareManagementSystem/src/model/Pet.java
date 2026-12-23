package model;

/** Represents a registered pet in the system. */
public class Pet {
    private String petId, petName, species, breed, gender, ownerId;
    private int age;

    public Pet(String petId, String petName, String species, String breed, int age, String gender, String ownerId) {
        this.petId = petId;
        this.petName = petName;
        this.species = species;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.ownerId = ownerId;
    }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public void displayPetDetails() {
        System.out.println("Pet[" + petId + "] " + petName + " (" + species + ", " + breed
                + ", " + age + "y, " + gender + ") Owner: " + ownerId);
    }
}
