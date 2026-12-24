class WashingMachineRunner{
	public static void main(String[] args){
		
		System.out.println("default value 1");
		System.out.println(WashingMachine.brand);
		
		WashingMachine obj1=new WashingMachine();
		System.out.println(obj1.color);
		System.out.println(obj1.price);
		System.out.println(obj1.discount);
		System.out.println(obj1.productNo);
		System.out.println(obj1.noOfMachine);
		System.out.println(obj1.weight);
		System.out.println(obj1.length);
		
		System.out.println("default value 2");
		System.out.println(WashingMachine.brand);
		
		WashingMachine obj2=new WashingMachine();
		System.out.println(obj2.color);
		System.out.println(obj2.price);
		System.out.println(obj2.discount);
		System.out.println(obj2.productNo);
		System.out.println(obj2.noOfMachine);
		System.out.println(obj2.weight);
		System.out.println(obj2.length);
		
		System.out.println("default value 3");
		System.out.println(WashingMachine.brand);
		
		WashingMachine obj3=new WashingMachine();
		System.out.println(obj3.color);
		System.out.println(obj3.price);
		System.out.println(obj3.discount);
		System.out.println(obj3.productNo);
		System.out.println(obj3.noOfMachine);
		System.out.println(obj3.weight);
		System.out.println(obj3.length);
		
		System.out.println("default value 4");		
		System.out.println(WashingMachine.brand);
		
		WashingMachine obj4=new WashingMachine();
		System.out.println(obj4.color);
		System.out.println(obj4.price);
		System.out.println(obj4.discount);
		System.out.println(obj4.productNo);
		System.out.println(obj4.noOfMachine);
		System.out.println(obj4.weight);
		System.out.println(obj4.length);
		
		System.out.println("assign value 1");
		System.out.println(WashingMachine.brand);
		
        WashingMachine obj5=new WashingMachine();
		System.out.println(obj5.color="Green");
		System.out.println(obj5.price=3000);
		System.out.println(obj5.discount=23);
		System.out.println(obj5.productNo=5678);
		System.out.println(obj5.noOfMachine=4);
		System.out.println(obj5.weight=66.7d);
		System.out.println(obj5.length=45.8f);
		
		System.out.println("assign value 2");
        System.out.println(WashingMachine.brand);
		
        WashingMachine obj6=new WashingMachine();
		System.out.println(obj6.color="Red");
		System.out.println(obj6.price=6789);
		System.out.println(obj6.discount=55);
		System.out.println(obj6.productNo=15267);
		System.out.println(obj6.noOfMachine=10);
		System.out.println(obj6.weight=78.9d);
		System.out.println(obj6.length=12.09f);	

		System.out.println("assign value 3");
        System.out.println(WashingMachine.brand);
		
        WashingMachine obj7=new WashingMachine();
		System.out.println(obj7.color="Pink");
		System.out.println(obj7.price=3456);
		System.out.println(obj7.discount=99);
		System.out.println(obj7.productNo=18766);
		System.out.println(obj7.noOfMachine=12);
		System.out.println(obj7.weight=19.9d);
		System.out.println(obj7.length=89.09f);	

		System.out.println("assign value 4");
        System.out.println(WashingMachine.brand);
		
        WashingMachine obj8=new WashingMachine();
		System.out.println(obj8.color="Peach");
		System.out.println(obj8.price=7890);
		System.out.println(obj8.discount=10);
		System.out.println(obj8.productNo=17076);
		System.out.println(obj8.noOfMachine=89);
		System.out.println(obj8.weight=900.9d);
		System.out.println(obj8.length=92.09f);			
		
		System.out.println("re-init value 1");
		System.out.println(obj8.color="White");
		System.out.println(obj8.noOfMachine=99);
		
		System.out.println("re-init value of static");
		System.out.println(obj8.brand="Prestige");
		
		System.out.println(obj8.color);
		System.out.println(obj8.price);
		System.out.println(obj8.discount);
		System.out.println(obj8.productNo);
		System.out.println(obj8.noOfMachine);
		System.out.println(obj8.weight);
		System.out.println(obj8.length);

		System.out.println("re-init value 2");
		System.out.println(obj7.color="Brown");
		System.out.println(obj7.noOfMachine=18);
		System.out.println(WashingMachine.brand);
		
		System.out.println(obj7.color);
		System.out.println(obj7.price);
		System.out.println(obj7.discount);
		System.out.println(obj7.productNo);
		System.out.println(obj7.noOfMachine);
		System.out.println(obj7.weight);
		System.out.println(obj7.length);
		
		System.out.println("print final value 1");
		System.out.println(obj5.color);
		System.out.println(obj5.price);
		System.out.println(obj5.discount);
		System.out.println(obj5.productNo);
		System.out.println(obj5.noOfMachine);
		System.out.println(obj5.weight);
		System.out.println(obj5.length);
		
		System.out.println("print final value 2");		
		System.out.println(obj6.color);
		System.out.println(obj6.price);
		System.out.println(obj6.discount);
		System.out.println(obj6.productNo);
		System.out.println(obj6.noOfMachine);
		System.out.println(obj6.weight);
		System.out.println(obj6.length);
		
		System.out.println("print final value 3");		
		System.out.println(obj7.color);
		System.out.println(obj7.price);
		System.out.println(obj7.discount);
		System.out.println(obj7.productNo);
		System.out.println(obj7.noOfMachine);
		System.out.println(obj7.weight);
		System.out.println(obj7.length);
		
		System.out.println("print final value 4");		
		System.out.println(obj8.color);
		System.out.println(obj8.price);
		System.out.println(obj8.discount);
		System.out.println(obj8.productNo);
		System.out.println(obj8.noOfMachine);
		System.out.println(obj8.weight);
		System.out.println(obj8.length);
		
	}
}
		
