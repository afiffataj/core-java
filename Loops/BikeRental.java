class BikeRental{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Bike Rental");
            System.out.println("Enter 2 To Select Bike Brand");
            System.out.println("Enter 3 To Select Bike Model");
            System.out.println("Enter 4 To Select Bike Type");
            System.out.println("Enter 5 To Select Rental Duration");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Bike Rental Service!");
            }else if(choice==2){
                System.out.println("Royal Enfield, Honda, Yamaha, KTM.");
            }else if(choice==3){
                System.out.println("Classic 350, Activa, R15, Duke 200.");
            }else if(choice==4){
                System.out.println("Scooter, Sports Bike, Cruiser, Standard Bike.");
            }else if(choice==5){
                System.out.println("1 Hour, 5 Hours, 1 Day, 3 Days.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your bike has been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
