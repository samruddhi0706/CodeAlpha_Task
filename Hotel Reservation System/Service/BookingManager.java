package Hotel.Service;

import Hotel.Model.*;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class BookingManager implements Serializable {

    private Map<Integer, Room> rooms = new HashMap<>();
    private Map<Integer, Reservation> reservations = new HashMap<>();
    private int nextRoomId = 100;
    private int nextResId = 1000;

    private final String roomFile = "rooms.dat";
    private final String resFile = "reservations.dat";

    public BookingManager() {
        loadData();
        if (rooms.isEmpty()) loadSampleRooms();
    }

    private void loadSampleRooms() {
        addRoom(new Room(nextRoomId++, Category.STANDARD, 1500, "AC Queen Bed"));
        addRoom(new Room(nextRoomId++, Category.DELUXE, 2500, "King Bed + Balcony"));
        addRoom(new Room(nextRoomId++, Category.SUITE, 4500, "2 Rooms Family Suite"));
        saveData();
    }

    public void addRoom(Room room) {
        rooms.put(room.getId(), room);
    }

    public List<Room> search(Category cat, LocalDate from, LocalDate to) {
        List<Room> result = new ArrayList<>();
        for (Room r : rooms.values()) {
            if (r.getCategory() == cat && isAvailable(r.getId(), from, to)) {
                result.add(r);
            }
        }
        return result;
    }

    public boolean isAvailable(int roomId, LocalDate from, LocalDate to) {
        for (Reservation r : reservations.values()) {
            if (r.getRoomId() == roomId &&
                !(to.isBefore(r.getFrom()) || from.isAfter(r.getTo()))) {
                return false;
            }
        }
        return true;
    }

    public Reservation bookRoom(int roomId, Customer c, LocalDate from, LocalDate to) {
        Room r = rooms.get(roomId);
        if (r == null) return null;

        long days = from.until(to).getDays();
        double total = r.getPrice() * days;

        Reservation res = new Reservation(nextResId++, roomId, c, from, to, total);
        reservations.put(res.getId(), res);

        saveData();
        return res;
    }

    public boolean cancel(int resId) {
        if (reservations.containsKey(resId)) {
            reservations.remove(resId);
            saveData();
            return true;
        }
        return false;
    }

    public Collection<Reservation> getAllReservations() {
        return reservations.values();
    }

    private void saveData() {
        try (ObjectOutputStream out1 = new ObjectOutputStream(new FileOutputStream(roomFile));
             ObjectOutputStream out2 = new ObjectOutputStream(new FileOutputStream(resFile))) {

            out1.writeObject(rooms);
            out2.writeObject(reservations);

        } catch (Exception ignored) {}
    }

    private void loadData() {
        try (ObjectInputStream in1 = new ObjectInputStream(new FileInputStream(roomFile));
             ObjectInputStream in2 = new ObjectInputStream(new FileInputStream(resFile))) {

            rooms = (Map<Integer, Room>) in1.readObject();
            reservations = (Map<Integer, Reservation>) in2.readObject();

        } catch (Exception e) {
            // First run — files not created yet
        }
    }
}
