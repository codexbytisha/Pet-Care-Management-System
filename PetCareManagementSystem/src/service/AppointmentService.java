package service;

import java.util.ArrayList;
import model.Appointment;

/** Service class managing CRUD operations for Veterinary Appointments. */
public class AppointmentService {
    private final ArrayList<Appointment> appointments = new ArrayList<>();
    private final PetService petService;
    private final OwnerService ownerService;

    public AppointmentService(PetService petService, OwnerService ownerService) {
        this.petService = petService;
        this.ownerService = ownerService;
    }

    public boolean addAppointment(Appointment app) {
        if (app == null || searchAppointment(app.getAppointmentId()) != null) return false;
        if (petService.searchPet(app.getPetId()) == null || ownerService.searchOwner(app.getOwnerId()) == null)
            return false;
        return appointments.add(app);
    }

    public ArrayList<Appointment> getAllAppointments() { return appointments; }

    public Appointment searchAppointment(String appointmentId) {
        if (appointmentId == null) return null;
        String key = appointmentId.trim();
        for (Appointment a : appointments) if (a.getAppointmentId().equalsIgnoreCase(key)) return a;
        return null;
    }

    public boolean updateAppointment(String appointmentId, String petId, String ownerId,
                                     String doctorName, String date, String time, String reason, String status) {
        Appointment a = searchAppointment(appointmentId);
        if (a == null || petService.searchPet(petId) == null || ownerService.searchOwner(ownerId) == null)
            return false;
        a.setPetId(petId); a.setOwnerId(ownerId); a.setDoctorName(doctorName);
        a.setDate(date); a.setTime(time); a.setReason(reason); a.setStatus(status);
        return true;
    }

    public boolean deleteAppointment(String appointmentId) {
        Appointment a = searchAppointment(appointmentId);
        return a != null && appointments.remove(a);
    }

    public boolean updateStatus(String appointmentId, String status) {
        Appointment a = searchAppointment(appointmentId);
        if (a == null || status == null || status.trim().isEmpty()) return false;
        a.setStatus(status.trim());
        return true;
    }
}
