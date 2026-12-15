class DominosBooking{
	
    static String[] seats=new String[10];
	static int count=0;
	
		static void getBooking(String names){
		  if(count<=10){
			  seats[count]=names;
			  count++;
			  System.out.println("your booking is confirmed:"+names);
		  }else{
			  System.out.println("your booking is not confirmed");
		  }
		}
		
		static void getBookingSeats(){
			for(int i=0;i<10;i++){
				int a=i+1;
				System.out.println(a+"----"+seats[i]);
			}
		}
		
		static void updateSeats(int seatNumber,String newName){
			System.out.println("----Before updateName----");
			if(seatNumber!=0 && seatNumber<=10){
			int index=seatNumber-1;
			seats[index]=newName;
			System.out.println("Your seat Number is updated");
			}else{
			   System.out.println("Your seatNumber is not updated");
			}
			 System.out.println("----After updateName----");
		}

        static void deleteSeat(int seatNumber){	
        if(seatNumber!=0 && seatNumber<=10 && seatNumber<count){
        seats[seatNumber-1]=null;	
		System.out.println("Your seatNumber is deleted");
		}else{
			System.out.println("Your seatNumber is not deleted");
		}
		}
		
		static void namingAgain( int seatNumber,String names){
		  if(count<=10){
			  seats[seatNumber]=names;
			  System.out.println("your booking is confirmed:"+names);
		  }else{
			  System.out.println("your booking is not confirmed");
		  }
		}
		
		static void shiftThanDelete(int seatNumber){
			int index=seatNumber-1;
			for(int i=index;i<=count-1;i++){
				seats[i]=seats[i+1];
			}
			seats[count-1]=null;
		}
}