class RailwayTrack{
	public static void main(String[] hhg){
		
		int booking=1;
		
		do{
			System.out.println("Enter 1 To Start Booking");
            System.out.println("Enter 2 To Select Your Destination");
            System.out.println("Enter 3 To Select Your Train");
            System.out.println("Enter 4 To Select Your Class");
            System.out.println("Enter 5 To Select Number Of Passengers");
            System.out.println("Enter 6 To Make Payment");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your booking:"+booking);
			
			if(booking==1){
				System.out.println("Welcome to Indian Railways!");
			}else if(booking==2){
				System.out.println("Bengaluru, Chennai, Mumbai, Delhi, Hyderabad.");
			}else if(booking==3){
				System.out.println("Express Train, Superfast Train, Shatabdi Express, Rajdhani Express");
			}else if(booking==4){
				System.out.println("Sleeper, 3AC, 2AC, 1AC.");
			}else if(booking==5){
				System.out.println("1 Passenger, 2 Passengers, 3 Passengers, 4 Passengers.");
			}else if(booking==6){
				System.out.println("UPI, Debit Card, Credit Card.");
			}else if(booking==7){
				System.out.println("Your train ticket has been booked successfully!");
			}else{
				System.out.println("Invalid booking");
			}
			booking++;
			
			
		}while(booking<=7);
	}
}