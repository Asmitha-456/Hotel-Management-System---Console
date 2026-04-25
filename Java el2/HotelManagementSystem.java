import java.util.*;

public class HotelManagementSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Room> rooms = new ArrayList<>();
        rooms.add(new SingleRoom(101));
        rooms.add(new SingleRoom(102));
        rooms.add(new DoubleRoom(201));
        rooms.add(new DoubleRoom(202));
        rooms.add(new SuiteRoom(301));
        rooms.add(new SuiteRoom(302));

        BookingService service = new BookingService(rooms);

        int choice = 0;

        while (choice != 5) {
            try {
                System.out.println("\n===== HOTEL MANAGEMENT SYSTEM =====");
                System.out.println("1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Check Out");
                System.out.println("4. View Guests");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        service.viewAvailableRooms();
                        break;
                    case 2:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter Room Number: ");
                        int roomNo = sc.nextInt();
                        System.out.print("Enter Days: ");
                        int days = sc.nextInt();
                        sc.nextLine();

                        Guest guest = new Guest(name, phone, roomNo, days);
                        service.bookRoom(roomNo, guest);
                        break;
                    case 3:
                        System.out.print("Enter Room Number: ");
                        int r = sc.nextInt();
                        sc.nextLine();
                        service.checkOut(r);
                        break;
                    case 4:
                        service.viewGuests();
                        break;
                    case 5:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }

        sc.close();
    }
}