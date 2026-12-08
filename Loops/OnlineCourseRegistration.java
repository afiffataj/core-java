class OnlineCourseRegistration{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Course Registration");
            System.out.println("Enter 2 To Select Course Category");
            System.out.println("Enter 3 To Select Your Course");
            System.out.println("Enter 4 To Select Learning Mode");
            System.out.println("Enter 5 To Select Course Duration");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Registration");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Online Course Registration!");
            }else if(choice==2){
                System.out.println("Programming, Designing, Business, Marketing.");
            }else if(choice==3){
                System.out.println("Java, Python, Web Development, Data Science.");
            }else if(choice==4){
                System.out.println("Online, Offline, Hybrid.");
            }else if(choice==5){
                System.out.println("1 Month, 3 Months, 6 Months, 1 Year.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your course registration has been completed successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
