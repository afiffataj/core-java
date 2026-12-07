class FlightTicketBooking{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Flight Booking");
            System.out.println("Enter 2 To Select Departure City");
            System.out.println("Enter 3 To Select Destination City");
            System.out.println("Enter 4 To Select Airline");
            System.out.println("Enter 5 To Select Travel Class");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Flight Ticket");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Flight Ticket Booking!");
            }else if(choice==2){
                System.out.println("Bengaluru, Mumbai, Delhi, Chennai.");
            }else if(choice==3){
                System.out.println("Dubai, London, Singapore, Hyderabad.");
            }else if(choice==4){
                System.out.println("IndiGo, Air India, Emirates, Qatar Airways.");
            }else if(choice==5){
                System.out.println("Economy, Premium Economy, Business, First Class.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your flight ticket has been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
