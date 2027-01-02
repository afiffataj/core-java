class PenStand{
	
	String shape;
	int price;
	String color;
	int noOfItems;
	long billNo;
	String brand;
	int productNo;
	
	PenStand(String shape,int price,String color,int noOfItems,long billNo,String brand,int productNo){
		System.out.println(shape+" "+price+" "+color+" "+noOfItems+" "+billNo+" "+brand+" "+productNo);
		System.out.println(this.shape+" "+this.price+" "+this.color+" "+this.noOfItems+" "+this.billNo+" "+this.brand+" "+this.productNo);

		this.shape=shape;
		this.price=price;
		this.color=color;
		this.noOfItems=noOfItems;
		this.billNo=billNo;
		this.brand=brand;
		this.productNo=productNo;

		System.out.println("--------------------------");
		System.out.println(shape+" "+price+" "+color+" "+noOfItems+" "+billNo+" "+brand+" "+productNo);
		System.out.println(this.shape+" "+this.price+" "+this.color+" "+this.noOfItems+" "+this.billNo+" "+this.brand+" "+this.productNo);
	}
}
	
		