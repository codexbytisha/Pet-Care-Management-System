package service;

import java.util.ArrayList;
import model.Appointment;

/**
 * Service class managing CRUD operations for Veterinary Appointments using an ArrayList.
 * Ensures unique Appointment IDs and validates associated Pet and Owner records.
 */
public class AppointmentService {
    private ArrayList<Appointment> appointments = new ArrayList<>();
    private PetService petService;
    private OwnerService ownerService;

    /**
     * Constructs AppointmentService with PetService and OwnerService references.
     *
     * @param petService   Service managing pets
     * @param ownerService Service managing owners
     */
    public AppointmentService(PetService petService, OwnerService ownerService) {
        this.petService = petService;
        this.ownerService = ownerService;
    }

    /**
     * Books a new appointment if the Appointment ID is unique and both pet and owner exist.
     *
     * @param appointment Appointment object to add
     * @return true if booked successfully, false otherwise
     */
    public boolean addAppointment(Appointment appointment) {
        if (appointment == null || searchAppointment(appointment.getAppointmentId()) != null) {
            return false;
        }
        if (petService.searchPet(appointment.getPetId()) == null
                || ownerService.searchOwner(appointment.getOwnerId()) == null) {
            return false;
        }
        appointments.add(appointment);
        return true;
    }

    /**
     * Returns all scheduled appointments.
     *
     * @return ArrayList of Appointment objects
     */
    public ArrayList<Appointment> getAllAppointments() {
        return appointments;
    }

    /**
     * Searches for an appointment by Appointment ID (case-insensitive).
     *
     * @param appointmentId Appointment ID to search
     * @return Matching Appointment object, or null if not found
     */
    public Appointment searchAppointment(String appointmentId) {
        if (appointmentId == null) {
            return null;
        }
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentId().equalsIgnoreCase(appointmentId.trim())) {
                return appointment;
            }
        }
        return null;
    }

    /**
     * Updates an existing appointment's details after validating pet and owner existence.
     *
     * @param appointmentId Appointment ID to locate
     * @param petId         Updated pet ID
     * @param ownerId       Updated owner ID
     * @param doctorName    Updated doctor name
     * @param date          Updated appointment date
     * @param time          Updated appointment time
     * @param reason        Updated visit reason
     * @param status        Updated appointment status
     * @return true if updated successfully, false otherwise
     */
    public boolean updateAppointment(String appointmentId, String petId, String ownerId,
                                     String doctorName, String date, String time,
                                     String reason, String status) {
        Appointment appointment = searchAppointment(appointmentId);
        if (appointment == null
                || petService.searchPet(petId) == null
                || ownerService.searchOwner(ownerId) == null) {
            return false;
        }
        appointment.setPetId(petId);
        appointment.setOwnerId(ownerId);
        appointment.setDoctorName(doctorName);
        appointment.setDate(date);
        appointment.setTime(time);
        appointment.setReason(reason);
        appointment.setStatus(status);
        return true;
    }

    /**
     * Deletes an appointment by Appointment ID.
     *
     * @param appointmentId Appointment ID to delete
     * @return true if deleted successfully, false if not found
     */
    public boolean deleteAppointment(String appointmentId) {
        Appointment appointment = searchAppointment(appointmentId);
        if (appointment != null) {
            appointments.remove(appointment);
            return true;
        }
        return false;
    }

    /**
     * Updates only the status of an existing appointment.
     *
     * @param appointmentId Appointment ID to update
     * @param status        New status (e.g., Pending, Completed, Cancelled)
     * @return true if updated successfully, false if appointment not found
     */
    public boolean updateStatus(String appointmentId, String status) {
        Appointment appointment = searchAppointment(appointmentId);
        if (appointment != null && status != null && !status.trim().isEmpty()) {
            appointment.setStatus(status.trim());
            return true;
        }
        return false;
    }
}
