package HotelSystem;
import java.util.List;

public class Billing {

    private String guestID;
    private String reservationID;
    private double totalAmount;
    private List<Double> paymentHistory;
    private boolean isPaid;


    public Billing(String guestID, String reservationID, double totalAmount, List<Double> paymentHistory, boolean isPaid) {
        this.guestID = guestID;
        this.reservationID = reservationID;
        this.totalAmount = totalAmount;
        this.paymentHistory = paymentHistory;
        this.isPaid = isPaid;
    }


    public String getReservationID() {
        return reservationID;
    }

    public void generateBill(double amount) {
        totalAmount += amount;
    }

    public double getRemainingAmount() {
        return totalAmount - getTotalPayments();
    }

    public void addPayment(double amount) {
        if (amount > 0) {
            paymentHistory.add(amount);
        }
        if (getRemainingAmount() <= 0) {
            isPaid = true;
        }
    }


    public double getTotalPayments() {
        double sum = 0;
        for (double pay : paymentHistory) {
            sum += pay;
        }
        return sum;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    public boolean isPaid() {
        return isPaid;
    }



    public String getPaymentStatus() {
        return isPaid ? "Paid" : "Pending";
    }

    public List<Double> getPaymentHistory() {
        return paymentHistory;
    }

    public String getGuestID() {
        return guestID;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return "Billing{" +
                "guestID=" + guestID +
                ", reservationID=" + reservationID +
                ", totalAmount=" + totalAmount +
                ", isPaid=" + isPaid +
                ", paymentHistory=" + paymentHistory +
                '}';
    }

    public String generateBillSummary() {
        return "----- BILL SUMMARY -----\n"
                + "Guest ID: " + guestID + "\n"
                + "Reservation ID: " + reservationID + "\n"
                + "Total Charges: " + totalAmount + "\n"
                + "Total Payments: " + getTotalPayments() + "\n"
                + "Remaining: " + getRemainingAmount() + "\n"
                + "Status: " + getPaymentStatus() + "\n";
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    public String getRoomID() { return getRoomID(); }
}