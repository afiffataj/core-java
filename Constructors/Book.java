class Book{
	
	Book(){
		System.out.println("the constuctor is created");
	}
	
	Book(String name){
		System.out.println("the name of Book="+name);
	}
	
	Book(int price,int discount){
		System.out.println("the price of Book="+price);
		System.out.println("the discount of Book="+discount);
	}
	
	Book(char size,boolean available,int productNo){
		System.out.println("the size of Book="+size);
		System.out.println("the available of Book="+available);
		System.out.println("the productNo of Book="+productNo);
	}
	
	Book(long pincode,int deliveryCharge,double weight,float length){
		System.out.println("the pincode of Book="+pincode);
		System.out.println("the deliveryCharge of Book="+deliveryCharge);
		System.out.println("the weight of Book="+weight);
		System.out.println("the length of Book="+length);	
	}
	
	Book(int pages,String sizeOfPaper,boolean pageNoPresent,String customerName,int totalPrice){
		System.out.println("the pages of Book="+pages);
		System.out.println("the sizeOfPaper of Book="+sizeOfPaper);
		System.out.println("the pageNoPresent of Book="+pageNoPresent);
		System.out.println("the customerName of Book="+customerName);
		System.out.println("the totalPrice of Book="+totalPrice);
	}
	
	/*static void isBookAvailable(){
		System.out.println("Yes Book is available");
	}*/
}