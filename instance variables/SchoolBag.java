class SchoolBag{

	String brand;
	double price;
	boolean isWaterproof;
	String material;
	float weight;
	int noOfCompartments;
	char size;
	long bagId;

	SchoolBag(String brand,double price,boolean isWaterproof,String material,float weight,int noOfCompartments,char size,long bagId){
		System.out.println(brand);
		System.out.println(price);
		System.out.println(isWaterproof);
		System.out.println(material);
		System.out.println(weight);
		System.out.println(noOfCompartments);
		System.out.println(size);
		System.out.println(bagId);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.isWaterproof);
		System.out.println(this.material);
		System.out.println(this.weight);
		System.out.println(this.noOfCompartments);
		System.out.println(this.size);
		System.out.println(this.bagId);

		this.brand=brand;
		this.price=price;
		this.isWaterproof=isWaterproof;
		this.material=material;
		this.weight=weight;
		this.noOfCompartments=noOfCompartments;
		this.size=size;
		this.bagId=bagId;

		System.out.println("------------------------");

		System.out.println(brand);
		System.out.println(price);
		System.out.println(isWaterproof);
		System.out.println(material);
		System.out.println(weight);
		System.out.println(noOfCompartments);
		System.out.println(size);
		System.out.println(bagId);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.isWaterproof);
		System.out.println(this.material);
		System.out.println(this.weight);
		System.out.println(this.noOfCompartments);
		System.out.println(this.size);
		System.out.println(this.bagId);
	}
}