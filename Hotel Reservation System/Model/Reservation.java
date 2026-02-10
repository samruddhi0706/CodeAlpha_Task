package Hotel.Model;

import java.io.Serializable;
import java.time.LocalDate;

public class Reservation implements Serializable {
    private int id;
    private int roomId;
    private Customer customer;
    private LocalDate from;
    private LocalDate to;
    private double total;

    public Reservation(int id, int roomId, Customer customer, LocalDate from, LocalDate to, double total) {
        this.id = id;
        this.roomId = roomId;
        this.customer = customer;
        this.from = from;
        this.to = to;
        this.total = total;
    }

    public int getId() { return id; }
    public int getRoomId() { return roomId; }
    public Customer getCustomer() { return customer; }
    public LocalDate getFrom() { return from; }
    public LocalDate getTo() { return to; }
    public double getTotal() { return total; }

    @Override
    public String toString() {
        return "Reservation " + id + " | Room " + roomId +
                " | " + from + " to " + to + " | ₹" + total +
                " | " + customer;
    }
}
