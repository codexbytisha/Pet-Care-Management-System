package model;

/** Represents a pet owner, extending Person (Inheritance & Polymorphism). */
public class Owner extends Person {
    private String ownerId, address;

    public Owner(String ownerId, String name, String phone, String email, String address) {
        super(name, phone, email);
        this.ownerId = ownerId;
        this.address = address;
    }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    @Override
    public void displayDetails() {
        System.out.println("Owner[" + ownerId + "] " + getName() + " | " + getPhone()
                + " | " + getEmail() + " | " + address);
    }
}
