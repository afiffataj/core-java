class EventTicketBooking{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Event Booking");
            System.out.println("Enter 2 To Select Event Category");
            System.out.println("Enter 3 To Select Your Event");
            System.out.println("Enter 4 To Select Ticket Type");
            System.out.println("Enter 5 To Select Number Of Tickets");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Event Ticket Booking!");
            }else if(choice==2){
                System.out.println("Music, Sports, Comedy, Cultural Events.");
            }else if(choice==3){
                System.out.println("Concert, Cricket Match, Stand-up Comedy, Dance Show.");
            }else if(choice==4){
                System.out.println("Regular, VIP, Premium, Platinum.");
            }else if(choice==5){
                System.out.println("1 Ticket, 2 Tickets, 3 Tickets, 4 Tickets.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your event tickets have been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
