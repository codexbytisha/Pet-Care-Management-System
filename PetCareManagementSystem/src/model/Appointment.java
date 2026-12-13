package model;

/**
 * Represents a veterinary appointment scheduled for a pet.
 * Default appointment status is set to "Pending".
 */
public class Appointment {
    private String appointmentId;
    private String petId;
    private String ownerId;
    private String doctorName;
    private String date;
    private String time;
    private String reason;
    private String status;

    /**
     * Parameterized constructor initializing an appointment with default status "Pending".
     *
     * @param appointmentId Unique appointment ID
     * @param petId         Associated pet ID
     * @param ownerId       Associated owner ID
     * @param doctorName    Assigned veterinarian's name
     * @param date          Appointment date (YYYY-MM-DD)
     * @param time          Appointment time
     * @param reason        Reason for the visit
     */
    public Appointment(String appointmentId, String petId, String ownerId,
                       String doctorName, String date, String time, String reason) {
        this(appointmentId, petId, ownerId, doctorName, date, time, reason, "Pending");
    }

    /**
     * Overloaded parameterized constructor allowing an explicit status.
     *
     * @param appointmentId Unique appointment ID
     * @param petId         Associated pet ID
     * @param ownerId       Associated owner ID
     * @param doctorName    Assigned veterinarian's name
     * @param date          Appointment date (YYYY-MM-DD)
     * @param time          Appointment time
     * @param reason        Reason for the visit
     * @param status        Appointment status (defaults to "Pending" if null or blank)
     */
    public Appointment(String appointmentId, String petId, String ownerId,
                       String doctorName, String date, String time, String reason, String status) {
        this.appointmentId = appointmentId;
        this.petId = petId;
        this.ownerId = ownerId;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.reason = reason;
        this.status = (status == null || status.trim().isEmpty()) ? "Pending" : status.trim();
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Displays appointment details to the console.
     */
    public void displayAppointmentDetails() {
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Pet ID         : " + petId);
        System.out.println("Owner ID       : " + ownerId);
        System.out.println("Doctor Name    : " + doctorName);
        System.out.println("Date           : " + date);
        System.out.println("Time           : " + time);
        System.out.println("Reason         : " + reason);
        System.out.println("Status         : " + status);
    }
}
