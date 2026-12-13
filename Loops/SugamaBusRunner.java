class SugamaBusRunner{
	public static void main(String[] args){
		
		RedBus.getSeats("Raj");
		RedBus.getSeats("Ramu");
		RedBus.getSeats("Sita");
		
        System.out.println("----Printing all seats----");
		RedBus.getBookedSeats();
		
		System.out.println("----Update Names----");
		RedBus.updateName(2,"Afiffa");
		RedBus.getBookedSeats();		
         
		System.out.println("----Delete seats----");
		RedBus.deleteSeat(2);
		RedBus.getBookedSeats();

        System.out.println("----Naming Seats----");
        RedBus.namingSeats(16,"Ramiya");
		RedBus.getBookedSeats();
		
		System.out.println("----Shift Then Delete----");
        RedBus.shiftThenDelete(2);
		RedBus.getBookedSeats();
		
	}
}
		