package Hashing_DS;

import java.util.HashMap;
import java.util.Set;

public class FindItinerary_fromTickets {
    public static void findItineraryTicket(String source,String destination) {
        // StatusofItinerary --> Ticket
        HashMap<String, String> Tickets = new HashMap<>();
        Tickets.put(" Chennai", " Bengaluru");
        Tickets.put(" Mumbai", " Delhi");
        Tickets.put(" Goa", "Chennai ");
        Tickets.put("Delhi ", "Goa ");

         Set<String> keys = Tickets.keySet();
        


    }

    public static void main(String[] args) {

    }
}