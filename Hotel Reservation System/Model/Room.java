package Hotel.Model;

import java.io.Serializable;

public class Room implements Serializable {
    private int id;
    private Category category;
    private double price;
    private String description;

    public Room(int id, Category category, double price, String description) {
        this.id = id;
        this.category = category;
        this.price = price;
        this.description = description;
    }

    public int getId() { return id; }
    public Category getCategory() { return category; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "Room " + id + " | " + category + " | ₹" + price + "/night | " + description;
    }
}
