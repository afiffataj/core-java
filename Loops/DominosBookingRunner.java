class DominosBookingRunner{
	public static void main(String[] args){
		
		DominosBooking.getBooking("Ram");
		DominosBooking.getBooking("Raju");
		DominosBooking.getBooking("Riya");
		DominosBooking.getBooking("Raj");
		DominosBooking.getBooking("Ramu");
		
		DominosBooking.getBookingSeats();
		
	System.out.println("----update Seats----");
		DominosBooking.updateSeats(2,"Deeruu");
		DominosBooking.getBookingSeats();
		
	System.out.println("----delete Seat----");
		DominosBooking.deleteSeat(4);
		DominosBooking.getBookingSeats();

     System.out.println("----naming Again----");
        DominosBooking.namingAgain(7,"Sita");		
		DominosBooking.getBookingSeats();
      
	  System.out.println("----Shift Than delete----");
        DominosBooking.shiftThanDelete(3);
		DominosBooking.getBookingSeats();
		
	}
}
		