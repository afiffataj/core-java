class OnlineShopping{
	public static void main(String[] args){
		
		int choice=1;
		
		do{
		System.out.println("Enter 1 To Start Shopping");
        System.out.println("Enter 2 To Select Product Category");
        System.out.println("Enter 3 To Select Your Product");
        System.out.println("Enter 4 To Select Product Brand");
        System.out.println("Enter 5 To Select Delivery Option");
        System.out.println("Enter 6 To Select Payment Method");
        System.out.println("Enter 7 To Confirm Your Order");
        System.out.println("Enter Your Choice:"+choice);
		
		switch(choice){
			case 1:
			System.out.println("Welcome to Online Shopping!");
			break;
			
			case 2:
			System.out.println("Electronics, Fashion, Beauty, Home Appliances.");
			break;
			
			case 3:
			System.out.println("Mobile, Laptop, Headphones, Smart Watch.");
			break;
			
			case 4:
			System.out.println("Samsung, Apple, Sony, HP.");
			break;
			
			case 5:
			System.out.println("Standard, Express, Same-Day Delivery.");
			break;
			
			case 6:
			System.out.println("UPI, Cash on Delivery, Debit Card, Credit Card.");
			break;
			
			case 7:
			System.out.println("Your order has been placed successfully!");
			break;
			
			default:
			System.out.println("Invalid choice");
		}
        choice++;
		

		}while(choice<=7);
	}
}	