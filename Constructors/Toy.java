class Toy{
	
	
	Toy(){
		System.out.println("the constuctor is created");
	}
	
	Toy(String name){
		System.out.println("the name of Toy="+name);
	}
	
	Toy(int price,int discount){
		System.out.println("the price of Toy="+price);
		System.out.println("the discount of Toy="+discount);
	}
	
	Toy(char size,boolean available,int productNo){
		System.out.println("the size of Toy="+size);
		System.out.println("the available of Toy="+available);
		System.out.println("the productNo of Toy="+productNo);
	}
	
	Toy(long pincode,int deliveryCharge,double weight,float length){
		System.out.println("the pincode of Toy="+pincode);
		System.out.println("the deliveryCharge of Toy="+deliveryCharge);
		System.out.println("the weight of Toy="+weight);
		System.out.println("the length of Toy="+length);	
	}
	
	Toy(String customerName,int totalPrice){
		//System.out.println("the pages of Toy="+pages);
		//System.out.println("the sizeOfPaper of Toy="+sizeOfPaper);
		//System.out.println("the pageNoPresent of Toy="+pageNoPresent);
		System.out.println("the customerName of Toy="+customerName);
		System.out.println("the totalPrice of Toy="+totalPrice);
	}
	
	static void isToyAvailable(){
		System.out.println("Yes Toy is available");
	}
}