package report;

import appointment.Appointment;
import util.DateUtil;

import java.util.List;

/**
 * WHY:
 * - Bir hayvanın tüm klinik geçmişini göstermek
 */
public class AnimalHistoryReport implements Report {

    private final String petId;
    private final List<Appointment> appointments;

    public AnimalHistoryReport(String petId, List<Appointment> appointments) {
        this.petId = petId;
        this.appointments = appointments;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== HAYVAN GECMISI ===\n");
        sb.append("Pet ID: ").append(petId).append("\n\n");

        int total = 0;

        for (Appointment a : appointments) {
            if (!petId.equals(a.getPetId())) continue;

            total++;

            sb.append(DateUtil.formatDate(a.getDate())).append(" ")
                    .append(DateUtil.formatTime(a.getTime()))
                    .append(" | Owner=").append(a.getOwnerId())
                    .append(" | Vet=").append(a.getVetId())
                    .append(" | Durum=").append(a.getStatus())
                    .append("\n");
        }

        sb.append("\nToplam ziyaret: ").append(total);
        return sb.toString();
    }
}
