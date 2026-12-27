class LaptopRunner {

    public static void main(String[] args) {

        System.out.println("default value 1");
        System.out.println(Laptop.brand);

        Laptop obj1 = new Laptop();
        System.out.println(obj1.color);
        System.out.println(obj1.price);
        System.out.println(obj1.discount);
        System.out.println(obj1.modelNo);
        System.out.println(obj1.quantity);
        System.out.println(obj1.weight);
        System.out.println(obj1.screenSize);


        System.out.println("default value 2");
        System.out.println(Laptop.brand);

        Laptop obj2 = new Laptop();
        System.out.println(obj2.color);
        System.out.println(obj2.price);
        System.out.println(obj2.discount);
        System.out.println(obj2.modelNo);
        System.out.println(obj2.quantity);
        System.out.println(obj2.weight);
        System.out.println(obj2.screenSize);


        System.out.println("default value 3");
        System.out.println(Laptop.brand);

        Laptop obj3 = new Laptop();
        System.out.println(obj3.color);
        System.out.println(obj3.price);
        System.out.println(obj3.discount);
        System.out.println(obj3.modelNo);
        System.out.println(obj3.quantity);
        System.out.println(obj3.weight);
        System.out.println(obj3.screenSize);


        System.out.println("default value 4");
        System.out.println(Laptop.brand);

        Laptop obj4 = new Laptop();
        System.out.println(obj4.color);
        System.out.println(obj4.price);
        System.out.println(obj4.discount);
        System.out.println(obj4.modelNo);
        System.out.println(obj4.quantity);
        System.out.println(obj4.weight);
        System.out.println(obj4.screenSize);


        System.out.println("assign value 1");

        Laptop obj5 = new Laptop();
        System.out.println(obj5.color = "Black");
        System.out.println(obj5.price = 45000);
        System.out.println(obj5.discount = 15);
        System.out.println(obj5.modelNo = 1234);
        System.out.println(obj5.quantity = 5);
        System.out.println(obj5.weight = 2.5d);
        System.out.println(obj5.screenSize = 15.6f);


        System.out.println("assign value 2");

        Laptop obj6 = new Laptop();
        System.out.println(obj6.color = "Silver");
        System.out.println(obj6.price = 55000);
        System.out.println(obj6.discount = 20);
        System.out.println(obj6.modelNo = 2345);
        System.out.println(obj6.quantity = 8);
        System.out.println(obj6.weight = 1.8d);
        System.out.println(obj6.screenSize = 14.5f);


        System.out.println("assign value 3");

        Laptop obj7 = new Laptop();
        System.out.println(obj7.color = "Grey");
        System.out.println(obj7.price = 65000);
        System.out.println(obj7.discount = 25);
        System.out.println(obj7.modelNo = 3456);
        System.out.println(obj7.quantity = 10);
        System.out.println(obj7.weight = 2.2d);
        System.out.println(obj7.screenSize = 16.0f);


        System.out.println("assign value 4");

        Laptop obj8 = new Laptop();
        System.out.println(obj8.color = "White");
        System.out.println(obj8.price = 75000);
        System.out.println(obj8.discount = 30);
        System.out.println(obj8.modelNo = 4567);
        System.out.println(obj8.quantity = 12);
        System.out.println(obj8.weight = 1.5d);
        System.out.println(obj8.screenSize = 13.3f);


        System.out.println("re-init value 1");

        System.out.println(obj8.color = "Blue");
        System.out.println(obj8.quantity = 20);

        System.out.println("re-init value of static");

        System.out.println(obj8.brand = "HP");


        System.out.println("re-init value 2");

        System.out.println(obj7.color = "Red");
        System.out.println(obj7.quantity = 25);
        System.out.println(Laptop.brand);


        System.out.println("print final value 1");

        System.out.println(obj5.color);
        System.out.println(obj5.price);
        System.out.println(obj5.discount);
        System.out.println(obj5.modelNo);
        System.out.println(obj5.quantity);
        System.out.println(obj5.weight);
        System.out.println(obj5.screenSize);


        System.out.println("print final value 2");

        System.out.println(obj6.color);
        System.out.println(obj6.price);
        System.out.println(obj6.discount);
        System.out.println(obj6.modelNo);
        System.out.println(obj6.quantity);
        System.out.println(obj6.weight);
        System.out.println(obj6.screenSize);


        System.out.println("print final value 3");

        System.out.println(obj7.color);
        System.out.println(obj7.price);
        System.out.println(obj7.discount);
        System.out.println(obj7.modelNo);
        System.out.println(obj7.quantity);
        System.out.println(obj7.weight);
        System.out.println(obj7.screenSize);


        System.out.println("print final value 4");

        System.out.println(obj8.color);
        System.out.println(obj8.price);
        System.out.println(obj8.discount);
        System.out.println(obj8.modelNo);
        System.out.println(obj8.quantity);
        System.out.println(obj8.weight);
        System.out.println(obj8.screenSize);

    }
}