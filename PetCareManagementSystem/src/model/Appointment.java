package model;

/** Represents a veterinary appointment scheduled for a pet. */
public class Appointment {
    private String appointmentId, petId, ownerId, doctorName, date, time, reason, status;

    public Appointment(String appointmentId, String petId, String ownerId,
                       String doctorName, String date, String time, String reason) {
        this(appointmentId, petId, ownerId, doctorName, date, time, reason, "Pending");
    }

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

    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }
    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }
    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void displayAppointmentDetails() {
        System.out.println("Appointment[" + appointmentId + "] Pet:" + petId + " Owner:" + ownerId
                + " Dr." + doctorName + " " + date + " " + time + " (" + status + ")");
    }
}
