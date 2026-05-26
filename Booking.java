package online_movie_ticket_booking_app;
import java.util.*;

public class Booking {
    Customer c;
    Screen s1;
    int No_of_tickets;
    int Amount = 0;
    Payment p;
    String Th_name;

    public Booking(Customer c) {
        this.c = c;
    }

    public boolean make_book(Scanner sc, Customer c, Theatre t) {

        System.out.print("\n🎥 Enter Movie Name        : ");
        String Mo_name = sc.next();

        System.out.print("📺 Enter Screen Name       : ");
        String sc_name = sc.next();

        for (Screen s : t.screen) {
            if (s.movie_name.equals(Mo_name) && s.Screen_name.equalsIgnoreCase(sc_name)) {

                System.out.print("🎟️ Enter Number of Tickets : ");
                int tickets = sc.nextInt();

                if (tickets <= s.free_seats) {
                    Amount = tickets * s.Amount;
                    s1 = s;
                    s.free_seats -= tickets;

                    Th_name = t.Name;
                    No_of_tickets = tickets;

                    return true;
                } else {
                    System.out.println("\n❌ Not enough seats!");
                    System.out.println("Available: " + s.free_seats);
                }
            }
        }
        return false;
    }
}