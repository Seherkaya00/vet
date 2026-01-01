package report;

import appointment.Appointment;
import appointment.AppointmentStatus;
import util.DateUtil;

import java.time.LocalDate;
import java.util.List;

/**
 * WHY:
 * - Günlük klinik raporu
 * - Randevu listesinden filtreleyerek çıktı üretir
 */
public class DailyClinicReport implements Report {

    private final LocalDate date;
    private final List<Appointment> appointments;

    // WHY: Report nesnesi oluşturulurken ihtiyacı olan veriler verilir
    public DailyClinicReport(LocalDate date, List<Appointment> appointments) {
        this.date = date;
        this.appointments = appointments;
    }

    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();

        sb.append("=== GUNLUK KLINIK RAPORU ===\n");
        sb.append("Tarih: ").append(DateUtil.formatDate(date)).append("\n\n");

        int total = 0;
        int cancelled = 0;
        int completed = 0;

        for (Appointment a : appointments) {
            if (!date.equals(a.getDate())) continue;

            total++;

            if (AppointmentStatus.CANCELLED.equals(a.getStatus())) cancelled++;
            else if (AppointmentStatus.COMPLETED.equals(a.getStatus())) completed++;

            sb.append(DateUtil.formatTime(a.getTime())).append(" | ")
                    .append("Vet=").append(a.getVetId()).append(" | ")
                    .append("Pet=").append(a.getPetId()).append(" | ")
                    .append("Durum=").append(a.getStatus())
                    .append("\n");
        }

        sb.append("\nToplam: ").append(total)
                .append("\nTamamlanan: ").append(completed)
                .append("\nIptal: ").append(cancelled);

        return sb.toString();
    }
}
