class PetShopBooking{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Pet Shop");
            System.out.println("Enter 2 To Select Pet Category");
            System.out.println("Enter 3 To Select Your Pet");
            System.out.println("Enter 4 To Select Pet Food");
            System.out.println("Enter 5 To Select Pet Accessories");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Purchase");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Pet Shop!");
            }else if(choice==2){
                System.out.println("Dogs, Cats, Birds, Fish.");
            }else if(choice==3){
                System.out.println("Labrador, Persian Cat, Parrot, Goldfish.");
            }else if(choice==4){
                System.out.println("Dog Food, Cat Food, Bird Seeds, Fish Food.");
            }else if(choice==5){
                System.out.println("Pet Toys, Collars, Beds, Feeding Bowls.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your purchase has been completed successfully!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
