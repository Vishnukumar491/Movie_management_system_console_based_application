package online_movie_ticket_booking_app;

public class Review {
	Customer c;
	int rating;
	String Description;
	public Review(Customer c,int rating,String Description)
	{
		this.c=c;
		this.rating=rating;
		this.Description=Description;
	}
	
}
