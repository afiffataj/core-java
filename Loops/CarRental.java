class CarRental{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Car Rental");
            System.out.println("Enter 2 To Select Car Brand");
            System.out.println("Enter 3 To Select Car Model");
            System.out.println("Enter 4 To Select Fuel Type");
            System.out.println("Enter 5 To Select Rental Duration");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Booking");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Car Rental Service!");
            }else if(choice==2){
                System.out.println("Maruti, Hyundai, Tata, Toyota.");
            }else if(choice==3){
                System.out.println("Swift, Creta, Nexon, Innova.");
            }else if(choice==4){
                System.out.println("Petrol, Diesel, Electric, CNG.");
            }else if(choice==5){
                System.out.println("1 Day, 2 Days, 5 Days, 7 Days.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your car has been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
