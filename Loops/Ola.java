class Ola{
		
		static String[] seats=new String[4];
		static int count=0;
		
		static void getSeats(String names){
			if(count<=4){
				seats[count]=names;
				count++;
				System.out.println("ur seats are booked:"+names);
			}else{
				System.out.println("Seats are not available");
			}
		}
		
		static void getBookedSeats(){
			for(int i=0;i<count;i++){
				System.out.println(seats[i]);
			}
		}
	}

				