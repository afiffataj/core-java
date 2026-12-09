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
			for(int i=0;i<4;i++){
				System.out.println(seats[i]);
			}
		}
		
		static void updateName(int seatNumber,String newName){
			if(seatNumber!=0 && seatNumber<=4){
			int index=seatNumber-1;
			seats[index]=newName;
			}
			}
			
		static void deleteSeat(int seatNumber){
            if(seatNumber!=0 && seatNumber<=4 && seatNumber<count && seats[seatNumber-1]!=null){
             seats[seatNumber-1]=null;
			 System.out.println("Your seat is deleted");
		}else{
			System.out.println("Your seat is not deleted");
		}
		}
		
		    static void rename(int seatNumber,String names){
			if(count<=4){
				seats[seatNumber]=names;
				System.out.println("ur seats are booked:"+names);
			}else{
				System.out.println("Seats are not available");
			}
		}
			 
		}

				