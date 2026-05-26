package online_movie_ticket_booking_app;
import java.util.*;

public class Movie_app {
    public static List<User> user = new ArrayList<>();
    public static List<Theatre> show_theatre = new ArrayList<>();
    public static List<Booking> book = new ArrayList<>();

    public static void init() {
        user.add(new Customer("Vishnu", "123456", "9025102127", "vishnu@gmail.com"));
        user.add(new Owner("kumar", "123456", "56789056789", "kumar@gmail.com"));
    }

    public static void run() {
        init();
        Scanner sc = new Scanner(System.in);

        System.out.println("\n==================================================");
        System.out.println("        🎬 MOVIE TICKET BOOKING SYSTEM 🎬");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n------------------ MENU ------------------");
            System.out.println("1️  Login");
            System.out.println("2️  Signup");
            System.out.println("3️  Exit");
            System.out.println("------------------------------------------");
            System.out.print("👉 Enter your choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("\n👤 Username : ");
                String name = sc.next();
                System.out.print("🔐 Password : ");
                String pass = sc.next();

                boolean found = false;

                for (User u : user) {
                    if (u.name.equals(name) && u.pass.equals(pass)) {
                        found = true;
                        System.out.println("\n✅ Login Successful!");
                        u.show_menu(sc, show_theatre, book);
                    }
                }

                if (!found) {
                    System.out.println("\n❌ Invalid Username or Password!");
                }

            } else if (choice == 2) {
                System.out.print("\n👤 Username : ");
                String name = sc.next();
                System.out.print("📞 Phone    : ");
                String phone = sc.next();
                System.out.print("📧 Email    : ");
                String email = sc.next();
                System.out.print("👥 Type (customer/owner): ");
                String type = sc.next();
                System.out.print("🔐 Password : ");
                String pass = sc.next();

                if (type.equalsIgnoreCase("customer")) {
                    user.add(new Customer(name, pass, phone, email));
                } else {
                    user.add(new Owner(name, pass, phone, email));
                }

                System.out.println("\n✅ Signup Successful!");
            } else {
                System.out.println("\n👋 Thank you!");
                break;
            }
        }
    }
}