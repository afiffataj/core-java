class Laptop {

    Laptop() {
        System.out.println("it contains constructor Laptop");
    }

    Laptop(int price) {
        System.out.println("the Laptop price is=" + price);
    }

    Laptop(int ram, boolean available) {
        System.out.println("the Laptop RAM is=" + ram);
        System.out.println("the Laptop available is=" + available);
    }

    Laptop(int storage, double weight, char symbol) {
        System.out.println("the Laptop storage is=" + storage);
        System.out.println("the Laptop weight is=" + weight);
        System.out.println("the Laptop symbol is=" + symbol);
    }

    Laptop(long product, int discount, int totalPrice, String brand) {
        System.out.println("the Laptop product is=" + product);
        System.out.println("the Laptop discount is=" + discount);
        System.out.println("the Laptop totalPrice is=" + totalPrice);
        System.out.println("the Laptop brand is=" + brand);
    }

    static void theLaptopBrandPresent() {
        System.out.println("Yes the Laptop Brand is Present");
    }
}
