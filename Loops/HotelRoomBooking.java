class HotelRoomBooking{
	public static void main(String[] args){

	int choice=1;
    
    do{
		System.out.println("Enter 1 To Start Hotel Booking");
        System.out.println("Enter 2 To Select Your City");
        System.out.println("Enter 3 To Select Your Hotel");
        System.out.println("Enter 4 To Select Your Room Type");
        System.out.println("Enter 5 To Select Number Of Guests");
        System.out.println("Enter 6 To Select Payment Method");
        System.out.println("Enter 7 To Confirm Your Booking");
        System.out.println("Enter Your Choice:"+choice);
		
		switch(choice){
			case 1:
			System.out.println("Welcome to Hotel Room Booking!");
			break;
			
			case 2:
			System.out.println("Bengaluru, Mumbai, Delhi, Chennai, Hyderabad.");
			break;
			
			case 3:
			System.out.println("Taj Hotel, Oberoi, Marriott, Radisson.");
			break;
			
			case 4:
			System.out.println("Single Room, Double Room, Deluxe Room, Suite.");
			break;
			
			case 5:
			System.out.println("1 Guest, 2 Guests, 3 Guests, 4 Guests.");
			break;
			
			case 6:
			System.out.println("UPI, Cash, Debit Card, Credit Card.");
			break;
			
			case 7:
			System.out.println("Your hotel room has been booked successfully!");
			break;
			
			default:
			System.out.println("Invalid choice");
		}
		choice++;
	}while(choice<=7);
	}
}