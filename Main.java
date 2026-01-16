import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


public class Main {
    private static final int room_count = 100;
    private static final int fee_per_day = 1000;

    private static HashMap<Integer, Guest> guests = new HashMap<>();

    // An allocation/ checkin is valid for a day.
    // Guest can allocate/ checkin only for that day.
    // A day begins 00:00 ends 23:59
    private static int[] allocated;
    private static int[] checked_in;

    private static int[] room_id;
    private static Room[] rooms;

    public static void main(String[] args) {

        allocated = new int[room_count];
        checked_in = new int[room_count];
        room_id = new int[room_count];
        rooms = new Room[room_count];

        for (int i = 0; i < room_count; i++) {
            Room room = new Room(i + 1);
            rooms[i] = room;
            room_id[i] = room.getNumber();
        }

        for (int i = 0; i < 4; i++) {
            Guest guest = new Guest("Name" + i, "ID", "PN");
            guests.put(guest.getId(), guest);
        }

        get_menu();

    }


    private static void handle_input(int input) {
        switch (input) {
            case 0 -> System.exit(1);
            case 1 -> register();
            case 2 -> view();
            case 3 -> allocate();
            case 4 -> cd_allocation();
            case 5 -> check_in();
            case 6 -> check_out();
            case 7 -> bill_generation();
        }

    }

    private static void get_menu() {
        System.out.println("Welcome to the Grand Kandian Hotel");
        System.out.println();

        System.out.println("1. Register guests");
        System.out.println("2. View available rooms");
        System.out.println("3. Allocate a room for a guest");
        System.out.println("4. Change/Delete room allocation for a guest");
        System.out.println("5. Check-in to a room");
        System.out.println("6. Checkout from a room");
        System.out.println("7. Generate the Bill");
        System.out.println("0. exit");

        System.out.print("Please enter a number : ");
        try (Scanner scanner = new Scanner(System.in)) {
            int input = Integer.parseInt(scanner.nextLine());
            handle_input(input);
        }

    }

    private static void register() {

        System.out.println("Enter details");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            Guest guest = new Guest(name, name, name);
            guests.put(guest.getId(), guest);

            System.out.println("Guest saved successfully!");

            System.out.println(guest.getName());
        }
        get_menu();

    }

    private static void view() {
        System.out.println("Available rooms");
        ArrayList<Integer> available_rooms = new ArrayList<>();

        for (int i = 0; i < room_count; i++) {
            if (allocated[i] == 0 && checked_in[i] == 0) {
                available_rooms.add(room_id[i]);
            }
        }
        System.out.println(available_rooms);
        System.out.println(available_rooms.size() + " rooms are available.");
        get_menu();
    }

    private static void allocate() {
        System.out.println("Allocate");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Guest id:");
            int guest_id = Integer.parseInt(scanner.nextLine());

            System.out.print("Room id:");
            int rm_id = Integer.parseInt(scanner.nextLine());

            int index = -1;
            for (int i = 0; i < room_id.length; i++) {
                if (rm_id == room_id[i]) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("Room DNE");
                return;
            }
            if (allocated[index] == 0) {
                allocated[index] = guest_id;
                System.out.println("Successful");
            } else {
                System.out.println("Failed");
            }
        }
        get_menu();
    }

    private static void check_in() {
        System.out.println("Check in");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Guest id:");
            int guest_id = Integer.parseInt(scanner.nextLine());

            System.out.print("Room id:");
            int rm_id = Integer.parseInt(scanner.nextLine());

            int index = -1;
            for (int i = 0; i < room_id.length; i++) {
                if (rm_id == room_id[i]) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("Room DNE");
                return;
            }
            if (checked_in[index] == 0) {
                checked_in[index] = guest_id;
                System.out.println("Successful");
            } else {
                System.out.println("Failed");
            }
        }
        get_menu();
    }

    private static void check_out() {
        System.out.println("Check out");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Guest id:");
            int guest_id = Integer.parseInt(scanner.nextLine());

            System.out.print("Room id:");
            int rm_id = Integer.parseInt(scanner.nextLine());

            int index = -1;
            for (int i = 0; i < room_id.length; i++) {
                if (rm_id == room_id[i]) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("Room DNE");
                return;
            }
            if (checked_in[index] != 0) {
                checked_in[index] = 0;
                System.out.println("Successful");
            } else {
                System.out.println("Failed");
            }
        }

        get_menu();

    }

    private static void cd_allocation() {
        System.out.println("Change/ Delete allocation");
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Guest id:");
            int guest_id = Integer.parseInt(scanner.nextLine());

            System.out.print("Old Room id:");
            int rm_id = Integer.parseInt(scanner.nextLine());


            System.out.println("Keep id empty to delete.");
            System.out.print("New Room id:");
            String n_id = scanner.nextLine();


        int index = -1;
        for (int i = 0; i < room_id.length; i++) {
            if (rm_id == room_id[i]) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Room DNE");
            return;
        }

        if (allocated[index] != 0) {
            allocated[index] = 0;
            System.out.println("Successful");
        } else {
            System.out.println("Failed");
        }

        if (!n_id.equals("")) {
            int new_id = Integer.parseInt(n_id);

            index = -1;
            for (int i = 0; i < room_id.length; i++) {
                if (new_id == room_id[i]) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println("Room DNE");
                return;
            }
            if (allocated[index] == 0) {
                allocated[index] = guest_id;
                System.out.println("Successful");
            } else {
                System.out.println("Failed");
            }

        }

        get_menu();
        }
    }

    private static void bill_generation() {

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Guest id: ");
            int guest_id = Integer.parseInt(scanner.nextLine());
            System.out.print("Room id: ");
            int rid = Integer.parseInt(scanner.nextLine());

            System.out.print("Days: ");
            int day = Integer.parseInt(scanner.nextLine());

            System.out.print("Additionals: ");
            int add = Integer.parseInt(scanner.nextLine());

            System.out.println();
            System.out.println("                - Bill -                ");
            System.out.println();

            System.out.println("Guest id:       " + guest_id);
            System.out.println("Room id:        " + rid);
            System.out.println("Days:           " + day);
            System.out.println("Payment:        Rs. " + day * fee_per_day + " /=");
            System.out.println("Additionals:     Rs. " + add + " /=");
            System.out.println("Total:          Rs. " + ((day * fee_per_day) + add) + " /=");
            System.out.println();
            System.out.println("                Thank you              ");

            System.out.println();
        }
        get_menu();
    }


}

