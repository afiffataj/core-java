class Car {

    Car() {
        System.out.println("it contains constructor Car");
    }

    Car(int price) {
        System.out.println("the Car price is=" + price);
    }

    Car(int seats, boolean available) {
        System.out.println("the Car seats are=" + seats);
        System.out.println("the Car available is=" + available);
    }

    Car(int mileage, double speed, char symbol) {
        System.out.println("the Car mileage is=" + mileage);
        System.out.println("the Car speed is=" + speed);
        System.out.println("the Car symbol is=" + symbol);
    }

    Car(long product, int discount, int totalPrice, String brand) {
        System.out.println("the Car product is=" + product);
        System.out.println("the Car discount is=" + discount);
        System.out.println("the Car totalPrice is=" + totalPrice);
        System.out.println("the Car brand is=" + brand);
    }

    static void theCarBrandPresent() {
        System.out.println("Yes the Car Brand is Present");
    }
}
