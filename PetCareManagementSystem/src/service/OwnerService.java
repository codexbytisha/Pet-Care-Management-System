package service;

import java.util.ArrayList;
import model.Owner;

/**
 * Service class managing CRUD operations for Pet Owners using an ArrayList.
 */
public class OwnerService {
    private ArrayList<Owner> owners = new ArrayList<>();

    /**
     * Adds a new owner if the Owner ID does not already exist.
     *
     * @param owner Owner object to add
     * @return true if added successfully, false if duplicate Owner ID exists
     */
    public boolean addOwner(Owner owner) {
        if (owner == null || searchOwner(owner.getOwnerId()) != null) {
            return false;
        }
        owners.add(owner);
        return true;
    }

    /**
     * Returns all registered owners.
     *
     * @return ArrayList of Owner objects
     */
    public ArrayList<Owner> getAllOwners() {
        return owners;
    }

    /**
     * Searches for an owner by Owner ID (case-insensitive).
     *
     * @param ownerId Owner ID to search
     * @return Matching Owner object, or null if not found
     */
    public Owner searchOwner(String ownerId) {
        if (ownerId == null) {
            return null;
        }
        for (Owner owner : owners) {
            if (owner.getOwnerId().equalsIgnoreCase(ownerId.trim())) {
                return owner;
            }
        }
        return null;
    }

    /**
     * Updates an existing owner's details.
     *
     * @param ownerId Owner ID to locate
     * @param name    Updated full name
     * @param phone   Updated phone number
     * @param email   Updated email address
     * @param address Updated residential address
     * @return true if updated successfully, false if owner not found
     */
    public boolean updateOwner(String ownerId, String name, String phone, String email, String address) {
        Owner owner = searchOwner(ownerId);
        if (owner != null) {
            owner.setName(name);
            owner.setPhone(phone);
            owner.setEmail(email);
            owner.setAddress(address);
            return true;
        }
        return false;
    }

    /**
     * Deletes an owner by Owner ID.
     *
     * @param ownerId Owner ID to delete
     * @return true if deleted successfully, false if owner not found
     */
    public boolean deleteOwner(String ownerId) {
        Owner owner = searchOwner(ownerId);
        if (owner != null) {
            owners.remove(owner);
            return true;
        }
        return false;
    }
}
