class SugamaBusRunner{
	public static void main(String[] args){
		
		SugamaBus.getSeats("Raj");
		SugamaBus.getSeats("Ramu");
		SugamaBus.getSeats("Sita");
		
        System.out.println("----Printing all seats----");
		SugamaBus.getBookedSeats();
		
		System.out.println("----Update Names----");
		SugamaBus.updateName(2,"Afiffa");
		SugamaBus.getBookedSeats();		
         
		System.out.println("----Delete seats----");
		SugamaBus.deleteSeat(2);
		SugamaBus.getBookedSeats();

        System.out.println("----Naming Seats----");
        SugamaBus.namingSeats(16,"Ramiya");
		SugamaBus.getBookedSeats();
		
		System.out.println("----Shift Then Delete----");
        SugamaBus.shiftThenDelete(2);
		SugamaBus.getBookedSeats();
		
	}
}
		