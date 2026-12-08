class CourierService{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Courier Service");
            System.out.println("Enter 2 To Select Courier Type");
            System.out.println("Enter 3 To Select Parcel Category");
            System.out.println("Enter 4 To Select Delivery Location");
            System.out.println("Enter 5 To Select Delivery Speed");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Courier Booking");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Courier Service!");
            }else if(choice==2){
                System.out.println("Domestic Courier, International Courier.");
            }else if(choice==3){
                System.out.println("Documents, Clothes, Electronics, Books.");
            }else if(choice==4){
                System.out.println("Bengaluru, Mumbai, Delhi, Chennai.");
            }else if(choice==5){
                System.out.println("Standard Delivery, Express Delivery, Same-Day Delivery.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your courier has been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
