package online_movie_ticket_booking_app;
import java.util.*;

public class Screen {
    String Screen_name;
    String movie_name;
    String timing;
    int total_seats;
    int free_seats;
    int filled_seat;
    int Amount;

    List<Review> reviews = new ArrayList<>();

    public Screen(String name, String movie_name, String timing,
                  int total_seats, int free_seats, int filled_seats, int Amount) {

        this.Screen_name = name;
        this.movie_name = movie_name;
        this.timing = timing;
        this.total_seats = total_seats;
        this.free_seats = free_seats;
        this.filled_seat = filled_seats;
        this.Amount = Amount;
    }

    public void display() {
        System.out.printf("%-10s %-15s %-10s %-10d %-10d %-10d\n",
                Screen_name, movie_name, timing,
                total_seats, free_seats, filled_seat);
    }
}