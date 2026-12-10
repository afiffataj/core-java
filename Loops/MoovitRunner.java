class MoovitRunner{
	public static void main(String[] args){
		
		Moovit.getBooking("heena");
		Moovit.getBooking("Ramu");
		Moovit.getBooking("Raju");
		
		Moovit.getBookedSeats();
		
		Moovit.updateSeats(1,"rida");
		Moovit.getBookedSeats();
		
		Moovit.deleteSeat(2);
		Moovit.getBookedSeats();
		
		Moovit.rename(0,"Hari");
		Moovit.getBookedSeats();
	}
}
		