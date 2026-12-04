class BusTicket{
	public static void main(String[] args){
		
		int option=1;
		
		do{
			System.out.println("Enter 1 To Start Bus Booking");
            System.out.println("Enter 2 To Select Your Destination");
            System.out.println("Enter 3 To Select Bus Type");
            System.out.println("Enter 4 To Select Bus Operator");
            System.out.println("Enter 5 To Select Your Seat");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your option:"+option);
			
			if(option==1){
				System.out.println("Welcome to Bus Ticket Booking!");
			}else if(option==2){
				System.out.println("Mysore, Chennai, Hyderabad, Goa, Mumbai.");
			}else if(option==3){
				System.out.println("Sleeper, Seater, AC Sleeper, Volvo.");
			}else if(option==4){
				System.out.println("KSRTC, VRL Travels, SRS Travels, Orange Travels.");
			}else if(option==5){
				System.out.println("Window Seat, Middle Seat, Aisle Seat.");
			}else if(option==6){
				System.out.println("UPI, Cash, Debit Card, Credit Card.");
			}else if(option==7){
				System.out.println("Your bus ticket has been booked successfully!");
			}else{
				System.out.println("Invalid option");
			}
			option++;
			
		}while(option<=7);
	}
}