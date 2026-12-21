class CarRunner {
    public static void main(String[] args) {

        Car.theCarBrandPresent();

        new Car();

        new Car(850000);
        new Car(5, true);
        new Car(25, 180.5d, 'C');
        new Car(7766554l, 50000, 800000, "Toyota");
    }
}
