class UberRunner{
	public static void main(String[] args){
		
		Uber.getBooking("tina");
		Uber.getBooking("riya");
		Uber.getBooking("maya");
		Uber.getBooking("rena");
		Uber.getBooking("hari");
		Uber.getBooking("sita");
		Uber.getBooking("ram");
		Uber.getBooking("sneha");
		
		Uber.getBookedSeats();
		
		Uber.updateSeats(5,"Fida");
		Uber.getBookedSeats();
		
		Uber.deleteSeat(6);
		Uber.getBookedSeats();
		
		Uber.rename(3,"Haruu");
		Uber.getBookedSeats();
		
	}
}
		