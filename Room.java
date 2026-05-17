package HotelSystem;

public class Room {

    public enum RoomType {
        SINGLE(1, 1000.0),
        DOUBLE(2, 1500.0),
        SUITE(4, 3000.0),
        FAMILY(6, 4000.0);

        private final int defaultCapacity;
        private final double defaultPrice;

        RoomType(int defaultCapacity, double defaultPrice) {
            this.defaultCapacity = defaultCapacity;
            this.defaultPrice = defaultPrice;
        }

        public int getDefaultCapacity() {
            return defaultCapacity;
        }

        public double getDefaultPrice() {
            return defaultPrice;
        }

        public static RoomType fromString(String type) {
            try {
                return RoomType.valueOf(type.toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid room type: " + type);
            }
        }
    }

    private String roomID;
    private RoomType roomType;
    private int capacity;
    private boolean isAvailable;
    private double pricePerNight;

    public Room(String roomID, RoomType roomType) {
        setRoomID(roomID);
        setRoomType(roomType);
        setCapacity(roomType.getDefaultCapacity());
        this.pricePerNight = roomType.getDefaultPrice();
        this.isAvailable = true;
    }

    public String getRoomID() {
        return roomID;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    // ---------- Setters ----------
    public void setRoomID(String roomID) {
        if (roomID == null || roomID.trim().isEmpty())
            throw new IllegalArgumentException("Room ID cannot be empty.");
        this.roomID = roomID.trim();
    }

    public void setRoomType(RoomType roomType) {
        if (roomType == null)
            throw new IllegalArgumentException("Room type cannot be null.");
        this.roomType = roomType;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity must be positive.");
        this.capacity = capacity;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight < 0)
            throw new IllegalArgumentException("Price cannot be negative.");
        this.pricePerNight = pricePerNight;
    }

    // ---------- Business Logic ----------
    public boolean assignRoom() {
        if (!isAvailable) return false;
        isAvailable = false;
        return true;
    }

    public void releaseRoom() {
        isAvailable = true;
    }

    public void updateRoomInfo(RoomType roomType, int capacity, double newPrice) {
        setRoomType(roomType);
        setCapacity(capacity);
        setPricePerNight(newPrice);
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomID='" + roomID + '\'' +
                ", roomType=" + roomType +
                ", capacity=" + capacity +
                ", isAvailable=" + isAvailable +
                ", pricePerNight=" + pricePerNight +
                '}';
    }
}
