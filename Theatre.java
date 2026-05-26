package online_movie_ticket_booking_app;
import java.util.*;
public class Theatre {
	int id;
	String Name;
	int No_of_Screens;
	List<Screen>screen;
	String location;
	String timing;
	Owner o;
	List<Booking>b;
	public Theatre(int id,String Name,int no_of_screens,String location,String timing,Owner o)
	{
		this.id=id;
		this.Name=Name;
		this.No_of_Screens=no_of_screens;
		this.location=location;
		this.timing=timing;
		this.o=o;
		screen=new ArrayList<>();
		b=new ArrayList<>();
	}
	public void add_screens(Scanner sc)
	{
		System.out.print("\nEnter the number of Screens that is available in the Theatre: ");
		int no=sc.nextInt();
		for(int i=0;i<no;i++)
		{
			System.out.print("\nEnter the Screen name:");
			String screen1=sc.next();
			System.out.print("\nEnter the Movie Name:");
			String Movie_name=sc.next();
			System.out.print("\nEnter the timing of the Movie:");
			String time=sc.next();
			System.out.print("\nEnter the total no of Seats Available in the Screen");
			int totalseats=sc.nextInt();
			System.out.print("\nEnter the no of Seats filled in the Screen");
			int filledseats=sc.nextInt();
			System.out.print("\nEnter the No of Seats Available in the Screen");
			int freeseats=sc.nextInt();
			System.out.print("\nEnter the Amount of the ticket");
			int Amount=sc.nextInt();
			Screen s=new Screen(screen1,Movie_name,time,totalseats,freeseats,filledseats,Amount);
		 	screen.add(s);
		}
	}
	public void modify_show(Scanner sc)
	{
		System.out.print("\n1. Modify the timing\n2. Modify the movie\n3. Modify the Amount\n4. Exit");
		System.out.print("\nEnter your choice:");
		while(true)
		{
			int ch=sc.nextInt();
			if(ch==1)
			{
				int c=0;
				System.out.print("\nEnter the Screen name : ");
				Screen s1=null;
				while(s1==null)
				{
					String sc_name=sc.next();
					for(Screen s:screen)
					{
						if(s.Screen_name.equalsIgnoreCase(sc_name))
						{
							s1=s;
							c++;
							break;
						}
					}
					if(c==0)
					{
						System.out.print("\nEnter the Valid Screen name:");
					}	
				}
				System.out.print("\nEnter the new Timing : ");
				String new_timing=sc.next();
				s1.timing=new_timing;
				System.out.print("\nTime modified sucessfully!");
				System.out.print("=========================================");
			}
			else if(ch==2)
			{
				int c=0;
				System.out.print("\nEnter the Screen name : ");
				Screen s1=null;
				while(s1==null)
				{
					String sc_name=sc.next();
					for(Screen s:screen)
					{
						if(s.Screen_name.equalsIgnoreCase(sc_name))
						{
							s1=s;
							c++;
							break;
						}
					}
					if(c==0)
					{
						System.out.println("\nEnter the Valid Screen name:");
					}	
				}
				System.out.print("\nEnter the new Movie : ");
				String new_movie=sc.next();
				s1.movie_name=new_movie;
				System.out.print("\nMovie modified sucessfully!");
				System.out.print("\n=========================================");
			}
			else if(ch==3)
			{
				int c=0;
				System.out.print("\nEnter the Screen name : ");
				Screen s1=null;
				while(s1==null)
				{
					String sc_name=sc.next();
					for(Screen s:screen)
					{
						if(s.Screen_name.equalsIgnoreCase(sc_name))
						{
							s1=s;
							c++;
							break;
						}
					}
					if(c==0)
					{
						System.out.println("\nEnter the Valid Screen name:");
					}	
				}
				System.out.print("\nEnter the new Amount : ");
				int new_Amount=sc.nextInt();
				s1.Amount=new_Amount;
				System.out.print("\nAmount modified sucessfully!");
				System.out.print("\n=========================================");
			}
			else if(ch==4)
			{
				break;
			}
			
		}
	}
	public void serach_show(Scanner sc)
	{
		System.out.print("\n1.serach based on timing\n2. search based on movie\n\3. Exit");
		System.out.print("\nEnter your choice:");
		while(true)
		{
			int ch=sc.nextInt();
			if(ch==1)
			{
				int c=0;
				System.out.print("\nEnter the time: ");
				Screen s1=null;
				while(s1==null)
				{
					String sc_time=sc.next();
					for(Screen s:screen)
					{
						if(s.timing.equalsIgnoreCase(sc_time))
						{
							s1=s;
							c++;
							break;
						}
					}
					if(c==0)
					{
						System.out.println("\nSorry ! No Shows Availabe at the time");
					}	
				}
				System.out.println(id+"       "+Name+"     "+location+"      "+s1.Screen_name+"     "+s1.movie_name+"     "+s1.timing+"     "+s1.total_seats+"      "+s1.free_seats+"     "+s1.filled_seat);
				System.out.print("======================================================================================================================");
			}
			else if(ch==2)
			{
				int c=0;
				System.out.print("\nEnter the Movie: ");
				Screen s1=null;
				while(s1==null)
				{
					String sc_movie=sc.next();
					for(Screen s:screen)
					{
						if(s.movie_name.equalsIgnoreCase(sc_movie))
						{
							s1=s;
							c++;
							break;
						}
					}
					if(c==0)
					{
						System.out.println("\nSorry ! No Shows Availabe at the Movie name");
					}	
				}
				System.out.println(id+"       "+Name+"     "+location+"      "+s1.Screen_name+"     "+s1.movie_name+"     "+s1.timing+"     "+s1.total_seats+"      "+s1.free_seats+"     "+s1.filled_seat);
				System.out.print("======================================================================================================");
			}
//			else if(ch==3)
//			{
//				int c=0;
//				System.out.print("\nEnter the Location: ");
//				Screen s1=null;
//				while(s1==null)
//				{
//					String sc_location=sc.next();
//					for(Screen s:screen)
//					{
//						if(s..equalsIgnoreCase(sc_location))
//						{
//							s1=s;
//							c++;
//							break;
//						}
//					}
//					if(c==0)
//					{
//						System.out.print("\nSorry ! No Shows Availabe at your Location");
//					}	
//				}
//				if(c!=0)
//				{
//					System.out.println(id+"       "+Name+"     "+location+"      "+s1.Screen_name+"     "+s1.movie_name+"     "+s1.timing+"     "+s1.total_seats+"      "+s1.free_seats+"     "+s1.filled_seat);
//					System.out.print("==============================================================================================================");
//				}
//					
//			}
			
			else if(ch==3)
			{
				break;
			}
			
		}
	}
	public void display() {
	    System.out.printf("%-5d %-15s %-10d %-10s\n",
	            id, Name, No_of_Screens, location);
	}

}
