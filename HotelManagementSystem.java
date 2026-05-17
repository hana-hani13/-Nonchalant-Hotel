package HotelSystem;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class HotelManagementSystem {

    private List<Room> roomList;
    private List<Reservation> reservationList;
    private List<ServiceRequest> serviceRequests;
    private List<Billing> billingRecords;
    //*//
    private GuestBinarySearchTree guestBST = new GuestBinarySearchTree();


    public HotelManagementSystem() {
        this.roomList = new ArrayList<>();
        this.reservationList = new ArrayList<>();
        this.serviceRequests = new ArrayList<>();
        this.billingRecords = new ArrayList<>();
        //initializeRooms();
    }


    public void initializeRooms() {
        roomList.add(new Room("101", Room.RoomType.SINGLE));
        roomList.add(new Room("102", Room.RoomType.SINGLE));
        roomList.add(new Room("103", Room.RoomType.SINGLE));
        roomList.add(new Room("104", Room.RoomType.SINGLE));
        roomList.add(new Room("105", Room.RoomType.SINGLE));
        roomList.add(new Room("106", Room.RoomType.SINGLE));
        roomList.add(new Room("107", Room.RoomType.SINGLE));
        roomList.add(new Room("108", Room.RoomType.SINGLE));
        roomList.add(new Room("109", Room.RoomType.SINGLE));
        roomList.add(new Room("110", Room.RoomType.SINGLE));
        roomList.add(new Room("201", Room.RoomType.DOUBLE));
        roomList.add(new Room("202", Room.RoomType.DOUBLE));
        roomList.add(new Room("203", Room.RoomType.DOUBLE));
        roomList.add(new Room("204", Room.RoomType.DOUBLE));
        roomList.add(new Room("205", Room.RoomType.DOUBLE));
        roomList.add(new Room("206", Room.RoomType.DOUBLE));
        roomList.add(new Room("207", Room.RoomType.DOUBLE));
        roomList.add(new Room("208", Room.RoomType.DOUBLE));
        roomList.add(new Room("209", Room.RoomType.DOUBLE));
        roomList.add(new Room("210", Room.RoomType.DOUBLE));
        roomList.add(new Room("301", Room.RoomType.SUITE));
        roomList.add(new Room("302", Room.RoomType.SUITE));
        roomList.add(new Room("303", Room.RoomType.SUITE));
        roomList.add(new Room("304", Room.RoomType.SUITE));
        roomList.add(new Room("305", Room.RoomType.SUITE));
        roomList.add(new Room("306", Room.RoomType.SUITE));
        roomList.add(new Room("307", Room.RoomType.SUITE));
        roomList.add(new Room("308", Room.RoomType.SUITE));
        roomList.add(new Room("309", Room.RoomType.SUITE));
        roomList.add(new Room("310", Room.RoomType.SUITE));
        roomList.add(new Room("401", Room.RoomType.FAMILY));
        roomList.add(new Room("402", Room.RoomType.FAMILY));
        roomList.add(new Room("403", Room.RoomType.FAMILY));
        roomList.add(new Room("404", Room.RoomType.FAMILY));
        roomList.add(new Room("405", Room.RoomType.FAMILY));

    }
    //new
    public void processPayment(String guestID) {

        Billing bill = billingRecords.stream()
                .filter(b -> b.getGuestID().equals(guestID)) // you need guestID in Billing
                .findFirst()
                .orElse(null);

        if (bill != null) {
            bill.setPaid(true);
        }
    }





    public Guest addGuest(String guestID, String name, String email, String phone, String address) {
        Guest existing = guestBST.SearchID(guestID);
        if (existing != null) {
            System.out.println("Guest with ID " + guestID + " already exists.");
            return existing;
        }
        Guest newGuest = new Guest(guestID, name, phone, address);
        guestBST.insert(newGuest);

        System.out.println("Guest " + name + " added successfully with ID: " + guestID);
        return newGuest;
    }
    //*//
    public Guest findGuestById(String id) {
        return guestBST.SearchID(id);
    }

    //*//
    public void printAllGuests() {
        List<Guest> guests = guestBST.getAllGuestsInOrder();
        System.out.println("\n=== ALL GUESTS (Sorted by ID) ===");
        System.out.println("Total Guests: " + guests.size());
        for (Guest g : guests) {
            System.out.println(g.getGuestDetails());
        }
    }

    public void manageRoom(String operation, Room room, String... params) {
        switch (operation.toLowerCase()) {
            case "add":
                roomList.add(room);
                System.out.println("Room " + room.getRoomID() + " added successfully.");
                break;

            case "update":
                Room existingRoom = findRoomByNumber(room.getRoomID());
                if (existingRoom != null) {
                    existingRoom.setRoomType(room.getRoomType());
                    existingRoom.setPricePerNight(room.getPricePerNight());
                    existingRoom.setAvailable(room.isAvailable());
                    System.out.println("Room " + room.getRoomID() + " updated successfully.");
                } else {
                    System.out.println("Room not found.");
                }
                break;

            case "set_availability":
                Room targetRoom = findRoomByNumber(params[0]);
                if (targetRoom != null) {
                    boolean available = Boolean.parseBoolean(params[1]);
                    targetRoom.setAvailable(available);
                    System.out.println("Room " + params[0] + " availability set to: " + available);
                } else {
                    System.out.println("Room not found.");
                }
                break;

            default:
                System.out.println("Invalid operation: " + operation);
        }
    }

    public Room findRoomByNumber(String roomNumber) {
        for (Room room : roomList) {
            if (room.getRoomID().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }


    public List<Room> getAvailableRooms(String roomType) {
        List<Room> availableRooms = new ArrayList<>();
        try {
            Room.RoomType type = Room.RoomType.valueOf(roomType.toUpperCase());

            for (Room room : roomList) {
                if (room.isAvailable() && room.getRoomType() == type) {
                    availableRooms.add(room);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid room type: " + roomType);
        }
        return availableRooms;
    }
    int countRes=1 ;

    public Reservation makeReservation(String guestID, String roomNumber, LocalDate checkInDate, LocalDate checkOutDate) {
        Guest guest = findGuestById(guestID);
        Room room = findRoomByNumber(roomNumber);

        if (guest == null) {
            System.out.println("Guest not found with ID: " + guestID);
            return null;
        }

        if (room == null) {
            System.out.println("Room not found with number: " + roomNumber);
            return null;
        }

        if (!room.isAvailable()) {
            System.out.println("Room " + roomNumber + " is not available.");
            return null;
        }


        String reservationID = "RES" +countRes++;
        Reservation reservation = new Reservation(reservationID, guestID, roomNumber, checkInDate, checkOutDate);

        reservationList.add(reservation);
        room.setAvailable(false);

        System.out.println("Reservation " + reservationID + " created successfully for guest " + guest.getName());
        return reservation;
    }


    public boolean cancelReservation(String reservationID) {
        Reservation reservation = findReservationById(reservationID);
        if (reservation != null && !"Cancelled".equals(reservation.getStatus())) {
            reservation.setStatus("Cancelled");


            Room room = findRoomByNumber(reservation.getRoomID());
            if (room != null) {
                room.setAvailable(true);
            }

            System.out.println("Reservation " + reservationID + " cancelled successfully.");
            return true;
        }
        System.out.println("Reservation not found or already cancelled.");
        return false;
    }
    int countSr=1 ;
    public ServiceRequest createServiceRequest(String guestID, String serviceType, String description) {
        Guest guest = findGuestById(guestID);
        if (guest == null) {
            System.out.println("Guest not found with ID: " + guestID);
            return null;
        }

        String requestID = "SR" + countSr++;
        ServiceRequest request = new ServiceRequest(requestID, guestID, serviceType, new Date());
        serviceRequests.add(request);

        System.out.println("Service request " + requestID + " created for guest " + guest.getName());
        return request;
    }
    public Reservation findReservationById(String reservationID) {
        for (Reservation reservation : reservationList) {
            if (reservation.getReservationID().equals(reservationID)) {
                return reservation;
            }
        }
        return null;
    }


    public boolean completeServiceRequest(String requestID) {
        ServiceRequest request = findServiceRequestById(requestID);
        if (request != null) {
            request.completeRequest();
            System.out.println("Service request " + requestID + " completed.");
            return true;
        }
        System.out.println("Service request not found.");
        return false;
    }


    public ServiceRequest findServiceRequestById(String requestID) {
        for (ServiceRequest request : serviceRequests) {
            if (request.getRequestID().equals(requestID)) {
                return request;
            }
        }
        return null;
    }
    public Billing processPayment(String reservationID, String paymentMethod, double amount) {
        Reservation reservation = findReservationById(reservationID);
        if (reservation == null) {
            System.out.println("Reservation not found.");
            return null;
        }

        Billing bill = findBillingRecordByReservation(reservationID);

        if (bill == null) {
            Room room = findRoomByNumber(reservation.getRoomID());
            if (room == null) {
                System.out.println("Room not found for this reservation.");
                return null;
            }

            double totalAmount = reservation.calcTotAmount(room.getPricePerNight());

            bill = new Billing(reservation.getGuestID(), reservationID, totalAmount, new ArrayList<>(), false);

            billingRecords.add(bill);
        }

        bill.addPayment(amount);

        double remaining = bill.getRemainingAmount();
        System.out.println("Payment processed successfully. Remaining amount: " + String.format("%.2f", remaining));


        if (bill.isPaid()) {
            reservation.setStatus("Confirmed");
            System.out.println("Reservation status updated to: " + reservation.getStatus());
        }

        return bill;
    }




    public Billing generateInvoice(String reservationID) {
        Reservation reservation = findReservationById(reservationID);
        if (reservation == null) {
            System.out.println("Reservation not found.");
            return null;
        }

        Billing bill = findBillingRecordByReservation(reservationID);
        if (bill == null) {
            System.out.println("No billing record found for this reservation.");
            return null;
        }

        System.out.println("\n=== INVOICE ===");
        System.out.println("Reservation ID: " + reservationID);
        System.out.println("Guest ID: " + reservation.getGuestID());
        System.out.println("Room: " + reservation.getRoomID());
        System.out.println("Check-in: " + reservation.getCheckInDate());
        System.out.println("Check-out: " + reservation.getCheckOutDate());
        System.out.println("Amount: $" + bill.getTotalAmount());
        System.out.println("Status: " + bill.getPaymentStatus());
        System.out.println("================\n");

        return bill;
    }

    public Billing findBillingRecordByReservation(String reservationID) {
        for (Billing bill : billingRecords) {
            if (reservationID.equals(bill.getReservationID())) {
                return bill;
            }
        }
        return null;
    }
    public void generateReports(String reportType, String... params) {
        switch (reportType.toLowerCase()) {
            case "occupancy": {
                LocalDate today = LocalDate.now();
                double occupancy = ReportGenerator.generateOccupancyReport(reservationList, roomList, today);
                System.out.println("===== OCCUPANCY REPORT =====");
                System.out.println("Date: " + today.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
                System.out.println("Occupancy: " + String.format("%.2f", occupancy) + "%");
                break;
            }

            case "revenue": {
                System.out.println("===== REVENUE REPORT =====");

                for (Reservation r : reservationList) {
                    Room room = findRoomByNumber(r.getRoomID());
                    if (room != null) {
                        r.calcTotAmount(room.getPricePerNight()); // حساب المبلغ الكلي للحجز
                    }

                    System.out.println(
                            "Reservation ID: " + r.getReservationID() +
                                    " | Room: " + r.getRoomID() +
                                    " | Guest: " + r.getGuestID() +
                                    " | Total: LE " + String.format("%.2f", r.getTotalAmount()) +
                                    " | Status: " + r.getStatus()
                    );
                }
                break;
            }


            case "guest":
                generateGuestReport();
                break;

            case "service":
                generateServiceReport();
                break;

            case "reservation": {
                List<Reservation> sorted = ReportGenerator.generateReservationReport(reservationList);
                System.out.println("===== RESERVATION REPORT (By Check-In Date) =====");
                for (Reservation r : sorted) {
                    System.out.println(
                            "ID: " + r.getReservationID() +
                                    " | Room: " + r.getRoomID() +
                                    " | Guest: " + r.getGuestID() +
                                    " | Check-In: " + r.getCheckInDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) +
                                    " | Check-Out: " + r.getCheckOutDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) +
                                    " | Status: " + r.getStatus()
                    );
                }
                break;
            }

            default:
                System.out.println("Unknown report type: " + reportType);
        }
    }



    //*//
    private void generateGuestReport() {
        System.out.println("\n=== GUEST REPORT (Sorted by ID) ===");
        List<Guest> sortedGuests = guestBST.getAllGuestsInOrder();
        System.out.println("Total Guests: " + sortedGuests.size());
        for (Guest guest : sortedGuests) {
            System.out.println("ID: " + guest.getGuestID() + ", Name: " + guest.getName());
        }
    }


    private void generateServiceReport() {
        long pendingRequests = serviceRequests.stream()
                .filter(req -> "Pending".equals(req.getStatus()))
                .count();

        System.out.println("=== SERVICE REQUEST REPORT ===");
        System.out.println("Total Service Requests: " + serviceRequests.size());
        System.out.println("Pending Requests: " + pendingRequests);
        System.out.println("Completed Requests: " + (serviceRequests.size() - pendingRequests));
    }

    //*//
    public int getGuestCount() {
        return guestBST.getAllGuestsInOrder().size();
    }

    //*//
    public List<Guest> getGuestList() {
        return guestBST.getAllGuestsInOrder();
    }
    public List<Room> getRoomList() {
        return new ArrayList<>(roomList);
    }
    public List<Reservation> getReservationList() {
        return new ArrayList<>(reservationList);
    }
    public List<ServiceRequest> getServiceRequests() {
        return new ArrayList<>(serviceRequests);
    }
    public List<Billing> getBillingRecords() {
        return new ArrayList<>(billingRecords);


    }
    // ========== ADD THESE MISSING METHODS ==========

    public int getOccupiedRoomCount() {
        int count = 0;
        for (Room room : roomList) {
            if (room != null && !room.isAvailable()) {
                count++;
            }
        }
        return count;
    }


    public int getAvailableRoomCount() {
        int count = 0;
        for (Room room : roomList) {
            if (room != null && room.isAvailable()) {
                count++;
            }
        }
        return count;
    }

    public int getActiveReservationCount() {
        int count = 0;
        for (Reservation reservation : reservationList) {
            if (reservation != null && "Confirmed".equals(reservation.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public int getPendingServiceCount() {
        int count = 0;
        for (ServiceRequest request : serviceRequests) {
            if (request != null && "Pending".equals(request.getStatus())) {
                count++;
            }
        }
        return count;
    }


    public double getOccupancyRate() {
        int totalRooms = roomList.size();
        int occupiedRooms = getOccupiedRoomCount();
        if (totalRooms == 0) {
            return 0.0;
        }
        return (occupiedRooms * 100.0) / totalRooms;
    }


    public String formatDate(Date date, String pattern) {
        if (date == null) {
            return "N/A";
        }
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        return dateFormat.format(date);
    }


    public String getFormattedTimestamp() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dateFormat.format(new Date());
    }


    public String formatReservationDate(LocalDate date) {
        if (date == null) {
            return "N/A";
        }
        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }



    public int getTotalRoomCount() {
        return roomList.size();
    }
}
