package service;

import java.util.ArrayList;
import model.Owner;

/** Service class managing CRUD operations for Pet Owners. */
public class OwnerService {
    private final ArrayList<Owner> owners = new ArrayList<>();

    public boolean addOwner(Owner owner) {
        if (owner == null || searchOwner(owner.getOwnerId()) != null) return false;
        return owners.add(owner);
    }

    public ArrayList<Owner> getAllOwners() { return owners; }

    public Owner searchOwner(String ownerId) {
        if (ownerId == null) return null;
        String key = ownerId.trim();
        for (Owner o : owners) if (o.getOwnerId().equalsIgnoreCase(key)) return o;
        return null;
    }

    public boolean updateOwner(String ownerId, String name, String phone, String email, String address) {
        Owner o = searchOwner(ownerId);
        if (o == null) return false;
        o.setName(name); o.setPhone(phone); o.setEmail(email); o.setAddress(address);
        return true;
    }

    public boolean deleteOwner(String ownerId) {
        Owner o = searchOwner(ownerId);
        return o != null && owners.remove(o);
    }
}
