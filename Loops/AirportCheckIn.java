class AirportCheckIn{
	public static void main(String[] args){
		
		int option=1;
		
		do{
		System.out.println("Enter 1 To Start Check-In");
        System.out.println("Enter 2 To Select Your Destination");
        System.out.println("Enter 3 To Select Your Airline");
        System.out.println("Enter 4 To Select Your Travel Class");
        System.out.println("Enter 5 To Select Your Baggage Type");
        System.out.println("Enter 6 To Select Payment Method");
        System.out.println("Enter 7 To Complete Your Check-In");
        System.out.println("Enter Your option:"+option);
		
		switch(option){
			case 1:
			System.out.println("Welcome to Airport Check-In!");
		    break;
			
			case 2:
			System.out.println("Dubai, London, Singapore, Mumbai, Delhi.");
		    break;
			
			case 3:
			System.out.println("IndiGo, Air India, Emirates, Qatar Airways.");
		    break;
			
			case 4:
			System.out.println("Economy, Premium Economy, Business, First Class.");
		    break;
			
			case 5:
			System.out.println("Cabin Bag, Check-in Bag, Extra Baggage.");
		    break;
			
			case 6:
			System.out.println("UPI, Debit Card, Credit Card.");
		    break;
			
			case 7:
			System.out.println("Your flight check-in has been completed successfully!");
		    break;
			
			default:
			System.out.println("Invalid option");
		}
		option++;
		
		}while(option<=7);
	}
}