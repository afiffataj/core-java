class Calculator {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;
        int c = 3;

        System.out.println(a++ + ++b - c--); // 10+6-3=13
        System.out.println(--a + b++ + ++c); // 10+6+3=19
        System.out.println(a-- + --b - ++c); // 10+6-4=12
        System.out.println(++a + c-- + b++); // 10+4+6=20
        System.out.println(a); //10
        System.out.println(b); //7
        System.out.println(c); //3
    }
}