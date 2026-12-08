class ElectricityBillPayment{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Electricity Bill Payment");
            System.out.println("Enter 2 To Select Electricity Board");
            System.out.println("Enter 3 To Select Connection Type");
            System.out.println("Enter 4 To Select Billing Month");
            System.out.println("Enter 5 To Select Payment Amount");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Payment");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Electricity Bill Payment!");
            }else if(choice==2){
                System.out.println("BESCOM, MESCOM, HESCOM, GESCOM.");
            }else if(choice==3){
                System.out.println("Residential, Commercial, Industrial.");
            }else if(choice==4){
                System.out.println("January, February, March, April.");
            }else if(choice==5){
                System.out.println("500 Rupees, 1000 Rupees, 1500 Rupees, 2000 Rupees.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your electricity bill has been paid successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
