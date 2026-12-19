class Tag{
	
	//static int price;
	
	Tag(){
		System.out.println("it contains constructor tag");
	}
	
	Tag(int price){
		System.out.println("the tag price is="+price);
	}
	
	Tag(int size ,boolean available){
		System.out.println("the tag size is="+size);
		System.out.println("the tag available is="+available);
	}
	
	Tag(int weight,double length,char symbol){
		System.out.println("the tag weight is="+weight);
		System.out.println("the tag length is="+length);
		System.out.println("the tag symbol is="+symbol);
	}
	
	Tag(long product,int discount,int totalPrice,String brand){
		System.out.println("the tag product is="+product);
		System.out.println("the tag discount is="+discount);
		System.out.println("the tag totalPrice is="+totalPrice);
		System.out.println("the tag brand is="+brand);

	}
	
	static void theTagBrandPresent(){
		System.out.println("Yes the Tag Brand is Present");
	}
}
	