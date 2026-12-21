class LaptopRunner {
    public static void main(String[] args) {

        Laptop.theLaptopBrandPresent();

        new Laptop();

        new Laptop(65000);
        new Laptop(16, true);
        new Laptop(512, 1.8d, 'L');
        new Laptop(8877665l, 5000, 60000, "Dell");
    }
}
