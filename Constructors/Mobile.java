class Mobile {

    Mobile() {
        System.out.println("it contains constructor Mobile");
    }

    Mobile(int price) {
        System.out.println("the Mobile price is=" + price);
    }

    Mobile(int storage, boolean available) {
        System.out.println("the Mobile storage is=" + storage);
        System.out.println("the Mobile available is=" + available);
    }

    Mobile(int battery, double screenSize, char symbol) {
        System.out.println("the Mobile battery is=" + battery);
        System.out.println("the Mobile screenSize is=" + screenSize);
        System.out.println("the Mobile symbol is=" + symbol);
    }

    Mobile(long product, int discount, int totalPrice, String brand) {
        System.out.println("the Mobile product is=" + product);
        System.out.println("the Mobile discount is=" + discount);
        System.out.println("the Mobile totalPrice is=" + totalPrice);
        System.out.println("the Mobile brand is=" + brand);
    }

    static void theMobileBrandPresent() {
        System.out.println("Yes the Mobile Brand is Present");
    }
}
