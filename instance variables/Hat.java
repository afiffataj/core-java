class Hat{
	
	String brand;
	int price;
	String color;
	double length;
	float weight;
	int discount;
	long productNo;
	char shape;
	
	Hat(String brand,int price,String color,double length,float weight,int discount,long productNo,char shape){
		System.out.println(brand+" "+price+" "+color+" "+length+" "+weight+" "+discount+" "+productNo+" "+shape);
		System.out.println(this.brand+" "+this.price+" "+this.color+" "+this.length+" "+this.weight+" "+this.discount+" "+this.productNo+" "+this.shape);

		this.brand=brand;
		this.price=price;
		this.color=color;
		this.length=length;
		this.weight=weight;
		this.discount=discount;
		this.productNo=productNo;
		this.shape=shape;

		System.out.println("--------------------------");
		System.out.println(brand+" "+price+" "+color+" "+length+" "+weight+" "+discount+" "+productNo+" "+shape);
		System.out.println(this.brand+" "+this.price+" "+this.color+" "+this.length+" "+this.weight+" "+this.discount+" "+this.productNo+" "+this.shape);
	}
}
		