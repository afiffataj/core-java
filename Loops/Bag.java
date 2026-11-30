class Bag{
	public static void main(String[] args){
		
		int priceOfBag=500;
		System.out.println(priceOfBag);//500
		
		priceOfBag--;
		
		int priceOfBag1=priceOfBag--;
		System.out.println(priceOfBag1);//499
		
		System.out.println(priceOfBag);//498
		
		priceOfBag++;
		System.out.println(priceOfBag);//499
	}
}