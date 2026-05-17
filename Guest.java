package HotelSystem;

import java.util.*;
public class Guest {
    private  String guestID;
    private  String name;
    private String contactInfo;
    private  String address;
    private  List<String> bookingHistory;
    private  List<String> paymentHistory;

    public Guest(String id,String name,String ConInfo,String address){
        this.guestID= id;
        this.name= name;
        this.contactInfo= ConInfo;
        this.address=address;
        this.bookingHistory= new ArrayList<>();
        this.paymentHistory= new ArrayList<>();


    }
    public void addPayment(String PaymentInfo){
        paymentHistory.add(PaymentInfo);
    }
    public List<String> getPayment(){
        return paymentHistory;
    }
    public void addBookingInfo(String bookingInfo){
        bookingHistory.add(bookingInfo);
    }
    public List<String> getBooking(){
        return bookingHistory;
    }

    public void setName(String name){
        this.name=name;}

    public void setContactInfo(String contactInfo){
        this.contactInfo= contactInfo;}

    public void setAddress(String address){
        this.address= address;}

    public void setGuestID(String id){
        this.guestID=id;
    }



    public String getGuestID(){return this.guestID; }
    public String getName(){ return this.name;}
    public String getContactInfo(){ return this.contactInfo;}
    public String getAddress(){ return this.address; }

    public void updateContactInfo(String newCon){
        this.contactInfo=newCon;
    }

    public String getGuestDetails(){
        return ("ID: "+this.guestID+" Name: "+this.name+" Contact Info: "+this.contactInfo+" Address: "+this.address+" The Bookings: "+bookingHistory+" The Payments: "+paymentHistory);
    }

}

