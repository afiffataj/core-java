class FoodDelivery{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Food Delivery");
            System.out.println("Enter 2 To Select Restaurant");
            System.out.println("Enter 3 To Select Food");
            System.out.println("Enter 4 To Select Food Quantity");
            System.out.println("Enter 5 To Select Delivery Type");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Order");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Food Delivery!");
            }else if(choice==2){
                System.out.println("Dominos, KFC, McDonalds, Burger King.");
            }else if(choice==3){
                System.out.println("Pizza, Burger, Fried Chicken, Sandwich.");
            }else if(choice==4){
                System.out.println("1 Item, 2 Items, 3 Items, 4 Items.");
            }else if(choice==5){
                System.out.println("Standard Delivery, Express Delivery.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your food order has been placed successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}