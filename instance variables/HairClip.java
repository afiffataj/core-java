class HairClip{
	
	String color;
	String brand;
	int price;
	int noOfClips;
	boolean isOpen;
	int noOfNets;
	double length;
	char size;
	
	HairClip(String color,String brand,int price,int noOfClips,boolean isOpen,int noOfNets,double length,char size){
		System.out.println(color+" "+brand+" "+price+" "+noOfClips+" "+isOpen+" "+noOfNets+" "+length+" "+size);
		System.out.println(this.color+" "+this.brand+" "+this.price+" "+this.noOfClips+" "+this.isOpen+" "+this.noOfNets+" "+this.length+" "+this.size);
		
		this.color=color;
		this.brand=brand;
		this.price=price;
		this.noOfClips=noOfClips;
		this.isOpen=isOpen;
		this.noOfNets=noOfNets;
		this.length=length;
		this.size=size;
		
		System.out.println("--------------------------");
		System.out.println(color+" "+brand+" "+price+" "+noOfClips+" "+isOpen+" "+noOfNets+" "+length+" "+size);
		System.out.println(this.color+" "+this.brand+" "+this.price+" "+this.noOfClips+" "+this.isOpen+" "+this.noOfNets+" "+this.length+" "+this.size);
	}
}