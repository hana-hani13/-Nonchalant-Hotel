
//-----------Hotel System-------------



package HotelSystem;

import java.util.ArrayList;
import java.util.List;

public class GuestBinarySearchTree {
    private GuestNode root;

    public GuestBinarySearchTree(){
        root=null;
    }

    private GuestNode insertRec(GuestNode root,Guest guest){
        GuestNode GuestFir= new GuestNode(guest);
        if(root== null){
            return GuestFir;
        }
        if(guest.getGuestID().compareTo(root.guest.getGuestID())<0){
            root.left= insertRec(root.left, guest);}
        else if(guest.getGuestID().compareTo(root.guest.getGuestID())>0){
            root.right= insertRec(root.right, guest);
        }else{
            System.out.println(guest.getGuestID()+" already exists!!!");
        }
        return root;
    }
    public void insert(Guest guest){
        root= insertRec(root,guest);
    }

    private Guest SearchIDRec(GuestNode root, String guestID){
        if(root==null){
            return null;
        }
        if(guestID.equals(root.guest.getGuestID())){
            return root.guest;
        }
        if(guestID.compareTo(root.guest.getGuestID())<0){
            return SearchIDRec(root.left, guestID);
        }

        return SearchIDRec(root.right,guestID);

    }

    public Guest SearchID(String guestId){
        return SearchIDRec(root, guestId);
    }

    private GuestNode deleteRec(GuestNode root, String guestID) {
        if (root == null) {
            return null;
        }
        if (guestID.compareTo(root.guest.getGuestID()) < 0) {
            return deleteRec(root.left, guestID);
        }
        if (guestID.compareTo(root.guest.getGuestID()) > 0) {
            return deleteRec(root.right, guestID);
        }
        else{
            if(root.left==null&& root.right==null){
                return null;}
            if(root.left==null){
                return root.right;}
            if(root.right==null){
                return root.left;}

            GuestNode successor= findMin(root.right);
            root.guest= successor.guest;

            root.right= deleteRec(root.right,successor.guest.getGuestID());
        }

        return root;
    }

    private GuestNode findMin(GuestNode node){
        while(node.left !=null){
            node=node.left;
        }
        return node;
    }
    // 1
    public void deleteGuest(String ID) {
        root = deleteRec(root, ID);
    }

    //2
    public Guest registerGuest(String id, String name, String contact, String address){
        Guest alreadyIN= SearchID(id);
        if (alreadyIN != null) {
            System.out.println("The guest already in.. ID: " + id);

        }
        Guest newGuest = new Guest(id, name, contact, address);
        insert(newGuest);
        System.out.println("Guest registered...");
        return newGuest ;


    }
    //3
    public List<Guest> getAllGuestsInOrder() {
        List<Guest> list = new ArrayList<>();
        inOrderTraversal(root, list);
        return list;
    }

    private void inOrderTraversal(GuestNode node, List<Guest> list) {
        if (node != null) {
            inOrderTraversal(node.left, list);
            list.add(node.guest);
            inOrderTraversal(node.right, list);
        }
    }

}


