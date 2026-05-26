package online_movie_ticket_booking_app;
import java.util.*;
abstract class User {
	String name;
	String pass;
	String email;
	String phone;
	abstract void show_menu(Scanner sc,List<Theatre>show_theatre,List<Booking>book);
}
