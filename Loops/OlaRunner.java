class OlaRunner{
	public static void main(String[] args){
		
		Ola.getSeats("Bella");
		Ola.getSeats("Aman");
		Ola.getSeats("Zariyab");
		
		Ola.getBookedSeats();
		
		Ola.updateName(2,"Abu Bakar");
		Ola.getBookedSeats();

		Ola.deleteSeat(2);
		Ola.getBookedSeats();
		
		Ola.rename(2,"Aman");
		Ola.getBookedSeats();
		
	}
}
		

