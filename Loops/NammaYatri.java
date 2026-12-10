class NammaYatri{
	
	static String[] seats=new String[3];
	static int count=0;
	
	static void getBooking(String names){
		if(count<=3){
			seats[count]=names;
			count++;
			System.out.println("Your Booking is confirmed:"+names);
		}else{
			System.out.println("Your Booking is not confirmed");
		}
	}
	
	static void getBookedSeats(){
		for(int i=0;i<count;i++){
			System.out.println(seats[i]);
		}
	}
	
	static void updateSeats(int seatNumber,String newName){
		if(seatNumber!=0 && seatNumber<=3 ){
		int index=seatNumber-1;
		seats[index]=newName;
		System.out.println("Your seatNumber is updated");
		}else{
			System.out.println("Your seatNumber is not updated");
		}
	}
	
	static void deleteSeat(int seatNumber){
		if(seatNumber!=0 && seatNumber<=3 && seatNumber<count && seats[seatNumber-1]!=null){
			seats[seatNumber-1]=null;
		System.out.println("Your seat is deleted");
		}else{
			System.out.println("Your seat is not deleted");
		}
	}
	
	static void rename(int seatNumber,String names){
		if(count<=3){
			seats[seatNumber]=names;
			System.out.println("Your Booking is confirmed:"+names);
		}else{
			System.out.println("Your Booking is not confirmed");
		}
	}
}