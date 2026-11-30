class Car {
    public static void main(String[] args) {

        int x = 4;
        int y = 6;

        System.out.println(++x + y++); //5+6=11
        System.out.println(x); //5
        System.out.println(y); //7
        System.out.println(x++ + --y); //5+6=11
    }
}