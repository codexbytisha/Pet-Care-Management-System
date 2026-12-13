package model;

/**
 * Abstract base class representing a person in the Pet Care Management System.
 * Demonstrates Abstraction and Encapsulation.
 */
public abstract class Person {
    private String name;
    private String phone;
    private String email;

    /**
     * Parameterized constructor to initialize common person details.
     *
     * @param name  Full name of the person
     * @param phone Contact phone number
     * @param email Contact email address
     */
    public Person(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Abstract method to display person details.
     * Must be implemented by subclasses (Polymorphism).
     */
    public abstract void displayDetails();
}
