class RedBusRunner{
	public static void main(String[] args){
		
		RedBus.getSeats("Raj");

		RedBus.getSeats("Ramu");

		RedBus.getSeats("Sita");

		
		
		RedBus.updateName(2,"Afiffa");
		RedBus.getBookedSeats();		
         
		RedBus.deleteSeat(2);
		RedBus.getBookedSeats();

        RedBus.namingSeats(16,"Ramiya");
		RedBus.getBookedSeats();
		
		RedBus.namingSeats(1,"Ramiya");
		RedBus.getBookedSeats();
		

	}
}
		