package appointment;

import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private String id;
    private String petId;
    private String ownerId;
    private String vetId;

    private LocalDate date;
    private LocalTime time;
    private String status;   //
    private String notes;

    public Appointment(String id, String petId, String ownerId, String vetId,
                       LocalDate date, LocalTime time, String status){
        this.id=id;
        this.petId=petId;
        this.ownerId=ownerId;
        this.vetId=vetId;
        this.date=date;
        this.time=time;
        this.status=status;

    }


    //getter-setter metodları
    public String getId() {
        return id;
    }
    public String getPetId() {
        return petId;
    }
    public String getOwnerId() {
        return ownerId;
    }
    public String getVetId() {
        return vetId;
    }

    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }
    public void setTime(LocalTime time) {
        this.time = time;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

}
