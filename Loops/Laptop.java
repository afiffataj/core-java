class Laptop {
    public static void main(String[] args) {

        int a = 15;
        int b = 3;

        System.out.println(a-- + ++b); //15+4=19
        System.out.println(--a); //13
        System.out.println(b++);  //4
        System.out.println(a++ + b--);  //13+5=18
        System.out.println(a); //14
        System.out.println(b);  //4
    }
}