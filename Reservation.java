package HotelSystem;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Reservation {
    private String reservationID;
    private String guestID;
    private String roomID;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;
    private double totalAmount;
    private LocalDate reservationDate;

    public Reservation(String reservationID, String guestID, String roomID, LocalDate checkInDate,
                       LocalDate checkOutDate) {
        this.reservationID = reservationID;
        this.guestID = guestID;
        this.roomID = roomID;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = "Confirmed";
        this.reservationDate = LocalDate.now();
        this.totalAmount = 0;
    }

    public String getReservationID() {
        return reservationID;
    }

    public String getGuestID() {
        return guestID;
    }

    public void setReservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public void setGuestID(String guestID) {
        this.guestID = guestID;
    }

    public String getRoomID() {
        return roomID;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past");
        }
        this.checkInDate = checkInDate;
    }

    public void setRoomID(String roomID) {
        this.roomID = roomID;
    }

    /////////////////////
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        if (checkOutDate.isBefore(checkInDate)) {
            throw new IllegalArgumentException("Check-out data cannot be before check-in date");
        }
        this.checkOutDate = checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (isValidStatus(status)) {
            this.status = status;
        } else {
            throw new IllegalArgumentException("Invalid status" + status);
        }
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative");
        }
        this.totalAmount = totalAmount;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(LocalDate reservationDate) {
        this.reservationDate = reservationDate;
    }

    private boolean isValidStatus(String status) {
        return status != null && (
                status.equals("Confirmed") || status.equals("Checked-in") || status.equals("Checked-out") || status.equals("Cancelled")
        );
    }

    public double NumberofNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    public double calcTotAmount(double pricePerNight) {
        double nights = NumberofNights();
        this.totalAmount = nights * pricePerNight;
        return this.totalAmount;

    }

    public boolean Active() {
        return "Confirmed".equals(status) || "Checked-in".equals(status);
    }

    public boolean Completed() {
        return "Checked-out".equals(status) || "Cancelled".equals(status);
    }

    public boolean canBeCancelled() {
        return "Confirmed".equals(status) && checkInDate.isAfter(LocalDate.now());
    }

    public boolean Overdue() {
        return "Checked-in".equals(status) && checkOutDate.isBefore(LocalDate.now());
    }


}

