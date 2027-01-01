class DinningTable{
	
	String brand;
	int price;
	int noOfTables;
	long productNo;
	short billNo;
	boolean available;
	char size;
	
	DinningTable(String brand,int price,int noOfTables,long productNo,short billNo,boolean available,char size ){
		System.out.println(brand);
		System.out.println(price);
		System.out.println(noOfTables);
		System.out.println(productNo);
		System.out.println(billNo);
		System.out.println(available);
		System.out.println(size);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.noOfTables);
		System.out.println(this.productNo);
		System.out.println(this.billNo);
		System.out.println(this.available);
		System.out.println(this.size);

		this.brand=brand;
		this.price=price;
		this.noOfTables=noOfTables;
		this.productNo=productNo;
		this.billNo=billNo;
		this.available=available;
		this.size=size;

		System.out.println("------------------------");

		System.out.println(brand);
		System.out.println(price);
		System.out.println(noOfTables);
		System.out.println(productNo);
		System.out.println(billNo);
		System.out.println(available);
		System.out.println(size);

		System.out.println();

		System.out.println(this.brand);
		System.out.println(this.price);
		System.out.println(this.noOfTables);
		System.out.println(this.productNo);
		System.out.println(this.billNo);
		System.out.println(this.available);
		System.out.println(this.size);
	}
}
	