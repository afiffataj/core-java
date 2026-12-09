class RapidoRunner{
	public static void main(String[] args){
		
		Rapido.getBooking("Tena");
		Rapido.getBooking("Giva");
		Rapido.getBooking("riya");
		Rapido.getBooking("henne");
		Rapido.getBooking("Tara");
		Rapido.getBooking("paru");
		Rapido.getBooking("ramju");
		Rapido.getBooking("setii");
		
		Rapido.getBookedSeats();
		
		Rapido.updateSeats(5,"Fida");
		Rapido.getBookedSeats();
		
		Rapido.deleteSeat(6);
		Rapido.getBookedSeats();
		
		Rapido.rename(3,"Haruu");
		Rapido.getBookedSeats();		
		
	}
}
		