class StudyLamp{

	String brand;
	String color;
	int price;
	boolean isRechargeable;
	int noOfModes;
	long productNo;
	double height;
	float wattage;

	StudyLamp(String brand,String color,int price,boolean isRechargeable,int noOfModes,long productNo,double height,float wattage){
		System.out.println(brand+" "+color+" "+price+" "+isRechargeable+" "+noOfModes+" "+productNo+" "+height+" "+wattage);
		System.out.println(this.brand+" "+this.color+" "+this.price+" "+this.isRechargeable+" "+this.noOfModes+" "+this.productNo+" "+this.height+" "+this.wattage);

		this.brand=brand;
		this.color=color;
		this.price=price;
		this.isRechargeable=isRechargeable;
		this.noOfModes=noOfModes;
		this.productNo=productNo;
		this.height=height;
		this.wattage=wattage;

		System.out.println("--------------------------");
		System.out.println(brand+" "+color+" "+price+" "+isRechargeable+" "+noOfModes+" "+productNo+" "+height+" "+wattage);
		System.out.println(this.brand+" "+this.color+" "+this.price+" "+this.isRechargeable+" "+this.noOfModes+" "+this.productNo+" "+this.height+" "+this.wattage);
	}
}