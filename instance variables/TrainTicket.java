class TrainTicket{
	
	String trainName;
	int priceOfTicket;
	String location;
	String endLocation;
	int noOfPassengers;
	boolean available;
	char sizeOfTrain;
	
	TrainTicket(String trainName,int priceOfTicket,String location,String endLocation,int noOfPassengers,boolean available,char sizeOfTrain){
		
		System.out.println(trainName+" "+priceOfTicket+" "+location+" "+endLocation+" "+noOfPassengers+" "+available+" "+sizeOfTrain);
		System.out.println(this.trainName+" "+this.priceOfTicket+" "+this.location+" "+this.endLocation+" "+this.noOfPassengers+" "+this.available+" "+this.sizeOfTrain);
		
		this.trainName=trainName;
		this.priceOfTicket=priceOfTicket;
		this.location=location;
		this.endLocation=endLocation;
		this.noOfPassengers=noOfPassengers;
		this.available=available;
		this.sizeOfTrain=sizeOfTrain;
		
		System.out.println("---------------------------");
		System.out.println(trainName+" "+priceOfTicket+" "+location+" "+endLocation+" "+noOfPassengers+" "+available+" "+sizeOfTrain);
		System.out.println(this.trainName+" "+this.priceOfTicket+" "+this.location+" "+this.endLocation+" "+this.noOfPassengers+" "+this.available+" "+this.sizeOfTrain);
		
	}
	
}