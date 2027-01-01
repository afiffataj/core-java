class Mall{
	
	String name;
	int priceOfProduct;
	double length;
	int productNumber;
	String location;
	boolean isOpen;
	String areaName;
	long pincode;
	
	Mall(String name,int priceOfProduct,double length,int productNumber,String location,boolean isOpen,String areaName,long pincode){
		
		System.out.println(name+" "+priceOfProduct+" "+length+" "+productNumber+" "+location+" "+isOpen+" "+areaName+" "+pincode);
		System.out.println(this.name+" "+this.priceOfProduct+" "+this.length+" "+this.productNumber+" "+this.location+" "+this.isOpen+" "+this.areaName+" "+this.pincode);
		
		this.name=name;
		this.priceOfProduct=priceOfProduct;
		this.length=length;
		this.productNumber=productNumber;
		this.location=location;
		this.isOpen=isOpen;
		this.areaName=areaName;
		this.pincode=pincode;
		
		System.out.println("---------------------------");
		System.out.println(name+" "+priceOfProduct+" "+length+" "+productNumber+" "+location+" "+isOpen+" "+areaName+" "+pincode);
		System.out.println(this.name+" "+this.priceOfProduct+" "+this.length+" "+this.productNumber+" "+this.location+" "+this.isOpen+" "+this.areaName+" "+this.pincode);
		
	}
}