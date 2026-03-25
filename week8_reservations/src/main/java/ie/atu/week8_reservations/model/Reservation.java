package ie.atu.week8_reservations.model;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class Reservation {

    private Long reservationId;

    @NotBlank(message = "Equipment tag is required")
    private String equipmentTag;

    @NotBlank(message = "Student email is required")
    @Email(message = "Email must be valid")
    private String studentEmail;

    @NotNull(message = "Reservation date is required")
    private LocalDate reservationDate;

    @Min(value = 0, message = "Start hour must be between 0 and 23")
    @Max(value = 23, message = "Start hour must be between 0 and 23")
    private int startHour;

    @Min(value = 1, message = "Duration must be between 1 and 24 hours")
    @Max(value = 24, message = "Duration must be between 1 and 24 hours")
    private int durationHours;

    // 🔥 MANUAL GETTERS + SETTERS

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public String getEquipmentTag() {
        return equipmentTag;
    }

    public void setEquipmentTag(String equipmentTag) {
        this.equipmentTag = equipmentTag;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    public int getStartHour() {
        return startHour;
    }

    public void setStartHour(int startHour) {
        this.startHour = startHour;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(int durationHours) {
        this.durationHours = durationHours;
    }
}