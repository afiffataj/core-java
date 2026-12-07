class GymMembership{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Gym Membership");
            System.out.println("Enter 2 To Select Membership Plan");
            System.out.println("Enter 3 To Select Workout Type");
            System.out.println("Enter 4 To Select Your Trainer");
            System.out.println("Enter 5 To Select Membership Duration");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Membership");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Gym Membership!");
            }else if(choice==2){
                System.out.println("Basic, Standard, Premium, VIP.");
            }else if(choice==3){
                System.out.println("Cardio, Yoga, Weight Training, Zumba.");
            }else if(choice==4){
                System.out.println("Rahul, Arjun, Priya, Sneha.");
            }else if(choice==5){
                System.out.println("1 Month, 3 Months, 6 Months, 1 Year.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your gym membership has been confirmed!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
