class Gun{
	public static void main(String[] args){
		
		int priceOfGun=500;
		System.out.println(priceOfGun);//500
		
		++priceOfGun;
		
		int priceOfGun1=++priceOfGun;
		System.out.println(priceOfGun1);//502
		
		System.out.println(priceOfGun);//502
		
		priceOfGun++;
		System.out.println(priceOfGun);//503
	}
}