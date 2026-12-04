class RedBus{
	
	static String[] seats=new String[36];
	static int count=0;
	
	static void getSeats(String names){ //create
		if(count<=36){
		seats[count]=names;
		count++;
		System.out.println("ur seat is booked:"+names);
	}else{
		System.out.println("ur seat is not booked");
	}
	}
	static void getBookedSeats(){ //display
		
		for(int i=0;i<count;i++){
			System.out.println(seats[i]);
		}
}
}

	
	
	
	