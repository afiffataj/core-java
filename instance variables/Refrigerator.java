class Refrigerator {

	String brand;
	double price;
	boolean isFrostFree;
	String color;
	float capacity;
	int noOfDoors;
	char energyRating;
	long serialNo;

	Refrigerator(String brand,double price,boolean isFrostFree,String color,float capacity,int noOfDoors,char energyRating,long serialNo){
		System.out.println(brand);
		System.out.println(price);
		System.out.println(isFrostFree);
		System.out.println(color);
		System.out.println(capacity);
		System.out.println(noOfDoors);
		System.out.println(energyRating);
		System.out.println(serialNo);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.isFrostFree);
		System.out.println(this.color);
		System.out.println(this.capacity);
		System.out.println(this.noOfDoors);
		System.out.println(this.energyRating);
		System.out.println(this.serialNo);

		this.brand=brand;
		this.price=price;
		this.isFrostFree=isFrostFree;
		this.color=color;
		this.capacity=capacity;
		this.noOfDoors=noOfDoors;
		this.energyRating=energyRating;
		this.serialNo=serialNo;

		System.out.println("------------------------");

		System.out.println(brand);
		System.out.println(price);
		System.out.println(isFrostFree);
		System.out.println(color);
		System.out.println(capacity);
		System.out.println(noOfDoors);
		System.out.println(energyRating);
		System.out.println(serialNo);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.isFrostFree);
		System.out.println(this.color);
		System.out.println(this.capacity);
		System.out.println(this.noOfDoors);
		System.out.println(this.energyRating);
		System.out.println(this.serialNo);
	}
}