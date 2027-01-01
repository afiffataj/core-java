class Keyboard{
	
	String brand;
	int price;
	int noOfKeys;
	String color;
	char size;
	double length;
	float weight;
	
	Keyboard(String brand,int price,int noOfKeys,String color,char size,double length,float weight){
		System.out.println(brand+" "+price+" "+noOfKeys+" "+color+" "+size+" "+length+" "+weight);
		System.out.println(this.brand+" "+this.price+" "+this.noOfKeys+" "+this.color+" "+this.size+" "+this.length+" "+this.weight);
		
		this.brand=brand;
		this.price=price;
		this.noOfKeys=noOfKeys;
		this.color=color;
		this.size=size;
		this.length=length;
		this.weight=weight;
		
		System.out.println("---------------------------");
		System.out.println(brand+" "+price+" "+noOfKeys+" "+color+" "+size+" "+length+" "+weight);
		System.out.println(this.brand+" "+this.price+" "+this.noOfKeys+" "+this.color+" "+this.size+" "+this.length+" "+this.weight);
		
	}
	
}
		