package online_movie_ticket_booking_app;
import java.util.*;
public class Owner extends User{
	public Owner(String name,String pass,String phone,String email)
	{
		this.name=name;
		this.pass=pass;
		this.phone=phone;
		this.email=email;
	}
	public void show_menu(Scanner sc,List<Theatre>show_theatre,List<Booking>book)
	{
		System.out.print("\n============Owner_Menu=============");
		while(true)
		{
			System.out.print("\n1. Add Theatre\n2. Add show \n3. Modify Show \n4. View Rating \n5. View theatre booking \n6.Logout");
			System.out.println("\nEnter the choice to Choose the Service");
			int ch=sc.nextInt();
			if(ch==1)
			{
				System.out.print("\nEnter the theatre name: ");
				String th_name=sc.next();
				System.out.print("");
				System.out.print("\nEnter the No of Screens:");
				int no=sc.nextInt();
				System.out.print("\nEnter the Loaction of the theatre:");
				String location=sc.next();
				System.out.print("\nEnter the timing of the theatre");
				String timing=sc.next();
				Theatre t1=new Theatre(show_theatre.size()+1,th_name,no,location,timing,this);
				show_theatre.add(t1);
				System.out.print("Theatre Added Successfully");
				System.out.print("\n================================================");
				
			}
			else if(ch==2)
			{
				System.out.print("Enter the theatre id to add the Show:");
				Theatre t1=null;
				int c=0;
				int id=sc.nextInt();
				while(t1==null)
				{
					for(Theatre t:show_theatre)
					{
						if(t.id==id)
						{
							c++;
							t1=t;
							break;
						}
					}
					if(c==0)
					{
						System.out.print("Enter the valid Theatre id");
					}
					id=sc.nextInt();
				}
				t1.add_screens(sc);
				System.out.print("\nShows added successfully!");
				System.out.print("\n==============================================");
				
			}
			else if(ch==3)
			{
				System.out.print("Enter the theatre id to modfiy the Show:");
				Theatre t1=null;
				int c=0;
				int id=sc.nextInt();
				while(t1==null)
				{
					for(Theatre t:show_theatre)
					{
						if(t.id==id)
						{
							c++;
							t1=t;
							break;
						}
					}
					if(c==0)
					{
						System.out.print("Enter the valid Theatre id");
					}
					id=sc.nextInt();
				}
				System.out.print("\nShows modified successfully!");
			}
			else if(ch==4)
			{
			    System.out.print("\nEnter Theatre id: ");
			    int id = sc.nextInt();

			    Theatre t1 = null;
			    for(Theatre t : show_theatre)
			    {
			        if(t.id == id)
			        {
			            t1 = t;
			            break;
			        }
			    }

			    if(t1 == null)
			    {
			        System.out.print("Invalid Theatre ID");
			        continue;
			    }

			    System.out.println("\n======= Reviews =======");

			    for(Screen s : t1.screen)
			    {
			        if(s.reviews != null && !s.reviews.isEmpty())
			        {
			            System.out.println("\nScreen: " + s.Screen_name);
			            System.out.println("Movie: " + s.movie_name);

			            for(Review r : s.reviews)
			            {
			                System.out.println("Rating: " + r.rating);
			                System.out.println("Description: " + r.Description);
			                System.out.println("Given by: " + r.c.name);
			                System.out.println("--------------------------");
			            }
			        }
			        else
			        {
			            System.out.println("\nScreen: " + s.Screen_name);
			            System.out.println("No reviews yet.");
			        }
			    }
			}
			else if(ch==5)
			{
			    System.out.print("\nEnter Theatre id: ");
			    int id = sc.nextInt();

			    Theatre t1 = null;

			    for(Theatre t : show_theatre)
			    {
			        if(t.id == id)
			        {
			            t1 = t;
			            break;
			        }
			    }

			    if(t1 == null)
			    {
			        System.out.print("Invalid Theatre ID");
			        continue;
			    }

			    System.out.println("\n======= BOOKINGS =======");

			    boolean found = false;

			    for(Booking b : book)
			    {
			        if(t1.screen.contains(b.s1))
			        {
			            found = true;

			            System.out.println("\nCustomer Name: " + b.c.name);
			            System.out.println("Movie: " + b.s1.movie_name);
			            System.out.println("Screen: " + b.s1.Screen_name);
			            System.out.println("Amount Paid: " + b.Amount);

			            if(b.p != null)
			            {
			                System.out.println("Payment Status: " + b.p.payment_status);
			            }

			            System.out.println("-----------------------------");
			        }
			    }

			    if(!found)
			    {
			        System.out.println("No bookings found for this theatre.");
			    }
			}
			else if(ch==6)
			{
				break;
			}
		}
		
	}
}
