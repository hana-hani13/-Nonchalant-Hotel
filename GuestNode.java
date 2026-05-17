package HotelSystem;

public class GuestNode {
    Guest guest;
    GuestNode left;
    GuestNode right;

    public GuestNode(Guest guest){
        this.guest=guest;
        right=left= null;
    }

}

