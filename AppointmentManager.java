package appointment;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class AppointmentManager {
    private Map<String, Appointment> appointments = new HashMap<>();

    //randevu eklemek için kod
    public boolean addAppointment(Appointment a) {
        if (hasConflict(a.getVetId(), a.getDate(), a.getTime())) {
            return false;
        }
        appointments.put(a.getId(), a);
        return true;
    }


    //çakışma kontrolü(private olarak tanımladım çünkü bu kodvdaha çok arkaplan)
    private boolean hasConflict(String vetId, LocalDate date, LocalTime time) {
        for (Appointment a : appointments.values()){
            if (a.getVetId().equals(vetId)
                    && a.getDate().equals(date)
                    && a.getTime().equals(time)
                    && !a.getStatus().equals(AppointmentStatus.CANCELLED)) {
                return true;
            }
        }
        return false;
    }
    //randevu iptal edildiği durumda
    public boolean cancelAppointment(String id) {
        Appointment a = appointments.get(id);
        if (a == null) return false;
        a.setStatus(AppointmentStatus.CANCELLED);
        return true;
    }

    //randevu onaylandığı durumda
    public boolean approveAppointment(String id) {
        Appointment a = appointments.get(id);
        if (a == null) return false;
        a.setStatus(AppointmentStatus.APPROVED);
        return true;
    }
    // gerçekleşen randevu
    public boolean completeAppointment(String id) {
        Appointment a = appointments.get(id);
        if (a == null) return false;
        a.setStatus(AppointmentStatus.COMPLETED);
        return true;
    }
    // randevuları listeliyor
    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments.values());
    }
    // istenilen saat ve gündeki randevuları listeliyor
    public List<Appointment> getAppointmentsByDate(LocalDate date) {
        List<Appointment> list = new ArrayList<>();
        for (Appointment a : appointments.values()) {
            if (a.getDate().equals(date)) {
                list.add(a);
            }
        }
        return list;
    }

}
