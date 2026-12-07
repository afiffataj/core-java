class SupermarketBilling{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Supermarket Shopping");
            System.out.println("Enter 2 To Select Product Category");
            System.out.println("Enter 3 To Select Your Product");
            System.out.println("Enter 4 To Select Product Brand");
            System.out.println("Enter 5 To Select Shopping Bag");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Generate Your Bill");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Supermarket!");
            }else if(choice==2){
                System.out.println("Groceries, Dairy, Snacks, Beverages.");
            }else if(choice==3){
                System.out.println("Rice, Milk, Biscuits, Juice.");
            }else if(choice==4){
                System.out.println("Amul, Nestle, Britannia, Aashirvaad.");
            }else if(choice==5){
                System.out.println("Small Bag, Medium Bag, Large Bag.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your supermarket bill has been generated successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
