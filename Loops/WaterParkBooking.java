class WaterParkBooking{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Water Park Booking");
            System.out.println("Enter 2 To Select Water Park");
            System.out.println("Enter 3 To Select Ticket Type");
            System.out.println("Enter 4 To Select Number Of Visitors");
            System.out.println("Enter 5 To Select Food Package");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Water Park Booking!");
            }else if(choice==2){
                System.out.println("Wonderla, Fun World, Aqua Kingdom, Ocean Park.");
            }else if(choice==3){
                System.out.println("Regular Ticket, Express Ticket, Family Ticket.");
            }else if(choice==4){
                System.out.println("1 Visitor, 2 Visitors, 3 Visitors, 4 Visitors.");
            }else if(choice==5){
                System.out.println("Veg Meal, Non-Veg Meal, Snacks, Combo Meal.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your water park tickets have been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
