class MobileRunner {
    public static void main(String[] args) {

        Mobile.theMobileBrandPresent();

        new Mobile();

        new Mobile(25000);
        new Mobile(256, true);
        new Mobile(5000, 6.7d, 'M');
        new Mobile(9988776l, 2000, 23000, "Samsung");
    }
}
