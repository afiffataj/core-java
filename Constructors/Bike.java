class Bike{
	
	Bike(){
		System.out.println("it contains constructor Bike");
	}
	
	Bike(int price){
		System.out.println("the Bike price is="+price);
	}
	
	Bike(int size ,boolean available){
		System.out.println("the Bike size is="+size);
		System.out.println("the Bike available is="+available);
	}
	
	Bike(int weight,double length,char symbol){
		System.out.println("the Bike weight is="+weight);
		System.out.println("the Bike length is="+length);
		System.out.println("the Bike symbol is="+symbol);
	}
	
	Bike(long product,int discount,int totalPrice,String brand){
		System.out.println("the Bike product is="+product);
		System.out.println("the Bike discount is="+discount);
		System.out.println("the Bike totalPrice is="+totalPrice);
		System.out.println("the Bike brand is="+brand);

	}
	
	static void theBikeBrandPresent(){
		System.out.println("Yes the Bike Brand is Present");
	}
}
	