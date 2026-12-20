class BikeRunner{
	public static void main(String[] args){
		
		Bike.theBikeBrandPresent();
		
		new Bike();
		
		new Bike(9100);
		new Bike(900,true);
		new Bike(629,935.5d,'A');
		new Bike(9988807l,55,9911,"Royal Enfield");
	}
}