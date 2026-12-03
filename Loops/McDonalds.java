class McDonalds{
	public static void main(String[] quhg){
		
		int choice=1;
		
		do{
		System.out.println("Enter 1 To Start Your Order");
        System.out.println("Enter 2 To Select Food Category");
        System.out.println("Enter 3 To Select Your Burger");
        System.out.println("Enter 4 To Select Your Meal Size");
        System.out.println("Enter 5 To Add Extra Items");
        System.out.println("Enter 6 To Make Payment");
        System.out.println("Enter 7 To Confirm Your Order");
		System.out.println("Enter Your choice:"+choice);
		
		switch(choice){
			case 1:
			System.out.println("Welcome to McDonald's!");
			System.out.println();
			break;
			
			case 2:
			System.out.println("Burgers, Fries, Wraps, Beverages.");
			System.out.println();
			break;
			
			case 3:
			System.out.println("McAloo Tikki, McVeggie, McChicken, Maharaja Mac.");
			System.out.println();
			break;
			
		    case 4:
			System.out.println("Regular, Medium, Large.");
			System.out.println();
			break;
			
			case 5:
			System.out.println("Extra cheese, fries, nuggets, ice cream.");
			System.out.println();
			break;
			
			case 6:
			System.out.println("UPI, Cash, Debit Card.");
			System.out.println();
			break;
			
			case 7:
			System.out.println("Your order has been placed successfully!.");
			System.out.println();
			break;
			
			default:
			System.out.println("Invalid choice");
		}
			
			choice++;
			
		}while(choice<=7);
	}
}