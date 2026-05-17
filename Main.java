//-Jana Ashraf [24100398]
//-Salma Hamdy [24102145]
//-Hana Hany [24100661]
//-Youssef Mohamed Abdelhafeez [24100474]
//-Marwan Saber [24100451]
//-Youssef Ali Shosha [24100472]

package HotelSystem;
import java.io.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final HotelManagementSystem hm = new HotelManagementSystem();
    private static final GuestBinarySearchTree gst = new GuestBinarySearchTree();
    // File path
    private static final String GUESTS_FILE = "guests.txt";
    private static final String ROOMS_FILE = "rooms.txt";
    private static final String RESERVATIONS_FILE = "reservations.txt";
    private static final String SERVICE_REQUESTS_FILE = "service_requests.txt";
    private static final String BILLING_RECORDS_FILE = "billing_records.txt";

    private static void ensureFilesExist() {
        createIfMissing(GUESTS_FILE);
        createIfMissing(ROOMS_FILE);
        createIfMissing(RESERVATIONS_FILE);
        createIfMissing(SERVICE_REQUESTS_FILE);
        createIfMissing(BILLING_RECORDS_FILE);
    }

    private static void createIfMissing(String fileName) {
        try {
            File f = new File(fileName);
            if (!f.exists()) {
                f.createNewFile();
                System.out.println("Created file: " + f.getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println("Error creating file " + fileName + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ensureFilesExist();
        loadDataFromFiles();

        System.out.println("Welcome to the Nonchalant Hotel  !");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    guestManagement();
                    break;
                case 2:
                    roomManagement();
                    break;
                case 3:
                    reservationManagement();
                    break;
                case 4:
                    serviceManagement();
                    break;
                case 5:
                    billingManagement();
                    break;
                case 6:
                    reportsAndSummary();
                    break;
                case 7:
                    displaySystemSummary();
                    break;
                case 8:
                    running = false;
                    System.out.println("Data saved. Exiting. Goodbye!");
                    saveDataToFiles();
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== Hotel Management System Main Menu ===");
        System.out.println("1. Guest Management");
        System.out.println("2. Room Management");
        System.out.println("3. Reservation Management");
        System.out.println("4. Service Management");
        System.out.println("5. Billing Management");
        System.out.println("6. Reports & Summary");
        System.out.println("7. Display System Summary");
        System.out.println("8. Exit");
        System.out.println("==========================================");
    }

    // ======================= Guest Management Sub-menu =======================
    private static void guestManagement() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Guest Management ===");
            System.out.println("1. Add Guest");
            System.out.println("2. Find Guest");
            System.out.println("3. Update Guest");
            System.out.println("4. Print All Guests");
            System.out.println("5. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    addGuest();
                    break;
                case 2:
                    findGuest();
                    break;
                case 3:
                    updateGuest();
                    break;
                case 4:
                    hm.printAllGuests();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addGuest() {
        System.out.print("Enter Guest ID: ");
        String id = sc.nextLine();
        if (gst.SearchID(id) != null ) {
            System.out.println("Guest ID already exists!");
            return;
        }

        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        Guest g = hm.addGuest(id, name, "", phone, address);

        if (g != null) {
            gst.insert(g);
            saveGuests();
            System.out.println("Guest added successfully!");
        } else {
            System.out.println("Failed to add guest.");
        }
    }

    private static void findGuest() {
        System.out.print("Enter Guest ID: ");
        String id = sc.nextLine();
        Guest guest = hm.findGuestById(id);

        if (guest != null) {
            System.out.println("Guest Details: " + guest.getGuestDetails());
        } else {
            System.out.println("Guest not found.");
        }
    }

    private static void updateGuest() {
        System.out.print("Enter Guest ID to update: ");
        String id = sc.nextLine();

        Guest guest = hm.findGuestById(id);

        if (guest == null) {
            System.out.println("Guest not found.");
            return;
        }

        System.out.print("Enter new Name (" + guest.getName() + "): ");
        String name = sc.nextLine();

        System.out.print("Enter new Phone (" + guest.getContactInfo() + "): ");
        String phone = sc.nextLine();

        System.out.print("Enter new Address (" + guest.getAddress() + "): ");
        String address = sc.nextLine();

        if (!name.isEmpty()) guest.setName(name);
        if (!phone.isEmpty()) guest.setContactInfo(phone);
        if (!address.isEmpty()) guest.setAddress(address);

        System.out.println("Guest updated successfully.");
        saveGuests();
    }

    // ======================= Room Management Sub-menu =======================
    private static void roomManagement() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Room Management ===");
            System.out.println("1. Manage Room (Add/Update/Set Availability)");
            System.out.println("2. Get Available Rooms");
            System.out.println("3. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    manageRoom();
                    break;
                case 2:
                    getAvailableRooms();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void manageRoom() {
        System.out.println("Manage Room Options:");
        System.out.println("1. Add Room");
        System.out.println("2. Update Room");
        System.out.println("3. Set Availability");
        System.out.print("Enter sub-choice: ");
        int subChoice = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Enter your choice: ");
            if (sc.hasNextInt()) {
                subChoice = sc.nextInt();
                sc.nextLine();
                valid = true;
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
            }
        }

        switch (subChoice) {
            case 1: {
                System.out.print("Enter Room ID: ");
                String roomId = sc.nextLine();
                System.out.print("Enter Room Type (SINGLE/DOUBLE/SUITE/FAMILY): ");
                String typeStr = sc.nextLine();

                try {
                    Room.RoomType type = Room.RoomType.valueOf(typeStr.toUpperCase());
                    Room room = new Room(roomId, type);
                    hm.manageRoom("add", room);
                    saveRooms();
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid room type.");
                }
                break;
            }
            case 2: {
                System.out.print("Enter Room ID: ");
                String roomId = sc.nextLine();
                System.out.print("Enter New Room Type: ");
                String typeStr = sc.nextLine();

                try {
                    Room.RoomType type = Room.RoomType.valueOf(typeStr.toUpperCase());
                    Room room = new Room(roomId, type);
                    hm.manageRoom("update", room);
                    saveRooms();
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid room type.");
                }
                break;
            }
            case 3: {
                System.out.print("Enter Room ID: ");
                String roomId = sc.nextLine();
                System.out.print("Is Available (true/false): ");
                boolean available = Boolean.parseBoolean(sc.nextLine());
                hm.manageRoom("set_availability", null, roomId, String.valueOf(available));
                saveRooms();
                break;
            }
            default:
                System.out.println("Invalid sub-choice.");
        }
    }

    private static void getAvailableRooms() {
        System.out.print("Enter Room Type: ");
        String type = sc.nextLine();

        List<Room> rooms = hm.getAvailableRooms(type);
        System.out.println("Available Rooms: " + rooms.size());
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // ======================= Reservation Management Sub-menu =======================
    private static void reservationManagement() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Reservation Management ===");
            System.out.println("1. Make Reservation");
            System.out.println("2. Cancel Reservation");
            System.out.println("3. Show Reservation Details");
            System.out.println("4. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    makeReservation();
                    break;
                case 2:
                    cancelReservation();
                    break;
                case 3:
                    showReservationDetails();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void makeReservation() {
        System.out.print("Enter Guest ID: ");
        String guestId = sc.nextLine().trim();

        System.out.print("Enter Room ID: ");
        String roomId = sc.nextLine().trim();

        System.out.print("Enter Check-in Date (dd/MM/yyyy): ");
        String checkInStr = sc.nextLine().trim();

        System.out.print("Enter Check-out Date (dd/MM/yyyy): ");
        String checkOutStr = sc.nextLine().trim();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.ENGLISH);

        try {
            LocalDate checkIn = LocalDate.parse(checkInStr, formatter);
            LocalDate checkOut = LocalDate.parse(checkOutStr, formatter);

            Reservation res = hm.makeReservation(guestId, roomId, checkIn, checkOut);
            if (res != null) {
                saveReservations();

                long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
                if (nights <= 0) nights = 1;

                Room room = hm.findRoomByNumber(roomId);
                double totalAmount = nights * room.getPricePerNight();

                Billing bill = new Billing(guestId, res.getReservationID(), totalAmount, new ArrayList<>(), false);
                hm.getBillingRecords().add(bill);
                saveBillingRecords();

                System.out.println("Reservation made successfully. Total to pay: $" + totalAmount);
            } else {
                System.out.println("Failed to make reservation. Check Guest ID, Room ID, or availability.");
            }

        } catch (Exception e) {
            System.out.println("Invalid date format. Please use dd/MM/yyyy.");
        }
    }


    private static void cancelReservation() {
        System.out.print("Enter Reservation ID: ");
        String resId = sc.nextLine().trim();

        if (hm.cancelReservation(resId))
            saveReservations();
    }

    private static void showReservationDetails() {
        while (true) {
            System.out.print("Enter Reservation ID (or type 'exit' to cancel): ");
            String resId = sc.nextLine().trim();

            if (resId.equalsIgnoreCase("exit")) {
                break;
            }

            Reservation res = hm.findReservationById(resId);
            if (res != null) {
                System.out.println("Reservation Details:");
                System.out.println("Guest ID: " + res.getGuestID());
                System.out.println("Room ID: " + res.getRoomID());
                System.out.println("Check-in: " + hm.formatReservationDate(res.getCheckInDate()));
                System.out.println("Check-out: " + hm.formatReservationDate(res.getCheckOutDate()));
                System.out.println("Status: " + res.getStatus());
                System.out.println("Invoice Generated At: " + hm.getFormattedTimestamp());
                break;
            } else {
                System.out.println("Reservation not found. Please try again.");
            }
        }
    }

    // ======================= Service Management Sub-menu =======================
    private static void serviceManagement() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Service Management ===");
            System.out.println("1. Create Service Request");
            System.out.println("2. Complete Service Request");
            System.out.println("3. Update Service Request Status");
            System.out.println("4. Show Service Requests by Guest");
            System.out.println("5. Show Service Request Details");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    createServiceRequest();
                    break;
                case 2:
                    completeServiceRequest();
                    break;
                case 3:
                    updateServiceRequestStatus();
                    break;
                case 4:
                    showRequestsByGuest();
                    break;
                case 5:
                    showServiceRequestDetails();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void createServiceRequest() {
        System.out.print("Enter Guest ID: ");
        String guestId = sc.nextLine();

        System.out.print("Enter Service Type: ");
        String serviceType = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        ServiceRequest sr = hm.createServiceRequest(guestId, serviceType, description);
        if (sr != null) saveServiceRequests();
    }

    private static void completeServiceRequest() {
        System.out.print("Enter Service Request ID: ");
        String reqId = sc.nextLine();

        if (hm.completeServiceRequest(reqId))
            saveServiceRequests();
    }

    private static void updateServiceRequestStatus() {
        System.out.print("Enter Service Request ID: ");
        String reqID = sc.nextLine().trim();

        ServiceRequest sr = ServiceRequest.findRequestById(reqID);
        if (sr == null) {
            System.out.println("Service request not found.");
            return;
        }

        System.out.print("Enter new status (Pending/Completed/etc): ");
        String newStatus = sc.nextLine().trim();

        sr.updateRequestStatus(newStatus);
        saveServiceRequests();
    }

    private static void showRequestsByGuest() {
        System.out.print("Enter Guest ID: ");
        String guestID = sc.nextLine().trim();

        List<ServiceRequest> requests = ServiceRequest.getRequestsByGuest(guestID);
        if (requests.isEmpty()) {
            System.out.println("No service requests found for guest " + guestID);
            return;
        }

        System.out.println("\n=== Service Requests for Guest " + guestID + " ===");
        for (ServiceRequest sr : requests) {
            System.out.println("Request ID: " + sr.getRequestID() +
                    ", Type: " + sr.getServiceType() +
                    ", Status: " + sr.getStatus() +
                    ", Date: " + hm.formatDate(sr.getRequestDate(), "dd/MM/yyyy"));
        }
    }

    private static void showServiceRequestDetails() {
        while (true) {
            System.out.print("Enter Service Request ID (or type 'exit' to cancel): ");
            String reqId = sc.nextLine().trim();

            if (reqId.equalsIgnoreCase("exit")) {
                break;
            }

            ServiceRequest sr = hm.findServiceRequestById(reqId);
            if (sr != null) {
                System.out.println("Service Request Details:");
                System.out.println("Guest ID: " + sr.getGuestID());
                System.out.println("Service Type: " + sr.getServiceType());
                System.out.println("Request Date: " + hm.formatDate(sr.getRequestDate(), "dd/MM/yyyy"));
                System.out.println("Status: " + sr.getStatus());
                break;
            } else {
                System.out.println("Service request not found. Please try again.");
            }
        }
    }

    // ======================= Billing Management Sub-menu =======================
    private static void billingManagement() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Billing Management ===");
            System.out.println("1. Process Payment");
            System.out.println("2. Generate Invoice");
            System.out.println("3. Show All Bills Summary");
            System.out.println("4. Back to Main Menu");


            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    processPayment();
                    break;
                case 2:
                    generateInvoice();
                    break;
                case 3:
                    showAllBillsSummary();
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void showAllBillsSummary() {
        List<Billing> bills = hm.getBillingRecords();
        if (bills.isEmpty()) {
            System.out.println("No billing records available.");
            return;
        }

        System.out.println("\n===== ALL BILLS SUMMARY =====");
        for (Billing bill : bills) {
            System.out.println(bill.generateBillSummary());
            System.out.println("------------------------------");
        }
    }

    private static void processPayment() {
        System.out.print("Enter Reservation ID: ");
        String resId = sc.nextLine().trim();

        Reservation res = hm.findReservationById(resId);
        if (res == null) {
            System.out.println("Reservation not found. Cannot process payment.");
            return;
        }

        System.out.print("Enter Payment Method: ");
        String method = sc.nextLine().trim();

        double amount = getDoubleInput("Enter Amount: ");

        Billing bill = hm.processPayment(resId, method, amount);
        if (bill != null) {
            saveBillingRecords();
            System.out.println("Payment processed and saved successfully.");
        } else {
            System.out.println("Failed to process payment.");
        }
    }



    private static void generateInvoice() {
        System.out.print("Enter Reservation ID: ");
        String resId = sc.nextLine().trim();

        Reservation res = hm.findReservationById(resId);
        if (res == null) {
            System.out.println("Reservation not found. Cannot generate invoice.");
            return;
        }

        Billing bill = hm.generateInvoice(resId);
        if (bill != null) {
            saveBillingRecords();
            System.out.println("Invoice generated and saved successfully.");
        } else {
            System.out.println("Failed to generate invoice.");
        }
    }

    // ======================= Reports & Summary Sub-menu =======================
    private static void reportsAndSummary() {
        boolean back = false;
        while (!back) {
            System.out.println("\n=== Reports & Summary ===");
            System.out.println("1. Generate Reports");
            System.out.println("2. Display System Summary");
            System.out.println("3. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    generateReports();
                    break;
                case 2:
                    displaySystemSummary();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void generateReports() {
        System.out.println("Report Types: occupancy, revenue, guest, service, reservation");
        System.out.print("Enter Report Type: ");
        String type = sc.nextLine();

        if ("reservation".equalsIgnoreCase(type)) {
            System.out.print("Enter Status Filter (or 'All'): ");
            String status = sc.nextLine();
            hm.generateReports(type, status);
        } else {
            hm.generateReports(type);
        }
    }

    private static void displaySystemSummary() {
        System.out.println("\n=== System Summary ===");
        System.out.println("Total Rooms: " + hm.getTotalRoomCount());
        System.out.println("Occupied Rooms: " + hm.getOccupiedRoomCount());
        System.out.println("Available Rooms: " + hm.getAvailableRoomCount());
        System.out.println("Occupancy Rate: " + String.format("%.2f", hm.getOccupancyRate()) + "%");
        System.out.println("Active Reservations: " + hm.getActiveReservationCount());
        System.out.println("Pending Service Requests: " + hm.getPendingServiceCount());
        System.out.println("Total Guests: " + hm.getGuestCount());
        System.out.println("======================");
    }

    // ======================= File I/O =======================
    private static void saveDataToFiles() {
        saveGuests();
        saveRooms();
        saveReservations();
        saveServiceRequests();
        saveBillingRecords();
    }

    private static void loadDataFromFiles() {
        loadGuests();
        loadRooms();

        if (hm.getRoomList().isEmpty()) {
            hm.initializeRooms();
            saveRooms();
        }
        loadReservations();
        loadServiceRequests();
        loadBillingRecords();
    }

    private static void saveGuests() {
        try (PrintWriter writer = new PrintWriter(GUESTS_FILE)) {
            for (Guest guest : hm.getGuestList()) {
                writer.println(guest.getGuestID() + "," + guest.getName() + ",,"
                        + guest.getContactInfo() + "," + guest.getAddress());
            }
            System.out.println("Guests saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving guests: " + e.getMessage());
        }
    }


    private static void saveRooms() {
        try (PrintWriter writer = new PrintWriter(ROOMS_FILE)) {
            for (Room room : hm.getRoomList()) {
                writer.println(room.getRoomID() + ","
                        + room.getRoomType() + ","
                        + room.getCapacity() + ","
                        + room.isAvailable() + ","
                        + room.getPricePerNight());
            }
            System.out.println("Rooms saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }

    private static void saveReservations() {
        try (PrintWriter writer = new PrintWriter(RESERVATIONS_FILE)) {
            for (Reservation res : hm.getReservationList()) {
                writer.println(res.getReservationID().trim() + ","
                        + res.getGuestID().trim() + ","
                        + res.getRoomID().trim() + ","
                        + res.getCheckInDate() + ","
                        + res.getCheckOutDate() + ","
                        + res.getStatus().trim() + ","
                        + res.getTotalAmount());
            }
            System.out.println("Reservations saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving reservations: " + e.getMessage());
        }
    }
    private static void saveServiceRequests() {
        try (PrintWriter writer = new PrintWriter(SERVICE_REQUESTS_FILE)) {
            for (ServiceRequest sr : hm.getServiceRequests()) {
                writer.println(sr.getRequestID() + ","
                        + sr.getGuestID() + ","
                        + sr.getServiceType() + ","
                        + sr.getRequestDate().getTime() + ","
                        + sr.getStatus());
            }
            System.out.println("Service requests saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving service requests: " + e.getMessage());
        }
    }

    private static void saveBillingRecords() {
        try (PrintWriter writer = new PrintWriter(BILLING_RECORDS_FILE)) {
            for (Billing bill : hm.getBillingRecords()) {
                String paymentHistoryStr = String.join(";",
                        bill.getPaymentHistory().stream()
                                .map(String::valueOf)
                                .toList()
                );
                writer.println(bill.getGuestID() + ","
                        + bill.getReservationID() + ","
                        + bill.getTotalAmount() + ","
                        + paymentHistoryStr + ","
                        + bill.getPaymentStatus().equals("Paid"));
            }
            System.out.println("Billing records saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving billing records: " + e.getMessage());
        }
    }

    private static void loadGuests() {
        try (BufferedReader reader = new BufferedReader(new FileReader(GUESTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    hm.addGuest(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    Guest guest = hm.findGuestById(parts[0]);
                    if (guest != null) {
                        gst.insert(guest);
                    }
                }
            }
            System.out.println("Guests loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }
    }
    private static void loadRooms() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    Room.RoomType type = Room.RoomType.valueOf(parts[1]);
                    Room room = new Room(parts[0], type);
                    room.setCapacity(Integer.parseInt(parts[2]));
                    room.setAvailable(Boolean.parseBoolean(parts[3]));
                    room.setPricePerNight(Double.parseDouble(parts[4]));
                    hm.manageRoom("add", room);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        }
    }

    private static void loadReservations() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try (BufferedReader reader = new BufferedReader(new FileReader(RESERVATIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    String reservationID = parts[0].trim();
                    String guestID = parts[1].trim();
                    String roomID = parts[2].trim();
                    LocalDate checkIn = LocalDate.parse(parts[3].trim(), formatter);
                    LocalDate checkOut = LocalDate.parse(parts[4].trim(), formatter);
                    String status = parts[5].trim();
                    double totalAmount = Double.parseDouble(parts[6].trim());

                    Reservation res = new Reservation(reservationID, guestID, roomID, checkIn, checkOut);
                    res.setStatus(status);
                    res.setTotalAmount(totalAmount);
                    hm.getReservationList().add(res);
                }
            }
            for (Reservation r : hm.getReservationList()) {
                System.out.println("Loaded Reservation ID: '" + r.getReservationID() + "'");
            }

        } catch (IOException e) {
            System.out.println("Error loading reservations: " + e.getMessage());
        }
    }

    private static void loadServiceRequests() {
        try (BufferedReader reader = new BufferedReader(new FileReader(SERVICE_REQUESTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    ServiceRequest sr = new ServiceRequest(parts[0], parts[1], parts[2], new java.util.Date(Long.parseLong(parts[3])));
                    sr.setStatus(parts[4]);
                    hm.getServiceRequests().add(sr);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading service requests: " + e.getMessage());
        }
    }

    private static void loadBillingRecords() {
        try (BufferedReader reader = new BufferedReader(new FileReader(BILLING_RECORDS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 5);

                if (parts.length < 5) continue;

                String guestID = parts[0];
                String reservationID = parts[1];
                double totalAmount = Double.parseDouble(parts[2]);

                List<Double> paymentHistory = new ArrayList<>();
                for (String p : parts[3].split(";")) {
                    if (!p.isEmpty()) paymentHistory.add(Double.parseDouble(p));
                }

                boolean isPaid = Boolean.parseBoolean(parts[4]);

                Billing bill = new Billing(
                        guestID,
                        reservationID,
                        totalAmount,
                        paymentHistory,
                        isPaid
                );

                hm.getBillingRecords().add(bill);
            }
        } catch (IOException e) {
            System.out.println("Error loading billing records: " + e.getMessage());
        }
    }


    // ======================= Input Helpers =======================


    private static int getIntInput(String helper) {
        while (true) {
            try {
                System.out.print(helper);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String helper) {
        while (true) {
            try {
                System.out.print(helper);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }


}