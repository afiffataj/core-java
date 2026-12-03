class MovieTicket{
	public static void main(String[] args){
		
		int choice=1;
		
		do{
			System.out.println("Enter 1 To Start Booking");
            System.out.println("Enter 2 To Select Movie");
            System.out.println("Enter 3 To Select Cinema");
            System.out.println("Enter 4 To Select Show Timing");
            System.out.println("Enter 5 To Select Number Of Tickets");
            System.out.println("Enter 6 To Make Payment");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your Choice:"+choice);
			
			switch(choice){
			case 1:
            System.out.println("Welcome to Movie Ticket Booking!");
            break;

            case 2:
            System.out.println("KGF, Kantara, Pushpa, Salaar, Jawan.");
            break;

            case 3:
            System.out.println("PVR, INOX, Cinepolis, IMAX.");
            break;

            case 4:
            System.out.println("10:00 AM, 1:00 PM, 4:00 PM, 7:00 PM.");
            break;

            case 5:
            System.out.println("1 Ticket, 2 Tickets, 3 Tickets, 4 Tickets.");
            break;

           case 6:
           System.out.println("UPI, Cash, Debit Card, Credit Card.");
           break;

           case 7:
           System.out.println("Your movie tickets have been booked successfully!");
           break;

           default:
           System.out.println("Invalid choice");
			}
			choice++;
			
		}while(choice<=7);
	}
}