class ToyRunner{
	public static void main(String[] args){
		
		Toy.isToyAvailable();
		
		new Toy();
		new Toy("Barbie Doll");		
		new Toy(200,35);		
		new Toy('M',false,15658);		
		new Toy(98967859l,95,12.6d,99.7f);		
		new Toy("Ram",600);
		
	}
}