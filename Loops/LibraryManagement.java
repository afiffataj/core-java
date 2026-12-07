class LibraryManagement{
    public static void main(String[] args){

        int choice=1;

        do{
            System.out.println("Enter 1 To Start Library Management");
            System.out.println("Enter 2 To Select Book Category");
            System.out.println("Enter 3 To Select Your Book");
            System.out.println("Enter 4 To Select Book Author");
            System.out.println("Enter 5 To Select Borrowing Duration");
            System.out.println("Enter 6 To Select Payment Method");
            System.out.println("Enter 7 To Confirm Your Book Borrowing");
            System.out.println("Enter Your Choice:"+choice);

            if(choice==1){
                System.out.println("Welcome to Library Management!");
            }else if(choice==2){
                System.out.println("Fiction, Science, History, Technology.");
            }else if(choice==3){
                System.out.println("Harry Potter, Wings of Fire, The Alchemist, Rich Dad Poor Dad.");
            }else if(choice==4){
                System.out.println("J.K. Rowling, A.P.J. Abdul Kalam, Paulo Coelho, Robert Kiyosaki.");
            }else if(choice==5){
                System.out.println("7 Days, 14 Days, 21 Days, 30 Days.");
            }else if(choice==6){
                System.out.println("UPI, Cash, Debit Card, Credit Card.");
            }else if(choice==7){
                System.out.println("Your book borrowing has been confirmed!");
            }else{
                System.out.println("Invalid choice");
            }

            choice++;

        }while(choice<=7);
    }
}
