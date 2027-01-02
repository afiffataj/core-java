class Phone{
	
	String brand;
	String color;
	int price;
	boolean available;
	int discount;
	long productNo;n
	double length;
	float weight;
	
	Phone(String brand,String color,int price,boolean available,int discount,long productNo,double length,float weight){
		System.out.println(brand+" "+color+" "+price+" "+available+" "+discount+" "+productNo+" "+length+" "+weight);
		System.out.println(this.brand+" "+this.color+" "+this.price+" "+this.available+" "+this.discount+" "+this.productNo+" "+this.length+" "+this.weight);
		
		this.brand=brand;
		this.color=color;
		this.price=price;
		this.available=available;
		this.discount=discount;
		this.productNo=productNo;
		this.length=length;
		this.weight=weight;
		
		System.out.println("--------------------------");
		System.out.println(brand+" "+color+" "+price+" "+available+" "+discount+" "+productNo+" "+length+" "+weight);
		System.out.println(this.brand+" "+this.color+" "+this.price+" "+this.available+" "+this.discount+" "+this.productNo+" "+this.length+" "+this.weight);
	}
}
		
		