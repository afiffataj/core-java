class CarRunner {

    public static void main(String[] args) {

        System.out.println("default value 1");
        System.out.println(Car.brand);

        Car obj1 = new Car();
        System.out.println(obj1.color);
        System.out.println(obj1.price);
        System.out.println(obj1.discount);
        System.out.println(obj1.modelNo);
        System.out.println(obj1.noOfSeats);
        System.out.println(obj1.mileage);
        System.out.println(obj1.speed);


        System.out.println("default value 2");
        System.out.println(Car.brand);

        Car obj2 = new Car();
        System.out.println(obj2.color);
        System.out.println(obj2.price);
        System.out.println(obj2.discount);
        System.out.println(obj2.modelNo);
        System.out.println(obj2.noOfSeats);
        System.out.println(obj2.mileage);
        System.out.println(obj2.speed);


        System.out.println("default value 3");
        System.out.println(Car.brand);

        Car obj3 = new Car();
        System.out.println(obj3.color);
        System.out.println(obj3.price);
        System.out.println(obj3.discount);
        System.out.println(obj3.modelNo);
        System.out.println(obj3.noOfSeats);
        System.out.println(obj3.mileage);
        System.out.println(obj3.speed);


        System.out.println("default value 4");
        System.out.println(Car.brand);

        Car obj4 = new Car();
        System.out.println(obj4.color);
        System.out.println(obj4.price);
        System.out.println(obj4.discount);
        System.out.println(obj4.modelNo);
        System.out.println(obj4.noOfSeats);
        System.out.println(obj4.mileage);
        System.out.println(obj4.speed);


        System.out.println("assign value 1");

        Car obj5 = new Car();
        System.out.println(obj5.color = "Black");
        System.out.println(obj5.price = 800000);
        System.out.println(obj5.discount = 10);
        System.out.println(obj5.modelNo = 1234);
        System.out.println(obj5.noOfSeats = 5);
        System.out.println(obj5.mileage = 18.5d);
        System.out.println(obj5.speed = 120.5f);


        System.out.println("assign value 2");

        Car obj6 = new Car();
        System.out.println(obj6.color = "White");
        System.out.println(obj6.price = 950000);
        System.out.println(obj6.discount = 15);
        System.out.println(obj6.modelNo = 2345);
        System.out.println(obj6.noOfSeats = 7);
        System.out.println(obj6.mileage = 20.5d);
        System.out.println(obj6.speed = 140.5f);


        System.out.println("assign value 3");

        Car obj7 = new Car();
        System.out.println(obj7.color = "Red");
        System.out.println(obj7.price = 1200000);
        System.out.println(obj7.discount = 20);
        System.out.println(obj7.modelNo = 3456);
        System.out.println(obj7.noOfSeats = 5);
        System.out.println(obj7.mileage = 16.5d);
        System.out.println(obj7.speed = 160.5f);


        System.out.println("assign value 4");

        Car obj8 = new Car();
        System.out.println(obj8.color = "Blue");
        System.out.println(obj8.price = 1500000);
        System.out.println(obj8.discount = 25);
        System.out.println(obj8.modelNo = 4567);
        System.out.println(obj8.noOfSeats = 8);
        System.out.println(obj8.mileage = 15.5d);
        System.out.println(obj8.speed = 180.5f);


        System.out.println("re-init value 1");

        System.out.println(obj8.color = "Green");
        System.out.println(obj8.noOfSeats = 6);


        System.out.println("re-init value of static");

        System.out.println(Car.brand = "BMW");


        System.out.println("re-init value 2");

        System.out.println(obj7.color = "Silver");
        System.out.println(obj7.noOfSeats = 4);
        System.out.println(Car.brand);


        System.out.println("print final value 1");

        System.out.println(obj5.color);
        System.out.println(obj5.price);
        System.out.println(obj5.discount);
        System.out.println(obj5.modelNo);
        System.out.println(obj5.noOfSeats);
        System.out.println(obj5.mileage);
        System.out.println(obj5.speed);


        System.out.println("print final value 2");

        System.out.println(obj6.color);
        System.out.println(obj6.price);
        System.out.println(obj6.discount);
        System.out.println(obj6.modelNo);
        System.out.println(obj6.noOfSeats);
        System.out.println(obj6.mileage);
        System.out.println(obj6.speed);


        System.out.println("print final value 3");

        System.out.println(obj7.color);
        System.out.println(obj7.price);
        System.out.println(obj7.discount);
        System.out.println(obj7.modelNo);
        System.out.println(obj7.noOfSeats);
        System.out.println(obj7.mileage);
        System.out.println(obj7.speed);


        System.out.println("print final value 4");

        System.out.println(obj8.color);
        System.out.println(obj8.price);
        System.out.println(obj8.discount);
        System.out.println(obj8.modelNo);
        System.out.println(obj8.noOfSeats);
        System.out.println(obj8.mileage);
        System.out.println(obj8.speed);

    }
}