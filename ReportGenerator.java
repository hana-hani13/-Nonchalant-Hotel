package HotelSystem;

import java.time.LocalDate;
import java.util.*;


public class ReportGenerator{

    public static<T> List<T> mergeSort(List<T> list, Comparator<? super T>comp){
        if (list.size()<=1) return new ArrayList<>(list);

        int mid=list.size()/2;

        List<T> left=mergeSort(list.subList(0,mid),comp);

        List<T> right=mergeSort(list.subList(mid, list.size()),comp);

        return merge(left,right,comp);
    }

    public static <T> List<T> merge(List<T> left,List<T> right,Comparator<? super T>comp){

        List<T> merged=new ArrayList<>();

        int i=0,j=0;

        while (i< left.size()&&j< right.size()){

            if (comp.compare(left.get(i), right.get(j))<=0) {
                merged.add(left.get(i++));

            }else {
                merged.add(right.get(j++));
            }
        }
        while (i< left.size()) merged.add(left.get(i++));
        while(j< right.size()) merged.add(right.get(j++));
        return merged;
    }

    public static List<Reservation> generateReservationReport(List<Reservation> reservations) {
        return mergeSort(reservations,Comparator.comparing(Reservation::getCheckInDate));
    }
    public static List<Reservation> generateReservenuenReport(List<Reservation> reservations){
        return mergeSort(reservations, (a, b) -> Double.compare(b.getTotalAmount(), a.getTotalAmount()));

    }
    public static double generateOccupancyReport(List<Reservation> reservations, List<Room> rooms, LocalDate date) {
        long occupied = reservations.stream()
                .filter(Reservation::Active)
                .filter(r -> !date.isBefore(r.getCheckInDate()) && !date.isAfter(r.getCheckOutDate().minusDays(1)))
                .map(Reservation::getRoomID)
                .distinct()
                .count();
        return rooms.isEmpty() ? 0.0 : (occupied * 100.0 / rooms.size());
    }



}


