import java.util.*;
import java.io.*;

class BookingService implements BookingOperations {

    private List<Room> rooms;
    private List<Guest> guests;
    private final String FILE_NAME = "guests.txt";

    public BookingService(List<Room> rooms) {
        this.rooms = rooms;
        this.guests = new ArrayList<>();
        loadGuestsFromFile();
    }

    public void bookRoom(int roomNumber, Guest guest) {
        try {
            for (Room room : rooms) {
                if (room.getRoomNumber() == roomNumber && !room.isBooked()) {
                    room.bookRoom();
                    guests.add(guest);
                    saveGuestToFile(guest);
                    System.out.println("Room booked successfully!");
                    return;
                }
            }
            System.out.println("Room not available!");
        } catch (Exception e) {
            System.out.println("Error while booking: " + e.getMessage());
        }
    }

    public void checkOut(int roomNumber) {
        try {
            for (Room room : rooms) {
                if (room.getRoomNumber() == roomNumber && room.isBooked()) {
                    room.freeRoom();
                    guests.removeIf(g -> g.getRoomNumber() == roomNumber);
                    rewriteFile();
                    System.out.println("Checked out successfully!");
                    return;
                }
            }
            System.out.println("Invalid room number!");
        } catch (Exception e) {
            System.out.println("Error during checkout: " + e.getMessage());
        }
    }

    public void viewAvailableRooms() {
        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println(room.getRoomNumber() + " - " +
                        room.getRoomType() + " - $" + room.getPricePerDay());
            }
        }
    }

    public void viewGuests() {
        for (Guest g : guests) {
            System.out.println(g.getName() + " | Room " +
                    g.getRoomNumber() + " | Days: " + g.getDaysStayed());
        }
    }

    private void saveGuestToFile(Guest g) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(g.toFileString());
            bw.newLine();
        } catch (IOException e) {
            System.out.println("File write error!");
        }
    }

    private void loadGuestsFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                guests.add(Guest.fromFileString(line));
            }
        } catch (IOException e) {}
    }

    private void rewriteFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Guest g : guests) {
                bw.write(g.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("File rewrite error!");
        }
    }
}