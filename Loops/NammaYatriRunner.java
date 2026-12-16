class NammaYatriRunner{
	public static void main(String[] args){
		
		NammaYatri.getBooking("hen");
		NammaYatri.getBooking("cow");
		
		NammaYatri.getBookedSeats();
		
		NammaYatri.updateSeats(1,"Fida");
		NammaYatri.getBookedSeats();
		
		NammaYatri.deleteSeat(1);
		NammaYatri.getBookedSeats();
		
		NammaYatri.rename(1,"Haruu");
		NammaYatri.getBookedSeats();
		
	}
}
		