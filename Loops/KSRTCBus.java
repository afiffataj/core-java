class KSRTCBus{
	
	static String[] seats=new String[39];
	static int count=0;
	
	static void getBooking(String names){
		if(count<=39){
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
}