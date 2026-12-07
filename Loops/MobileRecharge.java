class MobileRecharge{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Mobile Recharge");
            System.out.println("Enter 2 To Select Mobile Network");
            System.out.println("Enter 3 To Select Recharge Plan");
            System.out.println("Enter 4 To Select Data Pack");
            System.out.println("Enter 5 To Select Validity");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Recharge");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Mobile Recharge!");
            }else if(choice==2){
                System.out.println("Jio, Airtel, Vi, BSNL.");
            }else if(choice==3){
                System.out.println("199 Rupees, 299 Rupees, 399 Rupees, 599 Rupees.");
            }else if(choice==4){
                System.out.println("1 GB, 1.5 GB, 2 GB, 3 GB per day.");
            }else if(choice==5){
                System.out.println("28 Days, 56 Days, 84 Days, 365 Days.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your mobile recharge has been completed successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
