package online_movie_ticket_booking_app;
import java.util.*;

public class Customer extends User {

    List<Booking> my_booking = new ArrayList<>();

    public Customer(String name, String pass, String phone, String email) {
        this.name = name;
        this.pass = pass;
        this.phone = phone;
        this.email = email;
    }

    public void show_menu(Scanner sc, List<Theatre> show_theatre, List<Booking> book) {

        while (true) {
            System.out.println("\n==================================================");
            System.out.println("                👤 CUSTOMER PANEL");
            System.out.println("==================================================");

            System.out.println("1️⃣ View Theatres");
            System.out.println("2️⃣ Search Shows");
            System.out.println("3️⃣ Book Ticket");
            System.out.println("4️⃣ Add Rating");
            System.out.println("5️⃣ View Bookings");
            System.out.println("6️⃣ Logout");
            System.out.print("👉 Choose option: ");

            int ch = sc.nextInt();

            if (ch == 1) {
                if (show_theatre.size() == 0) {
                    System.out.println("\n❌ No Theatre Available");
                } else {
                    System.out.printf("\n%-5s %-15s %-10s %-10s\n",
                            "ID", "Theatre", "Screens", "Location");
                    System.out.println("--------------------------------------------------");

                    for (Theatre t : show_theatre) {
                        t.display();
                    }
                }
            }

            else if (ch == 2) {
                if (show_theatre.size() == 0) {
                    System.out.println("\n❌ No Theatre Available");
                } else {
                    for (Theatre t : show_theatre) {
                        t.serach_show(sc);
                    }
                }
            }

            else if (ch == 3) {
                if (show_theatre.size() == 0) {
                    System.out.println("\n❌ No Theatre Available");
                } else {
                    System.out.print("\n🏢 Enter Theatre ID: ");
                    int id = sc.nextInt();

                    Theatre t1 = null;
                    for (Theatre t : show_theatre) {
                        if (t.id == id) {
                            t1 = t;
                            break;
                        }
                    }

                    if (t1 == null) {
                        System.out.println("❌ Invalid Theatre ID");
                        continue;
                    }

                    Booking b = new Booking(this);
                    boolean f = b.make_book(sc, this, t1);

                    if (f) {
                        book.add(b);
                        my_booking.add(b);

                        System.out.print("\n💳 Payment Status: ");
                        String status = sc.next();

                        b.p = new Payment(status);

                        System.out.println("\n✅ Booking Confirmed!");
                        System.out.println("🎉 Enjoy your movie!");
                    }
                }
            }

            else if (ch == 4) {
                System.out.print("\n⭐ Enter Theatre ID: ");
                int id = sc.nextInt();

                Theatre t1 = null;
                for (Theatre t : show_theatre) {
                    if (t.id == id) {
                        t1 = t;
                        break;
                    }
                }

                if (t1 == null) {
                    System.out.println("❌ Invalid Theatre ID");
                    continue;
                }

                System.out.print("📺 Enter Screen Name: ");
                String sc_name = sc.next();

                Screen s1 = null;
                for (Screen s : t1.screen) {
                    if (s.Screen_name.equalsIgnoreCase(sc_name)) {
                        s1 = s;
                        break;
                    }
                }

                if (s1 == null) {
                    System.out.println("❌ Invalid Screen Name");
                    continue;
                }

                System.out.print("⭐ Rating (1-5): ");
                int rating = sc.nextInt();

                System.out.print("📝 Description: ");
                String desc = sc.next();

                s1.reviews.add(new Review(this, rating, desc));

                System.out.println("✅ Review Added!");
            }

            else if (ch == 5) {
                if (my_booking.size() == 0) {
                    System.out.println("\n❌ No Bookings Found");
                } else {
                    System.out.printf("\n%-15s %-15s %-10s %-10s %-10s\n",
                            "Theatre", "Movie", "Screen", "Tickets", "Amount");
                    System.out.println("------------------------------------------------------------");

                    for (Booking b : my_booking) {
                        System.out.printf("%-15s %-15s %-10s %-10d %-10d\n",
                                b.Th_name,
                                b.s1.movie_name,
                                b.s1.Screen_name,
                                b.No_of_tickets,
                                b.Amount);
                    }
                }
            }

            else if (ch == 6) {
                System.out.println("\n👋 Logged out!");
                break;
            }
        }
    }
}