class BeautyParlourBooking{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Beauty Parlour Booking");
            System.out.println("Enter 2 To Select Beauty Service");
            System.out.println("Enter 3 To Select Your Package");
            System.out.println("Enter 4 To Select Your Beautician");
            System.out.println("Enter 5 To Select Appointment Time");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Appointment");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Beauty Parlour Booking!");
            }else if(choice==2){
                System.out.println("Facial, Hair Spa, Haircut, Manicure, Pedicure.");
            }else if(choice==3){
                System.out.println("Basic, Silver, Gold, Premium.");
            }else if(choice==4){
                System.out.println("Priya, Sneha, Anjali, Neha.");
            }else if(choice==5){
                System.out.println("10 AM, 12 PM, 2 PM, 5 PM.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your appointment has been booked successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
