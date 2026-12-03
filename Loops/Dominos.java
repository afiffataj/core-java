class Dominos{
	public static void main(String[] gmyefgf){
		int option=1;
		
		do{
			System.out.println("Enter 1 to start ur order");
			System.out.println("Enter 2 to select your food");
			System.out.println("Enter 3 to select your pizza");
			System.out.println("Enter 4 to select your pizza size");
			System.out.println("Enter 5 to add extra toppings");
			System.out.println("Enter 6 to make payment");
			System.out.println("Enter 7 to confirm and exit");
			System.out.println("Enter your option:"+option);
			
			if(option==1){
				System.out.println("Welcome to Domino's! Let's place your order.");
				System.out.println();
			}else if(option==2){
				System.out.println("Select your favourite food: Pizza, Burger, Garlic Bread, Pasta.");
				System.out.println();				
			}else if(option==3){
				System.out.println("Choose your pizza: Margherita, Farmhouse, Peppy Paneer, Veg Extravaganza.");
				System.out.println();				
			}else if(option==4){
				System.out.println("Choose your size: Regular, Medium, Large.");
				System.out.println();				
			}else if(option==5){
				System.out.println("Add extra cheese, olives, mushrooms, corn or paneer.");
				System.out.println();				
			}else if(option==6){
				System.out.println("Choose your payment method: Cash, UPI, Debit Card.");
				System.out.println();
			}else if(option==7){
				System.out.println("Your order has been placed successfully! Thank you for choosing Domino's.");
				System.out.println();				
			}else{
				System.out.println("Invalid option");
			}
			option++;			
	
		}while(option<=7);
	}
}
			
			
			