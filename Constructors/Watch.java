class Watch {

    Watch() {
        System.out.println("it contains constructor Watch");
    }

    Watch(int price) {
        System.out.println("the Watch price is=" + price);
    }

    Watch(int battery, boolean available) {
        System.out.println("the Watch battery is=" + battery);
        System.out.println("the Watch available is=" + available);
    }

    Watch(int warranty, double displaySize, char symbol) {
        System.out.println("the Watch warranty is=" + warranty);
        System.out.println("the Watch displaySize is=" + displaySize);
        System.out.println("the Watch symbol is=" + symbol);
    }

    Watch(long product, int discount, int totalPrice, String brand) {
        System.out.println("the Watch product is=" + product);
        System.out.println("the Watch discount is=" + discount);
        System.out.println("the Watch totalPrice is=" + totalPrice);
        System.out.println("the Watch brand is=" + brand);
    }

    static void theWatchBrandPresent() {
        System.out.println("Yes the Watch Brand is Present");
    }
}
