class SugamaBus{
	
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
		
		for(int i=0;i<36;i++){
			int a=i+1;
			System.out.println(a+"----"+seats[i]);
		}
     }
     static void updateName(int seatNumber,String newName){
		 System.out.println("----Before updateName----");
		 if(seatNumber!=0 && seatNumber<=36){
			 int index=seatNumber-1;
			 seats[index]=newName;
		 }
		 System.out.println("----After updateName----");
	 }
	 
	 static void deleteSeat(int seatNumber){
		 if(seatNumber != 0 && seatNumber <=36 && seatNumber<count && seats[seatNumber-1]!=null){
		 seats[seatNumber-1]=null;
		 System.out.println("Your seat number is deleted");
		 }else{
			 System.out.println("Your seat number is invalid");
		 }
	 }
	 
	 static void namingSeats(int seatNumber,String names){ 
		if(count<=36 && seatNumber>count && seatNumber!=0){
		seats[seatNumber-1]=names;
		System.out.println("ur seat is booked:"+names);
	}else{
		System.out.println("ur seat is not booked");
	}
	}
	
	static void shiftThenDelete(int seatNumber){ 
		
		int index=seatNumber-1;
		for(int i=index;i<=count-1;i++){
			seats[i]=seats[i+1];
		}
		seats[count-1]=null;
	}
	
}


	
	
	
	