package Hotel;

import Hotel.Service.BookingManager;
import Hotel.UI.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        BookingManager manager = new BookingManager();
        ConsoleUI ui = new ConsoleUI(manager);
        UI.run();
    }
}
