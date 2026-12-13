package model;

/**
 * Represents a pet owner.
 * Demonstrates Inheritance by extending the abstract Person class
 * and Method Overriding for displayDetails().
 */
public class Owner extends Person {
    private String ownerId;
    private String address;

    /**
     * Parameterized constructor initializing Owner attributes and parent Person attributes.
     *
     * @param ownerId Unique identifier for the owner
     * @param name    Owner's full name
     * @param phone   Owner's phone number
     * @param email   Owner's email address
     * @param address Owner's residential address
     */
    public Owner(String ownerId, String name, String phone, String email, String address) {
        super(name, phone, email);
        this.ownerId = ownerId;
        this.address = address;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public void displayDetails() {
        System.out.println("Owner ID : " + ownerId);
        System.out.println("Name     : " + getName());
        System.out.println("Phone    : " + getPhone());
        System.out.println("Email    : " + getEmail());
        System.out.println("Address  : " + address);
    }
}
