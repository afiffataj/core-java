class TravelRunner{
	public static void main(String[] args){
		
		Travel.getBooking("heena");
		Travel.getBooking("Ramu");
		
		Travel.getBookedSeats();
		
		Travel.updateSeats(1,"Fida");
		Travel.getBookedSeats();
		
		Travel.deleteSeat(1);
		Travel.getBookedSeats();
		
		Travel.rename(0,"Haruu");
		Travel.getBookedSeats();
		
	}
}
		